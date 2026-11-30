package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.block.ItemBlockCarpentersSlope;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.minecraft.core.registries.BuiltInRegistries;

@EventBusSubscriber(
   modid = "carpentersblocks",
   bus = EventBusSubscriber.Bus.MOD,
   value = {Dist.CLIENT}
)
public class ModelRegistry {
   @SubscribeEvent
   public static void registerModels(ModelEvent.RegisterAdditional event) {
      for(Item item : ItemRegistry.ITEMS) {
         if (item != null && BuiltInRegistries.ITEM.getKey(item) != null) {
            if (item instanceof ItemBlockCarpentersSlope) {
               for(int meta = 0; meta < 5; ++meta) {
                  event.register(ModelResourceLocation.standalone(BuiltInRegistries.ITEM.getKey(item)));
               }
            } else {
               event.register(ModelResourceLocation.standalone(BuiltInRegistries.ITEM.getKey(item)));
            }
         }
      }

      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Модели предметов (" + ItemRegistry.ITEMS.size() + ") успешно зарегистрированы в ModelLoader.");
   }
}
