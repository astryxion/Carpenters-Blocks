package com.astryxion.carpentersblocks.tileentity;

public class TECarpentersDaylightSensor extends TEBase {
   public TECarpentersDaylightSensor(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
      super(com.astryxion.carpentersblocks.util.registry.BlockRegistry.TE_DAYLIGHT, pos, state);
   }
   public void update() {
      if (this.getLevel() != null && !this.getLevel().isClientSide() && this.getLevel().getGameTime() % 20L == 0L) {
         if (this.getBlockState().getBlock() instanceof com.astryxion.carpentersblocks.block.BlockCarpentersDaylightSensor sensor) {
            sensor.updateLightLevel(this.getLevel(), this.getBlockPos());
         }
      }

   }
}
