package com.astryxion.carpentersblocks.tileentity;

import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;

public class TECarpentersGarageDoor extends TEBase {
   public TECarpentersGarageDoor(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
      super(com.astryxion.carpentersblocks.util.registry.BlockRegistry.TE_GARAGE, pos, state);
   }
   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, net.minecraft.core.HolderLookup.Provider registries) {
      super.onDataPacket(net, pkt, registries);
   }
}

