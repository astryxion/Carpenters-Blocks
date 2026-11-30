package com.astryxion.carpentersblocks.tileentity;

import com.astryxion.carpentersblocks.util.Attribute;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.DesignHandler;
import com.astryxion.carpentersblocks.util.protection.IProtected;
import com.astryxion.carpentersblocks.util.protection.ProtectedObject;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.ShortTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class TEBase extends BlockEntity implements IProtected {
   public static final String TAG_ATTR = "cbAttribute";
   public static final String TAG_ATTR_LIST = "cbAttrList";
   public static final String TAG_METADATA = "cbMetadata";
   public static final String TAG_OWNER = "cbOwner";
   public static final String TAG_CHISEL_DESIGN = "cbChiselDesign";
   public static final String TAG_DESIGN = "cbDesign";
   public static final byte[] ATTR_COVER = new byte[]{0, 1, 2, 3, 4, 5, 6};
   public static final byte[] ATTR_DYE = new byte[]{7, 8, 9, 10, 11, 12, 13};
   public static final byte[] ATTR_OVERLAY = new byte[]{14, 15, 16, 17, 18, 19, 20};
   public static final byte ATTR_ILLUMINATOR = 21;
   public static final byte ATTR_PLANT = 22;
   public static final byte ATTR_SOIL = 23;
   public static final byte ATTR_FERTILIZER = 24;
   public static final byte ATTR_UPGRADE = 25;
   protected Map<Byte, Attribute> cbAttrMap = new HashMap();
   protected String[] cbChiselDesign = new String[]{"", "", "", "", "", "", ""};
   protected int cbMetadata;
   protected String cbDesign = "";
   protected String cbOwner = "";
   protected static boolean calcLighting = false;
   private int lightValue = -1;

   public TEBase(net.minecraft.world.level.block.entity.BlockEntityType<?> type, BlockPos pos, BlockState state) {
      super(type, pos, state);
   }

   public TEBase(BlockPos pos, BlockState state) {
      this(com.astryxion.carpentersblocks.util.registry.BlockRegistry.TE_BASE, pos, state);
   }

   public Level getWorldObj() {
      return this.getLevel();
   }

   public int getX() {
      return this.getBlockPos().getX();
   }

   public int getY() {
      return this.getBlockPos().getY();
   }

   public int getZ() {
      return this.getBlockPos().getZ();
   }

   protected void loadAdditional(ValueInput input) {
      super.loadAdditional(input);
      this.readFromNBT(TileEntityHelper.asCompound(input), input.lookup());
   }

   public void readFromNBT(CompoundTag nbt, HolderLookup.Provider registries) {
      this.cbAttrMap.clear();
      if (nbt.contains("owner")) {
         TileEntityHelper.updateMappingsOnRead(this, nbt, registries);
      } else {
         ListTag nbttaglist = nbt.getListOrEmpty("cbAttrList");

         for(int idx = 0; idx < nbttaglist.size(); ++idx) {
            CompoundTag nbt1 = nbttaglist.getCompoundOrEmpty(idx);
            Attribute attribute = Attribute.loadAttributeFromNBT(nbt1, registries);
            if (attribute.hasItem()) {
               attribute.getItemStack().setCount(1);
               byte attrId = (byte)(nbt1.getByteOr("cbAttribute", (byte)0) & 255);
               this.cbAttrMap.put(attrId, attribute);
            }
         }

         for(int idx = 0; idx < 7; ++idx) {
            this.cbChiselDesign[idx] = nbt.getStringOr("cbChiselDesign_" + idx, "");
         }

         this.convertDataToInt(nbt);
         this.cbDesign = nbt.getStringOr("cbDesign", "");
         this.cbOwner = nbt.getStringOr("cbOwner", "");
      }

      this.lightValue = -1;
      this.updateWorldAndLighting();
   }

   protected void saveAdditional(ValueOutput output) {
      super.saveAdditional(output);
      HolderLookup.Provider registries = this.level != null ? this.level.registryAccess() : net.minecraft.core.RegistryAccess.EMPTY;
      CompoundTag nbt = new CompoundTag();
      this.writeToNBT(nbt, registries);
      TileEntityHelper.mergeInto(output, nbt);
   }

   public CompoundTag writeToNBT(CompoundTag nbt, HolderLookup.Provider registries) {
      ListTag tagList = new ListTag();

      for(Map.Entry<Byte, Attribute> entry : this.cbAttrMap.entrySet()) {
         CompoundTag nbt1 = new CompoundTag();
         nbt1.putByte("cbAttribute", (Byte)entry.getKey());
         ((Attribute)entry.getValue()).writeToNBT(nbt1, registries);
         tagList.add(nbt1);
      }

      nbt.put("cbAttrList", tagList);

      for(int idx = 0; idx < 7; ++idx) {
         nbt.putString("cbChiselDesign_" + idx, this.cbChiselDesign[idx]);
      }

      nbt.putInt("cbMetadata", this.cbMetadata);
      nbt.putString("cbDesign", this.cbDesign);
      nbt.putString("cbOwner", this.cbOwner);
      return nbt;
   }

   private boolean convertDataToInt(CompoundTag nbt) {
      if (nbt.get("cbMetadata") instanceof ShortTag) {
         this.cbMetadata = nbt.getShortOr("cbMetadata", (short)0);
         return true;
      } else {
         this.cbMetadata = nbt.getIntOr("cbMetadata", 0);
         return false;
      }
   }

   public ClientboundBlockEntityDataPacket getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
      return this.writeToNBT(new CompoundTag(), registries);
   }

   public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
      this.readFromNBT(tag, registries);
   }

   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, HolderLookup.Provider registries) {
      this.readFromNBT(pkt.getTag(), registries);
   }

   public boolean shouldRefresh(Level world, BlockPos pos, BlockState oldState, BlockState newState) {
      return oldState.getBlock() != newState.getBlock();
   }

   public void copyOwner(TEBase te) {
      this.cbOwner = te.getOwner();
      this.setChanged();
   }

   public void setOwner(ProtectedObject obj) {
      this.cbOwner = obj.toString();
      this.setChanged();
   }

   public String getOwner() {
      return this.cbOwner;
   }

   public boolean hasAttribute(byte attrId) {
      return this.cbAttrMap.containsKey(attrId);
   }

   public ItemStack getAttribute(byte attrId) {
      Attribute attribute = (Attribute)this.cbAttrMap.get(attrId);
      return attribute != null && attribute.hasItem() ? attribute.getItemStack() : ItemStack.EMPTY;
   }

   public ItemStack getAttributeForDrop(byte attrId) {
      Attribute attribute = (Attribute)this.cbAttrMap.get(attrId);
      if (attribute != null && attribute.hasItem()) {
         ItemStack itemStack = attribute.getItemStack().copy();
         if (attrId <= ATTR_COVER[6]) {
            this.setDefaultMetadata(itemStack);
         }

         return itemStack;
      } else {
         return ItemStack.EMPTY;
      }
   }

   private ItemStack setDefaultMetadata(ItemStack itemStack) {
      Block block = BlockProperties.toBlock(itemStack);
      if (BlockProperties.blockRotates(itemStack) || block instanceof DirectionalBlock) {
         BlockState state = block.defaultBlockState();
         ItemStack drop = new ItemStack(block);
         int dmgDrop = drop.getDamageValue();
         Item itemDrop = drop.getItem();
         if (itemDrop != null && itemDrop.equals(itemStack.getItem()) && dmgDrop != itemStack.getDamageValue()) {
            itemStack.setDamageValue(dmgDrop);
         }
      }

      return itemStack;
   }

   public void addAttribute(byte attrId, ItemStack itemStack) {
      if (!this.hasAttribute(attrId) && itemStack != null && !itemStack.isEmpty()) {
         ItemStack reducedStack = itemStack.copy();
         reducedStack.setCount(1);
         this.cbAttrMap.put(attrId, new Attribute(reducedStack));
         Level world = this.getWorldObj();
         if (world != null && this.getBlockPos() != null) {
            Block block = BlockProperties.toBlock(itemStack);
            if (attrId < 7) {
               world.updateNeighborsAt(this.getBlockPos(), block);
            } else if (attrId == 22 || attrId == 23) {
               world.updateNeighborsAt(this.getBlockPos(), block);
            }

            if (attrId == 24) {
               world.levelEvent(2005, this.getBlockPos(), 0);
            }
         }

         this.updateWorldAndLighting();
         this.setChanged();
      }
   }

   public void onAttrDropped(byte attrId) {
      this.cbAttrMap.remove(attrId);
      this.updateWorldAndLighting();
      this.setChanged();
   }

   public void createBlockDropEvent(byte attrId) {
      Level world = this.getWorldObj();
      if (world != null && this.getBlockPos() != null && this.getBlockState() != null) {
         world.blockEvent(this.getBlockPos(), this.getBlockState().getBlock(), 0, attrId);
      }

   }

   public void removeAttributes(int side) {
      this.createBlockDropEvent(ATTR_COVER[side]);
      this.createBlockDropEvent(ATTR_DYE[side]);
      this.createBlockDropEvent(ATTR_OVERLAY[side]);
      if (side == 6) {
         this.createBlockDropEvent((byte)21);
      }

   }

   public boolean hasChiselDesign(int side) {
      return DesignHandler.listChisel.contains(this.getChiselDesign(side));
   }

   public String getChiselDesign(int side) {
      return this.cbChiselDesign[side];
   }

   public boolean setChiselDesign(int side, String iconName) {
      if (!this.cbChiselDesign[side].equals(iconName)) {
         this.cbChiselDesign[side] = iconName;
         this.markBlockForUpdate();
         return true;
      } else {
         return false;
      }
   }

   public void removeChiselDesign(int side) {
      if (!this.cbChiselDesign[side].isEmpty()) {
         this.cbChiselDesign[side] = "";
         this.markBlockForUpdate();
      }

   }

   public int getData() {
      return this.cbMetadata;
   }

   public boolean setData(int data) {
      if (data != this.getData()) {
         this.cbMetadata = data;
         this.markBlockForUpdate();
         return true;
      } else {
         return false;
      }
   }

   public boolean hasDesign() {
      return DesignHandler.getListForType(this.getBlockDesignType()).contains(this.cbDesign);
   }

   public String getDesign() {
      return this.cbDesign;
   }

   public boolean setDesign(String name) {
      if (!this.cbDesign.equals(name)) {
         this.cbDesign = name;
         this.markBlockForUpdate();
         return true;
      } else {
         return false;
      }
   }

   public boolean removeDesign() {
      return this.setDesign("");
   }

   public String getBlockDesignType() {
      if (this.getBlockState() == null) {
         return "";
      } else {
         String name = this.getBlockState().getBlock().getDescriptionId();
         String prefix = "tile.blockCarpenters";
         if (name.startsWith(prefix)) {
            return name.substring(prefix.length()).toLowerCase();
         } else {
            net.minecraft.resources.Identifier key = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(this.getBlockState().getBlock());
            String path = key != null ? key.getPath() : name;
            String lower = path.toLowerCase();
            String token = "blockcarpenters";
            int idx = lower.lastIndexOf(token);
            return idx >= 0 ? lower.substring(idx + token.length()) : lower;
         }
      }
   }

   public boolean setNextDesign() {
      return this.setDesign(DesignHandler.getNext(this.getBlockDesignType(), this.cbDesign));
   }

   public boolean setPrevDesign() {
      return this.setDesign(DesignHandler.getPrev(this.getBlockDesignType(), this.cbDesign));
   }

   public int getLightEmission() {
      if (this.lightValue == -1 && !calcLighting) {
         this.updateCachedLighting();
      }

      return this.lightValue < 0 ? 0 : this.lightValue;
   }

   protected int getDynamicLightValue() {
      int value = 0;
      if (FeatureRegistry.enableIllumination && this.hasAttribute((byte)21)) {
         return 15;
      } else {
         calcLighting = true;

         for(Map.Entry<Byte, Attribute> pair : this.cbAttrMap.entrySet()) {
            ItemStack itemStack = BlockProperties.getCallableItemStack(((Attribute)pair.getValue()).getItemStack());
            Block block = BlockProperties.toBlock(itemStack);
            if (block != Blocks.AIR && this.getLevel() != null && this.getBlockPos() != null) {
               BlockState state = block.defaultBlockState();
               int sensitiveLight = block.getLightEmission(state, this.getLevel(), this.getBlockPos());
               if (sensitiveLight > 0) {
                  value = Math.max(value, sensitiveLight);
               } else {
                  value = Math.max(value, block.defaultBlockState().getLightEmission());
               }
            }
         }

         calcLighting = false;
         return value;
      }
   }

   private void updateCachedLighting() {
      this.lightValue = this.getDynamicLightValue();
      if (this.getLevel() != null && this.getBlockPos() != null) {
         this.getLevel().getLightEngine().checkBlock(this.getBlockPos());
      }

   }

   public void updateWorldAndLighting() {
      if (this.getLevel() != null && this.getBlockPos() != null) {
         this.updateCachedLighting();
         BlockState state = this.getLevel().getBlockState(this.getBlockPos());
         this.getLevel().sendBlockUpdated(this.getBlockPos(), state, state, 3);
      }

   }

   public void markBlockForUpdate() {
      if (this.getLevel() != null && this.getBlockPos() != null) {
         BlockState state = this.getLevel().getBlockState(this.getBlockPos());
         this.getLevel().sendBlockUpdated(this.getBlockPos(), state, state, 3);
         this.setChanged();
      }

   }
}
