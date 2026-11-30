package com.astryxion.carpentersblocks.tileentity;

import com.astryxion.carpentersblocks.data.Torch;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.Level;

public class TECarpentersTorch extends TEBase {
   public TECarpentersTorch(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
      super(com.astryxion.carpentersblocks.util.registry.BlockRegistry.TE_TORCH, pos, state);
   }
   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, net.minecraft.core.HolderLookup.Provider registries) {
      Level world = this.getWorldObj();
      if (world != null && world.isClientSide()) {
         Torch data = new Torch();
         Torch.State existing_state = data.getState(this);
         super.onDataPacket(net, pkt, registries);
         if (data.getState(this).ordinal() > existing_state.ordinal()) {
            double[] headCoords = data.getHeadCoordinates(this);
            world.addParticle(ParticleTypes.LARGE_SMOKE, headCoords[0], headCoords[1], headCoords[2], (double)0.0F, (double)0.0F, (double)0.0F);
         }
      } else {
         super.onDataPacket(net, pkt, registries);
      }

   }

   protected int getDynamicLightValue() {
      int value = 0;
      Torch data = new Torch();
      switch (data.getState(this)) {
         case LIT:
            value = Blocks.TORCH.defaultBlockState().getLightEmission();
            break;
         case SMOLDERING:
            value = (int)((float)Blocks.TORCH.defaultBlockState().getLightEmission() * 0.66F);
      }

      return Math.max(value, super.getDynamicLightValue());
   }
}

