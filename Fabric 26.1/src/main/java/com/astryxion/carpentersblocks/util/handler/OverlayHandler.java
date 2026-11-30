package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;

public class OverlayHandler {
   public static final Map<String, Overlay> overlayMap = new HashMap();

   public static void init() {
      overlayMap.clear();

      for(String name : FeatureRegistry.overlayItems) {
         if (name.contains(":")) {
            String itemName = name.substring(0, name.indexOf(":"));
            String overlayType = name.substring(name.indexOf(":") + 1).toLowerCase();
            Overlay overlay = OverlayHandler.Overlay.NONE;
            if (overlayType.equals("grass")) {
               overlay = OverlayHandler.Overlay.GRASS;
            } else if (overlayType.equals("snow")) {
               overlay = OverlayHandler.Overlay.SNOW;
            } else if (overlayType.equals("web")) {
               overlay = OverlayHandler.Overlay.WEB;
            } else if (overlayType.equals("vine")) {
               overlay = OverlayHandler.Overlay.VINE;
            } else if (overlayType.equals("hay")) {
               overlay = OverlayHandler.Overlay.HAY;
            } else if (overlayType.equals("mycelium")) {
               overlay = OverlayHandler.Overlay.MYCELIUM;
            }

            if (overlay != OverlayHandler.Overlay.NONE) {
               overlayMap.put(itemName, overlay);
            }
         }
      }

   }

   public static boolean coversFullSide(Overlay overlay, int side) {
      switch (overlay) {
         case GRASS:
         case SNOW:
         case HAY:
         case MYCELIUM:
            return side == 1;
         case WEB:
         case VINE:
            return true;
         default:
            return true;
      }
   }

   public static Overlay getOverlayType(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         Overlay overlay = (Overlay)overlayMap.get(itemStack.getDisplayName());
         if (overlay == null && itemStack.getItem() != null && net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(itemStack.getItem()) != null) {
            overlay = (Overlay)overlayMap.get(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(itemStack.getItem()).getPath());
         }

         return overlay != null ? overlay : OverlayHandler.Overlay.NONE;
      } else {
         return OverlayHandler.Overlay.NONE;
      }
   }

   public static boolean isOverlay(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         return overlayMap.containsKey(itemStack.getDisplayName()) || itemStack.getItem() != null && net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(itemStack.getItem()) != null && overlayMap.containsKey(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(itemStack.getItem()).getPath());
      } else {
         return false;
      }
   }

   public static enum Overlay {
      NONE,
      GRASS,
      SNOW,
      WEB,
      VINE,
      HAY,
      MYCELIUM;

      public ItemStack getItemStack() {
         switch (this) {
            case GRASS:
               return new ItemStack(Blocks.GRASS_BLOCK);
            case SNOW:
               return new ItemStack(Blocks.SNOW_BLOCK);
            case WEB:
               return new ItemStack(Blocks.COBWEB);
            case VINE:
               return new ItemStack(Blocks.VINE);
            case HAY:
               return new ItemStack(Blocks.HAY_BLOCK);
            case MYCELIUM:
               return new ItemStack(Blocks.MYCELIUM);
            default:
               return ItemStack.EMPTY;
         }
      }
   }
}

