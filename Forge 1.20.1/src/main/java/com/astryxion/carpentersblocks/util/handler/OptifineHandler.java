package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class OptifineHandler {
   public static boolean enableOptifineIntegration = false;

   public static void init() {
      try {
         Class.forName("optifine.CustomColors");
         CarpentersBlocks.logger.info("[Carpenter's block (Port)] Optifine интеграция обнаружена.");
         enableOptifineIntegration = true;
      } catch (Throwable var1) {
         enableOptifineIntegration = false;
      }

   }

   public static int getColorMultiplier(BlockState state, BlockGetter blockAccess, BlockPos pos) {
      return 16777215;
   }
}
