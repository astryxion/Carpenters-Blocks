package com.astryxion.carpentersblocks.tileentity;

import java.lang.reflect.Field;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class TileEntityHelper {
   public static CompoundTag asCompound(ValueInput input) {
      try {
         for(Class<?> type = input.getClass(); type != null; type = type.getSuperclass()) {
            try {
               Field field = type.getDeclaredField("input");
               field.setAccessible(true);
               Object value = field.get(input);
               if (value instanceof CompoundTag tag) {
                  return tag;
               }
            } catch (NoSuchFieldException ignored) {
            }
         }
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException(e);
      }

      return new CompoundTag();
   }

   public static void mergeInto(ValueOutput output, CompoundTag nbt) {
      try {
         for(Class<?> type = output.getClass(); type != null; type = type.getSuperclass()) {
            try {
               Field field = type.getDeclaredField("output");
               field.setAccessible(true);
               Object value = field.get(output);
               if (value instanceof CompoundTag dest) {
                  dest.merge(nbt);
                  return;
               }
            } catch (NoSuchFieldException ignored) {
            }
         }
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException(e);
      }
   }

   public static ValueInput asInput(CompoundTag nbt, net.minecraft.core.HolderLookup.Provider registries) {
      return TagValueInput.create(ProblemReporter.DISCARDING, registries, nbt);
   }

   public static TagValueOutput asOutput(net.minecraft.core.HolderLookup.Provider registries) {
      return TagValueOutput.createWithContext(ProblemReporter.DISCARDING, registries);
   }

   public static void updateMappingsOnRead(TEBase te, CompoundTag nbt, net.minecraft.core.HolderLookup.Provider registries) {
      String TAG_METADATA = "metadata";
      String TAG_OWNER = "owner";
      String TAG_CHISEL_DESIGN = "chiselDesign";
      String TAG_DESIGN = "design";
      te.cbMetadata = nbt.getShortOr(TAG_METADATA, (short)0);
      te.cbDesign = nbt.getStringOr(TAG_DESIGN, "");
      te.cbOwner = nbt.getStringOr(TAG_OWNER, "");

      for(int idx = 0; idx < 7; ++idx) {
         te.cbChiselDesign[idx] = nbt.getStringOr(TAG_CHISEL_DESIGN + "_" + idx, "");
      }

      String TAG_ITEMSTACKS = "itemstacks";
      String TAG_COVER = "cover";
      String TAG_DYE = "dye";
      String TAG_OVERLAY = "overlay";
      String TAG_ILLUMINATOR = "illuminator";
      ListTag nbttaglist = nbt.getListOrEmpty(TAG_ITEMSTACKS);

      for(int idx = 0; idx < nbttaglist.size(); ++idx) {
         CompoundTag nbt1 = nbttaglist.getCompoundOrEmpty(idx);
         ItemStack tempStack = com.astryxion.carpentersblocks.util.Attribute.parseItemStack(nbt1, registries);
         if (!tempStack.isEmpty()) {
            tempStack.setCount(1);
            if (nbt1.contains(TAG_COVER)) {
               te.addAttribute(TEBase.ATTR_COVER[nbt1.getByteOr(TAG_COVER, (byte)0) & 255], tempStack);
            } else if (nbt1.contains(TAG_DYE)) {
               te.addAttribute(TEBase.ATTR_DYE[nbt1.getByteOr(TAG_DYE, (byte)0) & 255], tempStack);
            } else if (nbt1.contains(TAG_OVERLAY)) {
               te.addAttribute(TEBase.ATTR_OVERLAY[nbt1.getByteOr(TAG_OVERLAY, (byte)0) & 255], tempStack);
            } else if (nbt1.contains(TAG_ILLUMINATOR)) {
               te.addAttribute((byte)21, tempStack);
            }
         }
      }

      String TAG_PLANT_ITEMSTACKS = "pot_property";
      String TAG_SOIL = "soil";
      String TAG_PLANT = "plant";
      ListTag flowerPotList = nbt.getListOrEmpty(TAG_PLANT_ITEMSTACKS);

      for(int idx = 0; idx < flowerPotList.size(); ++idx) {
         CompoundTag nbt1 = flowerPotList.getCompoundOrEmpty(idx);
         ItemStack tempStack = com.astryxion.carpentersblocks.util.Attribute.parseItemStack(nbt1, registries);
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

