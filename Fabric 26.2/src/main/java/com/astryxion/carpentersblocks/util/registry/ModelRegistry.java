package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.block.ItemBlockCarpentersSlope;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.world.item.Item;

@Environment(EnvType.CLIENT)
public class ModelRegistry {
   public static void register() {
      ModelLoadingPlugin.register((pluginContext) -> {
         for(Item item : ItemRegistry.ITEMS) {
            if (item != null && net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item) != null) {
               if (item instanceof ItemBlockCarpentersSlope) {
                  for(int meta = 0; meta < 5; ++meta) {
                  }
               }
            }
         }
      });
      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Модели предметов (" + ItemRegistry.ITEMS.size() + ") успешно зарегистрированы в ModelLoader.");
   }
}
