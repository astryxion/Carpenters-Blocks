package com.astryxion.carpentersblocks.tileentity;

import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.level.Level;

public class TECarpentersFlowerPot extends TEBase {
   public TECarpentersFlowerPot(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
      super(com.astryxion.carpentersblocks.util.registry.BlockRegistry.TE_FLOWERPOT, pos, state);
   }
   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, net.minecraft.core.HolderLookup.Provider registries) {
      Level world = this.getWorldObj();
      if (world != null && world.isClientSide()) {
         boolean wasEnriched = this.hasAttribute((byte)24);
         super.onDataPacket(net, pkt, registries);
         if (!wasEnriched && this.hasAttribute((byte)24)) {
            BoneMealItem.addGrowthParticles(world, this.getBlockPos(), 15);
         }
      } else {
         super.onDataPacket(net, pkt, registries);
      }

   }
}

