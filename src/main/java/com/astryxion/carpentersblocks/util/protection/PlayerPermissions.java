package com.astryxion.carpentersblocks.util.protection;

import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.players.NameAndId;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;

public class PlayerPermissions {
   public static boolean isOp(Player entityPlayer) {
      if (!entityPlayer.level().isClientSide() && entityPlayer instanceof ServerPlayer) {
         ServerPlayer mp = (ServerPlayer)entityPlayer;
         MinecraftServer server = mp.level().getServer();
         return server != null && server.getPlayerList().isOp(new NameAndId(entityPlayer.getGameProfile()));
      } else {
         return false;
      }
   }

   public static boolean hasElevatedPermission(IProtected object, Player entityPlayer, boolean enforceOwnership) {
      if (!enforceOwnership && !FeatureRegistry.enableOwnership) {
         return true;
      } else {
         if (!entityPlayer.level().isClientSide() && entityPlayer instanceof ServerPlayer) {
            ServerPlayer mp = (ServerPlayer)entityPlayer;
            MinecraftServer server = mp.level().getServer();
            if (server != null && server.isSingleplayer()) {
               return true;
            }
         }

         return isOp(entityPlayer) ? true : isOwner(object, entityPlayer);
      }
   }

   private static boolean isOwner(IProtected object, Player entityPlayer) {
      if (object != null && object.getOwner() != null && !object.getOwner().isEmpty()) {
         try {
            UUID.fromString(object.getOwner());
            return object.getOwner().equals(entityPlayer.getUUID().toString());
         } catch (IllegalArgumentException var3) {
            return object.getOwner().equals(entityPlayer.getName());
         }
      } else {
         return true;
      }
   }
}

