package com.astryxion.carpentersblocks.mixin;

import com.astryxion.carpentersblocks.block.BlockCarpentersBed;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {
   @Inject(method = "startSleeping", at = @At("HEAD"), cancellable = true)
   private void carpentersblocks$startSleeping(BlockPos bedPosition, CallbackInfoReturnable<Boolean> cir) {
      LivingEntity self = (LivingEntity)(Object)this;
      if (!(self.level().getBlockState(bedPosition).getBlock() instanceof BlockCarpentersBed)) {
         return;
      }

      if (self.isPassenger()) {
         self.stopRiding();
      }

      self.setPos((double)bedPosition.getX() + 0.5D, (double)bedPosition.getY() + 0.6875D, (double)bedPosition.getZ() + 0.5D);
      self.setPose(Pose.SLEEPING);
      self.setSleepingPos(bedPosition);
      self.setDeltaMovement(Vec3.ZERO);
      cir.setReturnValue(true);
   }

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
