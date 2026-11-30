package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public class PacketHandler {
   public static void init() {
      PayloadTypeRegistry.serverboundPlay().register(PacketActivateBlock.TYPE, PacketActivateBlock.STREAM_CODEC);
      PayloadTypeRegistry.serverboundPlay().register(PacketSlopeSelect.TYPE, PacketSlopeSelect.STREAM_CODEC);
      PayloadTypeRegistry.serverboundPlay().register(PacketEnrichPlant.TYPE, PacketEnrichPlant.STREAM_CODEC);
      ServerPlayNetworking.registerGlobalReceiver(PacketActivateBlock.TYPE, (payload, context) -> {
         context.server().execute(() -> PacketActivateBlock.Handler.handle(payload, context.player()));
      });
      ServerPlayNetworking.registerGlobalReceiver(PacketSlopeSelect.TYPE, (payload, context) -> {
         context.server().execute(() -> PacketSlopeSelect.Handler.handle(payload, context.player()));
      });
      ServerPlayNetworking.registerGlobalReceiver(PacketEnrichPlant.TYPE, (payload, context) -> {
         context.server().execute(() -> PacketEnrichPlant.Handler.handle(payload, context.player()));
      });
      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Ð¡ÐµÑ‚ÐµÐ²Ñ‹Ðµ Ð¿Ð°ÐºÐµÑ‚Ñ‹ ÑƒÑÐ¿ÐµÑˆÐ½Ð¾ Ð·Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ñ‹ (Ð²ÑÐµÐ³Ð¾: 3).");
   }

   public static void sendToServer(Object message) {
      try {
         Class.forName("net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking").getMethod("send", CustomPacketPayload.class).invoke((Object)null, (CustomPacketPayload)message);
      } catch (Exception e) {
         throw new RuntimeException(e);
      }
   }

   public static void sendTo(Object message, ServerPlayer player) {
   }
}

