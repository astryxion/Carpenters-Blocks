package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.block.ItemBlockCarpentersSlope;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.registries.ForgeRegistries;

@EventBusSubscriber(
   modid = "carpentersblocks",
   bus = EventBusSubscriber.Bus.MOD,
   value = {Dist.CLIENT}
)
public class ModelRegistry {
   @SubscribeEvent
   public static void registerModels(ModelEvent.RegisterAdditional event) {
      for(Item item : ItemRegistry.ITEMS) {
         if (item != null && ForgeRegistries.ITEMS.getKey(item) != null) {
            if (item instanceof ItemBlockCarpentersSlope) {
               for(int meta = 0; meta < 5; ++meta) {
                  event.register(new ModelResourceLocation(ForgeRegistries.ITEMS.getKey(item), "inventory"));
               }
            } else {
               event.register(new ModelResourceLocation(ForgeRegistries.ITEMS.getKey(item), "inventory"));
            }
         }
      }

      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Модели предметов (" + ItemRegistry.ITEMS.size() + ") успешно зарегистрированы в ModelLoader.");
   }
}
