package com.astryxion.carpentersblocks.mixin;

import com.astryxion.carpentersblocks.block.BlockCarpentersBed;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
   @Inject(method = "checkBedExists", at = @At("RETURN"), cancellable = true)
   private void carpentersblocks$checkBedExists(CallbackInfoReturnable<Boolean> cir) {
      if (Boolean.TRUE.equals(cir.getReturnValue())) {
         return;
      }

      LivingEntity self = (LivingEntity)(Object)this;
      boolean carpenterBed = self.getSleepingPos().map((pos) -> {
         return self.level().getBlockState(pos).getBlock() instanceof BlockCarpentersBed;
      }).orElse(false);
      if (carpenterBed) {
         cir.setReturnValue(true);
      }
   }
}
