package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class PacketHandler {
   public static final ResourceLocation ACTIVATE = new ResourceLocation("carpentersblocks", "activate_block");
   public static final ResourceLocation SLOPE_SELECT = new ResourceLocation("carpentersblocks", "slope_select");
   public static final ResourceLocation ENRICH_PLANT = new ResourceLocation("carpentersblocks", "enrich_plant");

   public static void init() {
      ServerPlayNetworking.registerGlobalReceiver(ACTIVATE, (server, player, handler, buf, responseSender) -> {
         PacketActivateBlock message = PacketActivateBlock.decode(buf);
         server.execute(() -> PacketActivateBlock.Handler.handle(message, player));
      });
      ServerPlayNetworking.registerGlobalReceiver(SLOPE_SELECT, (server, player, handler, buf, responseSender) -> {
         PacketSlopeSelect message = PacketSlopeSelect.decode(buf);
         server.execute(() -> PacketSlopeSelect.Handler.handle(message, player));
      });
      ServerPlayNetworking.registerGlobalReceiver(ENRICH_PLANT, (server, player, handler, buf, responseSender) -> {
         PacketEnrichPlant message = PacketEnrichPlant.decode(buf);
         server.execute(() -> PacketEnrichPlant.Handler.handle(message, player));
      });
      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Ð¡ÐµÑ‚ÐµÐ²Ñ‹Ðµ Ð¿Ð°ÐºÐµÑ‚Ñ‹ ÑƒÑÐ¿ÐµÑˆÐ½Ð¾ Ð·Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ñ‹ (Ð²ÑÐµÐ³Ð¾: 3).");
   }

   public static void sendToServer(Object message) {
      FriendlyByteBuf buf = PacketByteBufs.create();
      ResourceLocation id = null;
      if (message instanceof PacketActivateBlock packet) {
         packet.toBytes(buf);
         id = ACTIVATE;
      } else if (message instanceof PacketSlopeSelect packet) {
         packet.toBytes(buf);
         id = SLOPE_SELECT;
      } else if (message instanceof PacketEnrichPlant packet) {
         packet.toBytes(buf);
         id = ENRICH_PLANT;
      }
      if (id != null) {
         try {
            Class.forName("net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking").getMethod("send", ResourceLocation.class, FriendlyByteBuf.class).invoke((Object)null, id, buf);
         } catch (Exception e) {
            throw new RuntimeException(e);
         }
      }
   }

   public static void sendTo(Object message, ServerPlayer player) {
   }
}

