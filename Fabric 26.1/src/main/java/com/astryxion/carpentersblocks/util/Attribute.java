package com.astryxion.carpentersblocks.util;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

public class Attribute {
   private static final String TAG_UNIQUE_ID = "cbUniqueId";
   private ItemStack itemStack;
   private String uniqueId;

   public Attribute(ItemStack itemStack) {
      this.itemStack = ItemStack.EMPTY;
      this.uniqueId = "";
      if (itemStack != null && !itemStack.isEmpty() && itemStack.getItem() != null) {
         this.itemStack = itemStack.copy();
         this.itemStack.setCount(1);
         Identifier regName = BuiltInRegistries.ITEM.getKey(itemStack.getItem());
         this.uniqueId = regName != null ? regName.toString() : "";
      }

   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }

   public String getUniqueId() {
      return this.uniqueId;
   }

   public boolean hasItem() {
      return !this.itemStack.isEmpty();
   }

   public CompoundTag writeToNBT(CompoundTag nbt, HolderLookup.Provider registries) {
      if (!this.itemStack.isEmpty()) {
         nbt.store(ItemStack.MAP_CODEC, RegistryOps.create(NbtOps.INSTANCE, registries), this.itemStack);
      }

      nbt.putString("cbUniqueId", this.uniqueId != null ? this.uniqueId : "");
      return nbt;
   }

   public static ItemStack parseItemStack(CompoundTag nbt, HolderLookup.Provider registries) {
      return nbt.read(ItemStack.MAP_CODEC, RegistryOps.create(NbtOps.INSTANCE, registries)).orElse(ItemStack.EMPTY);
   }

   public static Attribute loadAttributeFromNBT(CompoundTag nbt, HolderLookup.Provider registries) {
      ItemStack stack = parseItemStack(nbt, registries);
      if (stack.isEmpty()) {
         String uuid = nbt.getStringOr("cbUniqueId", "");
         if (uuid.contains(":")) {
            Item item = BuiltInRegistries.ITEM.getValue(Identifier.parse(uuid));
            if (item != null) {
               stack = new ItemStack(item, 1);
               stack.setDamageValue(nbt.getShortOr("Damage", (short)0));
               CarpentersBlocks.logger.warn("Invalid Id for attribute '{}' corrected.", uuid);
            } else {
               CarpentersBlocks.logger.warn("Block attribute '{}' was unable to be recovered. Was a mod removed?", uuid);
            }
         } else if (!uuid.isEmpty()) {
            CarpentersBlocks.logger.warn("Unable to resolve attribute '{}'", uuid);
         }
      } else {
         stack.setCount(1);
      }

      return new Attribute(stack);
   }
}

