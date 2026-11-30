package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.api.ICarpentersChisel;
import com.astryxion.carpentersblocks.api.ICarpentersHammer;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.util.EntityLivingUtil;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class PacketActivateBlock implements CustomPacketPayload {
   public static final Type<PacketActivateBlock> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("carpentersblocks", "activate_block"));
   public static final StreamCodec<FriendlyByteBuf, PacketActivateBlock> STREAM_CODEC = StreamCodec.of((buf, pkt) -> pkt.toBytes(buf), PacketActivateBlock::decode);
   private BlockPos pos;
   private int side;

   public PacketActivateBlock() {
   }

   public PacketActivateBlock(BlockPos pos, Direction facing) {
      this.pos = pos;
      this.side = facing != null ? facing.get3DDataValue() : 0;
   }

   public PacketActivateBlock(int x, int y, int z, int side) {
      this.pos = new BlockPos(x, y, z);
      this.side = side;
   }

   public void fromBytes(ByteBuf buf) {
      int x = buf.readInt();
      int y = buf.readInt();
      int z = buf.readInt();
      this.pos = new BlockPos(x, y, z);
      this.side = buf.readInt();
   }

   public void toBytes(ByteBuf buf) {
      buf.writeInt(this.pos.getX());
      buf.writeInt(this.pos.getY());
      buf.writeInt(this.pos.getZ());
      buf.writeInt(this.side);
   }

   public static PacketActivateBlock decode(FriendlyByteBuf buf) {
      PacketActivateBlock packet = new PacketActivateBlock();
      packet.fromBytes(buf);
      return packet;
   }

   public Type<PacketActivateBlock> type() {
      return TYPE;
   }

   public static class Handler {
      public static void handle(PacketActivateBlock message, ServerPlayer player) {
            ServerLevel world = (ServerLevel)player.level();
            BlockPos pos = message.pos;
            Direction facing = Direction.from3DDataValue(message.side);
            ItemStack held = player.getMainHandItem();
            BlockState state = world.getBlockState(pos);
            if (state.getBlock() instanceof BlockCoverable && !held.isEmpty() && (held.getItem() instanceof ICarpentersHammer || held.getItem() instanceof ICarpentersChisel)) {
               EventHandler.eventFace = message.side;
               ((BlockCoverable)state.getBlock()).attack(state, world, pos, player);
               return;
            }
            BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(pos), facing, pos, false);
            InteractionResult result = state.useWithoutItem(world, player, hit);
            if (result != InteractionResult.SUCCESS && !held.isEmpty() && held.getItem() instanceof BlockItem) {
               InteractionResult actionResult = held.useOn(new UseOnContext(player, InteractionHand.MAIN_HAND, hit));
               if (actionResult == InteractionResult.SUCCESS) {
                  EntityLivingUtil.decrementCurrentSlot(player);
               }
            }
      }
   }
}

