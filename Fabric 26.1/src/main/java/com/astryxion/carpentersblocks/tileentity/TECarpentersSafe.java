package com.astryxion.carpentersblocks.tileentity;

import com.astryxion.carpentersblocks.data.Safe;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.core.NonNullList;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Component;

public class TECarpentersSafe extends TEBase implements WorldlyContainer, net.minecraft.world.MenuProvider {
   private NonNullList<ItemStack> inventoryContents;
   private int tickCount;
   private boolean contentsChanged;
   private int numPlayersUsing;

   public TECarpentersSafe(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
      super(com.astryxion.carpentersblocks.util.registry.BlockRegistry.TE_SAFE, pos, state);
      this.inventoryContents = NonNullList.withSize(54, ItemStack.EMPTY);
   }

   public void update() {
      if (this.getLevel() != null && !this.getLevel().isClientSide()) {
         ++this.tickCount;
         if (this.contentsChanged && this.tickCount % 20 == 0) {
            this.markBlockForUpdate();
            this.contentsChanged = false;
         }
      }

   }

   public int getContainerSize() {
      return this.hasAttribute((byte)25) ? 54 : 27;
   }

   public boolean isEmpty() {
      for(int i = 0; i < this.getContainerSize(); ++i) {
         if (!((ItemStack)this.inventoryContents.get(i)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public ItemStack getItem(int slot) {
      return slot >= 0 && slot < this.getContainerSize() ? (ItemStack)this.inventoryContents.get(slot) : ItemStack.EMPTY;
   }

   public ItemStack removeItem(int slot, int size) {
      ItemStack itemStack = ContainerHelper.removeItem(this.inventoryContents, slot, size);
      if (!itemStack.isEmpty()) {
         this.setChanged();
      }

      return itemStack;
   }

   public ItemStack removeItemNoUpdate(int slot) {
      ItemStack itemStack = ContainerHelper.takeItem(this.inventoryContents, slot);
      if (!itemStack.isEmpty()) {
         this.setChanged();
      }

      return itemStack;
   }

   public void setItem(int slot, ItemStack itemStack) {
      if (slot >= 0 && slot < this.inventoryContents.size()) {
         this.inventoryContents.set(slot, itemStack);
         if (!itemStack.isEmpty() && itemStack.getCount() > this.getMaxStackSize()) {
            itemStack.setCount(this.getMaxStackSize());
         }

         this.setChanged();
      }

   }

   public void setChanged() {
      this.contentsChanged = true;
      super.setChanged();
   }

   public void readFromNBT(CompoundTag nbt, net.minecraft.core.HolderLookup.Provider registries) {
      super.readFromNBT(nbt, registries);
      this.inventoryContents = NonNullList.withSize(54, ItemStack.EMPTY);
      ContainerHelper.loadAllItems(TileEntityHelper.asInput(nbt, registries), this.inventoryContents);
   }

   public CompoundTag writeToNBT(CompoundTag nbt, net.minecraft.core.HolderLookup.Provider registries) {
      super.writeToNBT(nbt, registries);
      net.minecraft.world.level.storage.TagValueOutput output = TileEntityHelper.asOutput(registries);
      ContainerHelper.saveAllItems(output, this.inventoryContents);
      nbt.merge(output.buildResult());
      return nbt;
   }

   public boolean stillValid(Player entityPlayer) {
      if (this.getLevel() != null && this.getLevel().getBlockEntity(this.getBlockPos()) == this) {
         return entityPlayer.distanceToSqr((double)this.getBlockPos().getX() + (double)0.5F, (double)this.getBlockPos().getY() + (double)0.5F, (double)this.getBlockPos().getZ() + (double)0.5F) <= (double)64.0F;
      } else {
         return false;
      }
   }

   public void startOpen(Player player) {
      if (!player.isSpectator()) {
         if (this.numPlayersUsing < 0) {
            this.numPlayersUsing = 0;
         }

         ++this.numPlayersUsing;
         if (this.getLevel() != null) {
            this.getLevel().blockEvent(this.getBlockPos(), this.getBlockState().getBlock(), 0, 1);
            this.getLevel().updateNeighborsAt(this.getBlockPos(), this.getBlockState().getBlock());
         }
      }

   }

   public void stopOpen(Player player) {
      if (!player.isSpectator()) {
         --this.numPlayersUsing;
         if (this.numPlayersUsing <= 0) {
            this.numPlayersUsing = 0;
            if (this.getLevel() != null) {
               this.getLevel().blockEvent(this.getBlockPos(), this.getBlockState().getBlock(), 0, 0);
               this.getLevel().updateNeighborsAt(this.getBlockPos(), this.getBlockState().getBlock());
            }
         }
      }

   }

   public boolean triggerEvent(int eventId, int eventArg) {
      if (eventId == 0) {
         Safe.setState(this, eventArg);
         if (this.getLevel() != null) {
            SoundEvent sound = eventArg == 1 ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE;
            this.getLevel().playSound((Player)null, (double)this.getBlockPos().getX() + (double)0.5F, (double)this.getBlockPos().getY() + (double)0.5F, (double)this.getBlockPos().getZ() + (double)0.5F, sound, SoundSource.BLOCKS, 1.0F, this.getLevel().getRandom().nextFloat() * 0.1F + 0.9F);
         }

         this.markBlockForUpdate();
         return true;
      } else {
         return super.triggerEvent(eventId, eventArg);
      }
   }

   public String getName() {
      return "tile.blockCarpentersSafe.name";
   }

   public boolean hasCustomName() {
      return false;
   }

   public Component getDisplayName() {
      return net.minecraft.network.chat.Component.translatable(this.getName());
   }

   public int getMaxStackSize() {
      return 64;
   }

   public int[] getSlotsForFace(Direction side) {
      int size = this.getContainerSize();
      int[] slots = new int[size];

      for(int i = 0; i < size; slots[i] = i++) {
      }

      return slots;
   }

   public boolean canPlaceItemThroughFace(int slot, ItemStack itemStack, Direction side) {
      return true;
   }

   public boolean canTakeItemThroughFace(int slot, ItemStack itemStack, Direction side) {
      return true;
   }

   public boolean canPlaceItem(int slot, ItemStack itemstack) {
      return true;
   }

   public int getField(int id) {
      return 0;
   }

   public void setField(int id, int value) {
   }

   public int getFieldCount() {
      return 0;
   }

   public void clearContent() {
      this.inventoryContents.clear();
   }

   public net.minecraft.world.inventory.AbstractContainerMenu createMenu(int id, net.minecraft.world.entity.player.Inventory playerInventory, Player player) {
      return this.getContainerSize() > 27 ? net.minecraft.world.inventory.ChestMenu.sixRows(id, playerInventory, this) : net.minecraft.world.inventory.ChestMenu.threeRows(id, playerInventory, this);
   }
}

