package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.block.ItemBlockCarpentersSlope;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.model.ModelLoadingRegistry;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.Item;

@Environment(EnvType.CLIENT)
public class ModelRegistry {
   public static void register() {
      ModelLoadingRegistry.INSTANCE.registerModelProvider((manager, out) -> {
         for(Item item : ItemRegistry.ITEMS) {
            if (item != null && net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item) != null) {
               if (item instanceof ItemBlockCarpentersSlope) {
                  for(int meta = 0; meta < 5; ++meta) {
                     out.accept(new ModelResourceLocation(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item), "inventory"));
                  }
               } else {
                  out.accept(new ModelResourceLocation(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item), "inventory"));
               }
            }
         }
      });
      CarpentersBlocks.logger.info("[Carpenter's block (Port)] ÐœÐ¾Ð´ÐµÐ»Ð¸ Ð¿Ñ€ÐµÐ´Ð¼ÐµÑ‚Ð¾Ð² (" + ItemRegistry.ITEMS.size() + ") ÑƒÑÐ¿ÐµÑˆÐ½Ð¾ Ð·Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ñ‹ Ð² ModelLoader.");
   }
}

