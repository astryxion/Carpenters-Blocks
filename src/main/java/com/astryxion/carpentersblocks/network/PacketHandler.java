package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class PacketHandler {
   private static final String PROTOCOL = "1";
   public static final SimpleChannel INSTANCE;
   private static int packetId;

   public static void init() {
      INSTANCE.messageBuilder(PacketActivateBlock.class, packetId++, NetworkDirection.PLAY_TO_SERVER).encoder(PacketActivateBlock::toBytes).decoder(PacketActivateBlock::decode).consumerMainThread(PacketActivateBlock.Handler::handle).add();
      INSTANCE.messageBuilder(PacketSlopeSelect.class, packetId++, NetworkDirection.PLAY_TO_SERVER).encoder(PacketSlopeSelect::toBytes).decoder(PacketSlopeSelect::decode).consumerMainThread(PacketSlopeSelect.Handler::handle).add();
      INSTANCE.messageBuilder(PacketEnrichPlant.class, packetId++, NetworkDirection.PLAY_TO_SERVER).encoder(PacketEnrichPlant::toBytes).decoder(PacketEnrichPlant::decode).consumerMainThread(PacketEnrichPlant.Handler::handle).add();
      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Сетевые пакеты успешно зарегистрированы (всего: " + packetId + ").");
   }

   public static void sendToServer(Object message) {
      INSTANCE.sendToServer(message);
   }

   public static void sendTo(Object message, ServerPlayer player) {
      INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), message);
   }

   public static void sendToAllAround(Object message, PacketDistributor.TargetPoint point) {
      INSTANCE.send(PacketDistributor.NEAR.with(() -> point), message);
   }

   public static void sendToDimension(Object message, int dimensionId) {
      ResourceLocation loc = dimensionId == -1 ? new ResourceLocation("minecraft", "the_nether") : dimensionId == 1 ? new ResourceLocation("minecraft", "the_end") : new ResourceLocation("minecraft", "overworld");
      INSTANCE.send(PacketDistributor.DIMENSION.with(() -> net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.DIMENSION, loc)), message);
   }

   public static void sendToAll(Object message) {
      INSTANCE.send(PacketDistributor.ALL.noArg(), message);
   }

   static {
      INSTANCE = NetworkRegistry.ChannelBuilder.named(new ResourceLocation("carpentersblocks", "main")).networkProtocolVersion(() -> PROTOCOL).clientAcceptedVersions(PROTOCOL::equals).serverAcceptedVersions(PROTOCOL::equals).simpleChannel();
      packetId = 0;
   }
}
