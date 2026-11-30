package com.astryxion.carpentersblocks.mixin;

import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.lighting.BlockLightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockLightEngine.class)
public abstract class MixinBlockLightEngine {
   @Inject(method = "getEmission(JLnet/minecraft/world/level/block/state/BlockState;)I", at = @At("HEAD"), cancellable = true)
   private void carpentersblocks$getEmission(long packedPos, BlockState state, CallbackInfoReturnable<Integer> cir) {
      if (!(state.getBlock() instanceof BlockCoverable)) {
         return;
      }

      BlockGetter level = ((MixinLightEngineAccessor)this).carpentersblocks$getChunkSource().getLevel();
      if (level == null) {
         return;
      }

      BlockEntity tile = level.getBlockEntity(BlockPos.of(packedPos));
      if (tile instanceof TEBase te) {
         int light = te.getLightEmission();
         cir.setReturnValue(light > 0 ? light : 0);
      }
   }
}

