package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ShadersHandler {
   public static boolean enableShadersModCoreIntegration = false;
   public static boolean oldLighting = true;

   public static void init() {
      try {
         Class.forName("net.optifine.shaders.Shaders");
         CarpentersBlocks.logger.info("[Carpenter's block (Port)] Shaders Ð¸Ð½Ñ‚ÐµÐ³Ñ€Ð°Ñ†Ð¸Ñ Ð¾Ð±Ð½Ð°Ñ€ÑƒÐ¶ÐµÐ½Ð°.");
         enableShadersModCoreIntegration = true;
      } catch (Throwable var1) {
         enableShadersModCoreIntegration = false;
      }

   }

   public static void update() {
   }
}

