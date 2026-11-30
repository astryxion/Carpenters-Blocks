package com.astryxion.carpentersblocks.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;

public class ItemBlockCarpentersSlope extends ItemBlockCarpenters {
   public ItemBlockCarpentersSlope(Block block) {
      super(block);
   }

   public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
      consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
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
            typed.getOrCreateTag().putInt("cbSlope", i);
            items.add(typed);
         }
      }

   }

   public String getDescriptionId(ItemStack itemStack) {
      int damage = itemStack.getDamageValue();
      if (itemStack.hasTag() && itemStack.getTag().contains("cbSlope")) {
         damage = itemStack.getTag().getInt("cbSlope");
      }
      return damage >= 0 && damage < BlockCarpentersSlope.slopeType.length ? super.getDescriptionId(itemStack) + "." + BlockCarpentersSlope.slopeType[damage] : super.getDescriptionId(itemStack);
   }
}
