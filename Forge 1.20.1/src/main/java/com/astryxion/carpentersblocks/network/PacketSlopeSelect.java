package com.astryxion.carpentersblocks.network;

import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import io.netty.buffer.ByteBuf;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

public class PacketSlopeSelect {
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

   public static class Handler {
      public static void handle(PacketSlopeSelect message, Supplier<NetworkEvent.Context> ctx) {
         NetworkEvent.Context context = ctx.get();
         ServerPlayer player = context.getSender();
         context.enqueueWork(() -> {
            ItemStack itemStack = player.getInventory().getItem(message.slot);
            if (!itemStack.isEmpty() && BlockProperties.toBlock(itemStack).equals(BlockRegistry.blockCarpentersSlope)) {
               int maxDmg = BlockCarpentersSlope.slopeType.length - 1;
               int itemDmg = itemStack.getDamageValue();
               if (itemStack.hasTag() && itemStack.getTag().contains("cbSlope")) {
                  itemDmg = itemStack.getTag().getInt("cbSlope");
               }
               itemDmg += message.incDamage ? 1 : -1;
               if (itemDmg > maxDmg) {
                  itemDmg = 0;
               } else if (itemDmg < 0) {
                  itemDmg = maxDmg;
               }

               itemStack.setDamageValue(itemDmg);
               itemStack.getOrCreateTag().putInt("cbSlope", itemDmg);
            }

         });
         context.setPacketHandled(true);
      }
   }
}
