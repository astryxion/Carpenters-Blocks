package com.astryxion.carpentersblocks.block;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;

public class ItemBlockCarpentersSlope extends ItemBlockCarpenters {
   public ItemBlockCarpentersSlope(Block block) {
      super(block);
   }

   public int getDamageValue(int damageValue) {
      return damageValue;
   }

   public void fillItemCategory(CreativeModeTab tab, NonNullList<ItemStack> items) {
      if (tab != null) {
         for(int i = 0; i < BlockCarpentersSlope.slopeType.length; ++i) {
            ItemStack typed = new ItemStack(this, 1);
            typed.setDamageValue(i);
            final int slopeMeta = i;
            CustomData.update(DataComponents.CUSTOM_DATA, typed, (tag) -> tag.putInt("cbSlope", slopeMeta));
            items.add(typed);
         }
      }

   }

   public net.minecraft.network.chat.Component getName(ItemStack itemStack) {
      int damage = itemStack.getDamageValue();
      CustomData customData = itemStack.get(DataComponents.CUSTOM_DATA);
      if (customData != null && customData.copyTag().contains("cbSlope")) {
         damage = customData.copyTag().getIntOr("cbSlope", 0);
      }
      String key = damage >= 0 && damage < BlockCarpentersSlope.slopeType.length ? this.getDescriptionId() + "." + BlockCarpentersSlope.slopeType[damage] : this.getDescriptionId();
      String fallback = com.astryxion.carpentersblocks.util.handler.FallbackTranslations.get(key + ".name");
      if (fallback == null) {
         fallback = com.astryxion.carpentersblocks.util.handler.FallbackTranslations.get(key);
      }

      return fallback != null ? net.minecraft.network.chat.Component.literal(fallback) : net.minecraft.network.chat.Component.translatable(key);
   }
}

