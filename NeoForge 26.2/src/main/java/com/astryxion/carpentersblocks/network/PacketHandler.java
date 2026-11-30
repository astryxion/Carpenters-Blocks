package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class PacketHandler {
   private static final String PROTOCOL = "1";

   public static void init() {
   }

   public static void init(IEventBus modBus) {
      modBus.addListener(PacketHandler::register);
   }

   public static void register(RegisterPayloadHandlersEvent event) {
      PayloadRegistrar registrar = event.registrar(PROTOCOL);
      registrar.playToServer(PacketActivateBlock.TYPE, PacketActivateBlock.STREAM_CODEC, PacketActivateBlock::handle);
      registrar.playToServer(PacketSlopeSelect.TYPE, PacketSlopeSelect.STREAM_CODEC, PacketSlopeSelect::handle);
      registrar.playToServer(PacketEnrichPlant.TYPE, PacketEnrichPlant.STREAM_CODEC, PacketEnrichPlant::handle);
      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Сетевые пакеты успешно зарегистрированы (всего: 3).");
   }

   public static void sendToServer(CustomPacketPayload message) {
      ClientPacketDistributor.sendToServer(message);
   }

   public static void sendTo(CustomPacketPayload message, ServerPlayer player) {
      PacketDistributor.sendToPlayer(player, message);
   }
}
