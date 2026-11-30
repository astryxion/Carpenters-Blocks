package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.util.handler.FallbackTranslations;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

public class ItemBlockCarpenters extends BlockItem {
   public ItemBlockCarpenters(Block block) {
      super(block, new net.minecraft.world.item.Item.Properties());
   }

   public net.minecraft.network.chat.Component getName(ItemStack stack) {
      net.minecraft.network.chat.Component superName = super.getName(stack);
      String displayName = superName.getString();
      String unloc = this.getDescriptionId(stack) + ".name";
      if (displayName.endsWith(".name") || displayName.equals(unloc) || displayName.equals(this.getDescriptionId(stack))) {
         String fallback = FallbackTranslations.get(unloc);
         if (fallback == null) {
            fallback = FallbackTranslations.get(this.getDescriptionId(stack));
         }

         if (fallback != null) {
            return net.minecraft.network.chat.Component.literal(fallback);
         }
      }

      return superName;
   }
}

