package com.astryxion.carpentersblocks.compat;

import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

@JeiPlugin
public class CarpentersJeiPlugin implements IModPlugin {
   public ResourceLocation getPluginUid() {
      return ResourceLocation.fromNamespaceAndPath("carpentersblocks", "jei");
   }

   public void registerItemSubtypes(ISubtypeRegistration registration) {
      if (BlockRegistry.blockCarpentersSlope == null) {
         return;
      }
      registration.registerSubtypeInterpreter(VanillaTypes.ITEM_STACK, BlockRegistry.blockCarpentersSlope.asItem(), new IIngredientSubtypeInterpreter<ItemStack>() {
         public String apply(ItemStack stack, UidContext context) {
            CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
            if (customData != null && customData.copyTag().contains("cbSlope")) {
               int meta = customData.copyTag().getInt("cbSlope");
               if (meta >= 0 && meta < BlockCarpentersSlope.slopeType.length) {
                  return BlockCarpentersSlope.slopeType[meta];
               }
            }
            int damage = stack.getDamageValue();
            if (damage >= 0 && damage < BlockCarpentersSlope.slopeType.length) {
               return BlockCarpentersSlope.slopeType[damage];
            }
            return IIngredientSubtypeInterpreter.NONE;
         }
      });
   }
}

