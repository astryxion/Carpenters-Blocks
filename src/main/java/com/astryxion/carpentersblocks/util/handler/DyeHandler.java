package com.astryxion.carpentersblocks.util.handler;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;

public class DyeHandler {
   private static final Map<String, Integer> dyeMap = new HashMap();
   public static final int[] DYE_COLORS = new int[]{1973019, 11743532, 3887386, 5320730, 2437522, 8073150, 2651799, 11250603, 4408131, 14188952, 4312372, 14602026, 6719955, 12801229, 15435844, 15790320};

   public static int getVanillaDmgValue(ItemStack itemStack) {
      int color = getColor(itemStack);

      for(int idx = 0; idx < DYE_COLORS.length; ++idx) {
         if (color == DYE_COLORS[idx]) {
            return 15 - idx;
         }
      }

      return 15;
   }

   public static String getOreDictName(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         if (itemStack.getItem() instanceof DyeItem) {
            DyeColor dyeColor = itemStack.get(net.minecraft.core.component.DataComponents.DYE);
            if (dyeColor == null) {
               dyeColor = itemStack.get(net.minecraft.core.component.DataComponents.BASE_COLOR);
            }
            if (dyeColor != null) {
               return dyeName(dyeColor);
            }
         }

         if (itemStack.is(Tags.Items.DYES_BLACK)) {
            return "dyeBlack";
         }
         if (itemStack.is(Tags.Items.DYES_RED)) {
            return "dyeRed";
         }
         if (itemStack.is(Tags.Items.DYES_GREEN)) {
            return "dyeGreen";
         }
         if (itemStack.is(Tags.Items.DYES_BROWN)) {
            return "dyeBrown";
         }
         if (itemStack.is(Tags.Items.DYES_BLUE)) {
            return "dyeBlue";
         }
         if (itemStack.is(Tags.Items.DYES_PURPLE)) {
            return "dyePurple";
         }
         if (itemStack.is(Tags.Items.DYES_CYAN)) {
            return "dyeCyan";
         }
         if (itemStack.is(Tags.Items.DYES_LIGHT_GRAY)) {
            return "dyeLightGray";
         }
         if (itemStack.is(Tags.Items.DYES_GRAY)) {
            return "dyeGray";
         }
         if (itemStack.is(Tags.Items.DYES_PINK)) {
            return "dyePink";
         }
         if (itemStack.is(Tags.Items.DYES_LIME)) {
            return "dyeLime";
         }
         if (itemStack.is(Tags.Items.DYES_YELLOW)) {
            return "dyeYellow";
         }
         if (itemStack.is(Tags.Items.DYES_LIGHT_BLUE)) {
            return "dyeLightBlue";
         }
         if (itemStack.is(Tags.Items.DYES_MAGENTA)) {
            return "dyeMagenta";
         }
         if (itemStack.is(Tags.Items.DYES_ORANGE)) {
            return "dyeOrange";
         }
         if (itemStack.is(Tags.Items.DYES_WHITE)) {
            return "dyeWhite";
         }
      }

      return "Unknown";
   }

   private static String dyeName(DyeColor color) {
      switch (color) {
         case BLACK:
            return "dyeBlack";
         case RED:
            return "dyeRed";
         case GREEN:
            return "dyeGreen";
         case BROWN:
            return "dyeBrown";
         case BLUE:
            return "dyeBlue";
         case PURPLE:
            return "dyePurple";
         case CYAN:
            return "dyeCyan";
         case LIGHT_GRAY:
            return "dyeLightGray";
         case GRAY:
            return "dyeGray";
         case PINK:
            return "dyePink";
         case LIME:
            return "dyeLime";
         case YELLOW:
            return "dyeYellow";
         case LIGHT_BLUE:
            return "dyeLightBlue";
         case MAGENTA:
            return "dyeMagenta";
         case ORANGE:
            return "dyeOrange";
         case WHITE:
         default:
            return "dyeWhite";
      }
   }

   public static boolean isDye(ItemStack itemStack, boolean allowWhite) {
      if (itemStack != null && !itemStack.isEmpty()) {
         String name = getOreDictName(itemStack);
         return dyeMap.containsKey(name) && (!name.equals("dyeWhite") || allowWhite);
      } else {
         return false;
      }
   }

   public static int getColor(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         return getColor(getOreDictName(itemStack));
      } else {
         return 16777215;
      }
   }

   public static int getColor(String dye) {
      Integer dyeLookup = (Integer)dyeMap.get(dye);
      return dyeLookup != null ? dyeLookup : 16777215;
   }

   public static int getColorFromMeta(int meta) {
      return meta >= 0 && meta < DYE_COLORS.length ? DYE_COLORS[meta] : 16777215;
   }

   static {
      dyeMap.put("dyeBlack", DYE_COLORS[0]);
      dyeMap.put("dyeRed", DYE_COLORS[1]);
      dyeMap.put("dyeGreen", DYE_COLORS[2]);
      dyeMap.put("dyeBrown", DYE_COLORS[3]);
      dyeMap.put("dyeBlue", DYE_COLORS[4]);
      dyeMap.put("dyePurple", DYE_COLORS[5]);
      dyeMap.put("dyeCyan", DYE_COLORS[6]);
      dyeMap.put("dyeLightGray", DYE_COLORS[7]);
      dyeMap.put("dyeGray", DYE_COLORS[8]);
      dyeMap.put("dyePink", DYE_COLORS[9]);
      dyeMap.put("dyeLime", DYE_COLORS[10]);
      dyeMap.put("dyeYellow", DYE_COLORS[11]);
      dyeMap.put("dyeLightBlue", DYE_COLORS[12]);
      dyeMap.put("dyeMagenta", DYE_COLORS[13]);
      dyeMap.put("dyeOrange", DYE_COLORS[14]);
      dyeMap.put("dyeWhite", DYE_COLORS[15]);
   }
}
