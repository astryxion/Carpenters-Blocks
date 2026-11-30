package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class PacketSlopeSelect implements CustomPacketPayload {
   public static final Type<PacketSlopeSelect> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("carpentersblocks", "slope_select"));
   public static final StreamCodec<FriendlyByteBuf, PacketSlopeSelect> STREAM_CODEC = StreamCodec.of((buf, pkt) -> pkt.toBytes(buf), PacketSlopeSelect::decode);
   private int slot;
   private boolean incDamage;

   public PacketSlopeSelect() {
   }

   public PacketSlopeSelect(int slot, boolean incDamage) {
      this.slot = slot;
      this.incDamage = incDamage;
   }

   public void fromBytes(ByteBuf buf) {
      this.slot = buf.readInt();
      this.incDamage = buf.readBoolean();
   }

   public void toBytes(ByteBuf buf) {
      buf.writeInt(this.slot);
      buf.writeBoolean(this.incDamage);
   }

   public static PacketSlopeSelect decode(FriendlyByteBuf buf) {
      PacketSlopeSelect packet = new PacketSlopeSelect();
      packet.fromBytes(buf);
      return packet;
   }

   public Type<PacketSlopeSelect> type() {
      return TYPE;
   }

   public static void handle(PacketSlopeSelect message, IPayloadContext ctx) {
      Handler.handle(message, ctx);
   }

   public static class Handler {
      public static void handle(PacketSlopeSelect message, IPayloadContext context) {
         context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
               return;
            }
            ItemStack itemStack = player.getInventory().getItem(message.slot);
            if (!itemStack.isEmpty() && BlockProperties.toBlock(itemStack).equals(BlockRegistry.blockCarpentersSlope)) {
               int maxDmg = BlockCarpentersSlope.slopeType.length - 1;
               int itemDmg = itemStack.getDamageValue();
               CustomData customData = itemStack.get(DataComponents.CUSTOM_DATA);
               if (customData != null) {
                  CompoundTag tag = customData.copyTag();
                  if (tag.contains("cbSlope")) {
                     itemDmg = tag.getInt("cbSlope");
                  }
               }
               itemDmg += message.incDamage ? 1 : -1;
               if (itemDmg > maxDmg) {
                  itemDmg = 0;
               } else if (itemDmg < 0) {
                  itemDmg = maxDmg;
               }

               itemStack.setDamageValue(itemDmg);
               final int slopeMeta = itemDmg;
               CustomData.update(DataComponents.CUSTOM_DATA, itemStack, (tag) -> {
                  tag.putInt("cbSlope", slopeMeta);
               });
            }

         });
      }
   }
}
