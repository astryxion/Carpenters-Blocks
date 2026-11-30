package com.astryxion.carpentersblocks.util;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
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
         ResourceLocation regName = BuiltInRegistries.ITEM.getKey(itemStack.getItem());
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
         this.itemStack.save(registries, nbt);
      }

      nbt.putString("cbUniqueId", this.uniqueId != null ? this.uniqueId : "");
      return nbt;
   }

   public static Attribute loadAttributeFromNBT(CompoundTag nbt, HolderLookup.Provider registries) {
      ItemStack stack = ItemStack.parseOptional(registries, nbt);
      if (stack.isEmpty()) {
         String uuid = nbt.getString("cbUniqueId");
         if (uuid.contains(":")) {
            Item item = (Item)BuiltInRegistries.ITEM.get(ResourceLocation.parse(uuid));
            if (item != null) {
               stack = new ItemStack(item, 1);
               stack.setDamageValue(nbt.getShort("Damage"));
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

