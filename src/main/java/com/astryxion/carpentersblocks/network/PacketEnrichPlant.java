package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.EntityLivingUtil;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class PacketEnrichPlant implements CustomPacketPayload {
   public static final Type<PacketEnrichPlant> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("carpentersblocks", "enrich_plant"));
   public static final StreamCodec<FriendlyByteBuf, PacketEnrichPlant> STREAM_CODEC = StreamCodec.of((buf, pkt) -> pkt.toBytes(buf), PacketEnrichPlant::decode);
   private BlockPos pos;
   private int hexColor;

   public PacketEnrichPlant() {
   }

   public PacketEnrichPlant(BlockPos pos, int hexColor) {
      this.pos = pos;
      this.hexColor = hexColor;
   }

   public PacketEnrichPlant(int x, int y, int z, int hexColor) {
      this.pos = new BlockPos(x, y, z);
      this.hexColor = hexColor;
   }

   public void fromBytes(ByteBuf buf) {
      int x = buf.readInt();
      int y = buf.readInt();
      int z = buf.readInt();
      this.pos = new BlockPos(x, y, z);
      this.hexColor = buf.readInt();
   }

   public void toBytes(ByteBuf buf) {
      buf.writeInt(this.pos.getX());
      buf.writeInt(this.pos.getY());
      buf.writeInt(this.pos.getZ());
      buf.writeInt(this.hexColor);
   }

   public static PacketEnrichPlant decode(FriendlyByteBuf buf) {
      PacketEnrichPlant packet = new PacketEnrichPlant();
      packet.fromBytes(buf);
      return packet;
   }

   public Type<PacketEnrichPlant> type() {
      return TYPE;
   }

   public static void handle(PacketEnrichPlant message, IPayloadContext ctx) {
      Handler.handle(message, ctx);
   }

   public static class Handler {
      public static void handle(PacketEnrichPlant message, IPayloadContext context) {
         context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
               return;
            }
            ServerLevel world = (ServerLevel)player.level();
            BlockEntity te = world.getBlockEntity(message.pos);
            if (te instanceof TEBase) {
               TEBase base = (TEBase)te;
               if (message.hexColor != 16777215 && !base.hasAttribute((byte)24)) {
                  base.addAttribute((byte)24, new ItemStack(Items.BONE_MEAL));
                  EntityLivingUtil.decrementCurrentSlot(player);
               }
            }

         });
      }
   }
}
