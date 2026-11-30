package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ShadersHandler {
   public static boolean enableShadersModCoreIntegration = false;
   public static boolean oldLighting = true;

   public static void init() {
      try {
         Class.forName("net.optifine.shaders.Shaders");
         CarpentersBlocks.logger.info("[Carpenter's block (Port)] Shaders интеграция обнаружена.");
         enableShadersModCoreIntegration = true;
      } catch (Throwable var1) {
         enableShadersModCoreIntegration = false;
      }

   }

   public static void update() {
   }
}
