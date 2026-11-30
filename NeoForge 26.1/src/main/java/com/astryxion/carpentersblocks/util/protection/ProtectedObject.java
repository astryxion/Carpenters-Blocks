package com.astryxion.carpentersblocks.util.protection;

import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.api.distmarker.Dist;

public class ProtectedObject {
   public Player entityPlayer;

   public ProtectedObject(Player entityPlayer) {
      this.entityPlayer = entityPlayer;
   }

   public String toString() {
      if (this.entityPlayer == null) {
         return "";
      } else {
         if (!this.entityPlayer.level().isClientSide() && this.entityPlayer instanceof ServerPlayer) {
            ServerPlayer playerMP = (ServerPlayer)this.entityPlayer;
            if (playerMP.level().getServer() != null && playerMP.level().getServer().usesAuthentication()) {
               return this.entityPlayer.getUUID().toString();
            }
         }

         return this.entityPlayer.getName().getString();
      }
   }
}
