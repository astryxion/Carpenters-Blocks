package com.astryxion.carpentersblocks.tileentity;

import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

public class TileEntityHelper {
   public static void updateMappingsOnRead(TEBase te, CompoundTag nbt, net.minecraft.core.HolderLookup.Provider registries) {
      String TAG_METADATA = "metadata";
      String TAG_OWNER = "owner";
      String TAG_CHISEL_DESIGN = "chiselDesign";
      String TAG_DESIGN = "design";
      te.cbMetadata = nbt.getShort(TAG_METADATA);
      te.cbDesign = nbt.getString(TAG_DESIGN);
      te.cbOwner = nbt.getString(TAG_OWNER);

      for(int idx = 0; idx < 7; ++idx) {
         te.cbChiselDesign[idx] = nbt.getString(TAG_CHISEL_DESIGN + "_" + idx);
      }

      String TAG_ITEMSTACKS = "itemstacks";
      String TAG_COVER = "cover";
      String TAG_DYE = "dye";
      String TAG_OVERLAY = "overlay";
      String TAG_ILLUMINATOR = "illuminator";
      ListTag nbttaglist = nbt.getList(TAG_ITEMSTACKS, 10);

      for(int idx = 0; idx < nbttaglist.size(); ++idx) {
         CompoundTag nbt1 = nbttaglist.getCompound(idx);
         ItemStack tempStack = ItemStack.parseOptional(registries, nbt1);
         if (!tempStack.isEmpty()) {
            tempStack.setCount(1);
            if (nbt1.contains(TAG_COVER)) {
               te.addAttribute(TEBase.ATTR_COVER[nbt1.getByte(TAG_COVER) & 255], tempStack);
            } else if (nbt1.contains(TAG_DYE)) {
               te.addAttribute(TEBase.ATTR_DYE[nbt1.getByte(TAG_DYE) & 255], tempStack);
            } else if (nbt1.contains(TAG_OVERLAY)) {
               te.addAttribute(TEBase.ATTR_OVERLAY[nbt1.getByte(TAG_OVERLAY) & 255], tempStack);
            } else if (nbt1.contains(TAG_ILLUMINATOR)) {
               te.addAttribute((byte)21, tempStack);
            }
         }
      }

      String TAG_PLANT_ITEMSTACKS = "pot_property";
      String TAG_SOIL = "soil";
      String TAG_PLANT = "plant";
      ListTag flowerPotList = nbt.getList(TAG_PLANT_ITEMSTACKS, 10);

      for(int idx = 0; idx < flowerPotList.size(); ++idx) {
         CompoundTag nbt1 = flowerPotList.getCompound(idx);
         ItemStack tempStack = ItemStack.parseOptional(registries, nbt1);
         if (!tempStack.isEmpty()) {
            tempStack.setCount(1);
            if (nbt1.contains(TAG_SOIL)) {
               te.addAttribute((byte)23, tempStack);
            } else if (nbt1.contains(TAG_PLANT)) {
               te.addAttribute((byte)22, tempStack);
            }
         }
      }

   }
}

