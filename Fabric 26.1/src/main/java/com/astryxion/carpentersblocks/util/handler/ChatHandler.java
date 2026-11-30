package com.astryxion.carpentersblocks.util.handler;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.locale.Language;

public class ChatHandler {
   public static void sendMessageToPlayer(String string, Player entityPlayer) {
      sendMessageToPlayer(string, entityPlayer, true);
   }

   public static void sendMessageToPlayer(String string, Player entityPlayer, boolean styled) {
      if (entityPlayer != null) {
         Component chat;
         if (Language.getInstance().has(string)) {
            chat = Component.translatable(string);
         } else {
            String fallback = FallbackTranslations.get(string);
            if (fallback != null) {
               chat = Component.literal(fallback);
            } else {
               chat = Component.translatable(string);
            }
         }

         if (styled) {
            chat = chat.copy().withStyle(ChatFormatting.GOLD);
         }

         entityPlayer.sendSystemMessage(chat);
      }

   }

   public static String getDefaultTranslation(ItemStack itemStack) {
      return itemStack != null && !itemStack.isEmpty() ? itemStack.getHoverName().getString() : "";
   }
}

