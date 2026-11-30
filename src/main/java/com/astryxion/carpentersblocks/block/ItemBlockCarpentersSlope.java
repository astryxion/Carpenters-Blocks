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

   public void initializeClient(java.util.function.Consumer<net.neoforged.neoforge.client.extensions.common.IClientItemExtensions> consumer) {
      consumer.accept(new net.neoforged.neoforge.client.extensions.common.IClientItemExtensions() {
         public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
            return com.astryxion.carpentersblocks.client.renderer.slope.SlopeItemStackRenderer.INSTANCE;
         }
      });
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
            typed.set(DataComponents.CUSTOM_MODEL_DATA, new net.minecraft.world.item.component.CustomModelData(slopeMeta));
            items.add(typed);
         }
      }

   }

   public String getDescriptionId(ItemStack itemStack) {
      int damage = itemStack.getDamageValue();
      CustomData customData = itemStack.get(DataComponents.CUSTOM_DATA);
      if (customData != null && customData.copyTag().contains("cbSlope")) {
         damage = customData.copyTag().getInt("cbSlope");
      }
      return damage >= 0 && damage < BlockCarpentersSlope.slopeType.length ? super.getDescriptionId(itemStack) + "." + BlockCarpentersSlope.slopeType[damage] : super.getDescriptionId(itemStack);
   }
}
