package com.astryxion.carpentersblocks.util.handler;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class FallbackTranslations {
   private static final Map<String, String> TRANSLATIONS = new HashMap();

   private static void putIfAbsent(String key, String value) {
      if (!TRANSLATIONS.containsKey(key)) {
         TRANSLATIONS.put(key, value);
      }

   }

   public static String get(String key) {
      return (String)TRANSLATIONS.get(key);
   }

   public static Map<String, String> getAll() {
      return TRANSLATIONS;
   }

   static {
      try {
         InputStream is = FallbackTranslations.class.getResourceAsStream("/assets/carpentersblocks/lang/en_us.lang");
         Throwable var1 = null;

         try {
            if (is != null) {
               BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
               Throwable var3 = null;

               try {
                  String line;
                  try {
                     while((line = reader.readLine()) != null) {
                        line = line.trim();
                        if (!line.isEmpty() && !line.startsWith("#")) {
                           int eq = line.indexOf(61);
                           if (eq != -1) {
                              String k = line.substring(0, eq).trim();
                              String v = line.substring(eq + 1).trim();
                              TRANSLATIONS.put(k, v);
                           }
                        }
                     }
                  } catch (Throwable var31) {
                     var3 = var31;
                     throw var31;
                  }
               } finally {
                  if (reader != null) {
                     if (var3 != null) {
                        try {
                           reader.close();
                        } catch (Throwable var30) {
                           var3.addSuppressed(var30);
                        }
                     } else {
                        reader.close();
                     }
                  }

               }
            }
         } catch (Throwable var33) {
            var1 = var33;
            throw var33;
         } finally {
            if (is != null) {
               if (var1 != null) {
                  try {
                     is.close();
                  } catch (Throwable var29) {
                     var1.addSuppressed(var29);
                  }
               } else {
                  is.close();
               }
            }

         }
      } catch (Throwable var35) {
      }

      putIfAbsent("block.carpentersblocks.blockcarpentersblock", "Carpenter's Block");
      putIfAbsent("block.carpentersblocks.blockcarpentersbarrier", "Carpenter's Barrier");
      putIfAbsent("block.carpentersblocks.blockcarpentersbed", "Carpenter's Bed");
      putIfAbsent("block.carpentersblocks.blockcarpentersbutton", "Carpenter's Button");
      putIfAbsent("block.carpentersblocks.blockcarpentersdaylightsensor", "Carpenter's Daylight Sensor");
      putIfAbsent("block.carpentersblocks.blockcarpenterscollapsibleblock", "Carpenter's Collapsible Block");
      putIfAbsent("block.carpentersblocks.blockcarpentersdoor", "Carpenter's Door");
      putIfAbsent("block.carpentersblocks.blockcarpentersgaragedoor", "Carpenter's Garage Door");
      putIfAbsent("block.carpentersblocks.blockcarpentersgate", "Carpenter's Gate");
      putIfAbsent("block.carpentersblocks.blockcarpentershatch", "Carpenter's Hatch");
      putIfAbsent("block.carpentersblocks.blockcarpentersladder", "Carpenter's Ladder");
      putIfAbsent("block.carpentersblocks.blockcarpenterslever", "Carpenter's Lever");
      putIfAbsent("block.carpentersblocks.blockcarpenterspressureplate", "Carpenter's Pressure Plate");
      putIfAbsent("block.carpentersblocks.blockcarpenterssafe", "Carpenter's Safe");
      putIfAbsent("block.carpentersblocks.blockcarpentersslope", "Carpenter's Slope");
      putIfAbsent("block.carpentersblocks.blockcarpentersstairs", "Carpenter's Stairs");
      putIfAbsent("block.carpentersblocks.blockcarpenterstorch", "Carpenter's Torch");
      putIfAbsent("block.carpentersblocks.blockcarpentersflowerpot", "Carpenter's Flower Pot");
      putIfAbsent("item.carpentersblocks.itemcarpentershammer", "Carpenter's Hammer");
      putIfAbsent("item.carpentersblocks.itemcarpenterschisel", "Carpenter's Chisel");
      putIfAbsent("item.carpentersblocks.itemcarpentersdoor", "Carpenter's Door");
      putIfAbsent("item.carpentersblocks.itemcarpentersbed", "Carpenter's Bed");
      putIfAbsent("item.carpentersblocks.itemcarpenterstile", "Carpenter's Tile");
      putIfAbsent("itemGroup.carpentersBlocks", "Carpenter's Blocks");
      putIfAbsent("itemGroup.carpentersBlocks.name", "Carpenter's Blocks");
      putIfAbsent("itemGroup.carpentersblocks", "Carpenter's Blocks");
      putIfAbsent("itemGroup.carpentersblocks.name", "Carpenter's Blocks");
      putIfAbsent("item.itemCarpentersHammer.name", "Carpenter's Hammer");
      putIfAbsent("item.itemCarpentersChisel.name", "Carpenter's Chisel");
      putIfAbsent("item.itemCarpentersDoor.name", "Carpenter's Door");
      putIfAbsent("item.itemCarpentersBed.name", "Carpenter's Bed");
      putIfAbsent("item.itemCarpentersTile.name", "Carpenter's Tile");
      putIfAbsent("tile.blockCarpentersBarrier.name", "Carpenter's Barrier");
      putIfAbsent("tile.blockCarpentersBed.name", "Carpenter's Bed");
      putIfAbsent("tile.blockCarpentersBlock.name", "Carpenter's Block");
      putIfAbsent("tile.blockCarpentersButton.name", "Carpenter's Button");
      putIfAbsent("tile.blockCarpentersDaylightSensor.name", "Carpenter's Daylight Sensor");
      putIfAbsent("tile.blockCarpentersCollapsibleBlock.name", "Carpenter's Collapsible Block");
      putIfAbsent("tile.blockCarpentersDoor.name", "Carpenter's Door");
      putIfAbsent("tile.blockCarpentersGarageDoor.name", "Carpenter's Garage Door");
      putIfAbsent("tile.blockCarpentersGate.name", "Carpenter's Gate");
      putIfAbsent("tile.blockCarpentersHatch.name", "Carpenter's Hatch");
      putIfAbsent("tile.blockCarpentersLadder.name", "Carpenter's Ladder");
      putIfAbsent("tile.blockCarpentersLever.name", "Carpenter's Lever");
      putIfAbsent("tile.blockCarpentersPressurePlate.name", "Carpenter's Pressure Plate");
      putIfAbsent("tile.blockCarpentersSafe.name", "Carpenter's Safe");
      putIfAbsent("tile.blockCarpentersSlope.name", "Carpenter's Slope");
      putIfAbsent("tile.blockCarpentersSlope.wedge.name", "Carpenter's Wedge Slope");
      putIfAbsent("tile.blockCarpentersSlope.obliqueInterior.name", "Carpenter's Oblique Interior Slope");
      putIfAbsent("tile.blockCarpentersSlope.obliqueExterior.name", "Carpenter's Oblique Exterior Slope");
      putIfAbsent("tile.blockCarpentersSlope.prism.name", "Carpenter's Prism Slope");
      putIfAbsent("tile.blockCarpentersSlope.prismWedge.name", "Carpenter's Prism Wedge Slope");
      putIfAbsent("tile.blockCarpentersStairs.name", "Carpenter's Stairs");
      putIfAbsent("tile.blockCarpentersTorch.name", "Carpenter's Torch");
      putIfAbsent("tile.blockCarpentersFlowerPot.name", "Carpenter's Flower Pot");
      putIfAbsent("message.polarity_pos.name", "POLARITY: Normal redstone output.");
      putIfAbsent("message.polarity_neg.name", "POLARITY: Inverted redstone output.");
      putIfAbsent("message.activation_iron.name", "ACTIVATION: Will behave like an iron door.");
      putIfAbsent("message.activation_wood.name", "ACTIVATION: Will behave like a wooden door.");
      putIfAbsent("message.trigger_player.name", "TRIGGER: Only activate for players.");
      putIfAbsent("message.trigger_monster.name", "TRIGGER: Only activate for monsters.");
      putIfAbsent("message.trigger_animal.name", "TRIGGER: Only activate for animals.");
      putIfAbsent("message.trigger_all.name", "TRIGGER: Activate for all entities.");
      putIfAbsent("message.safe_lock.name", "CONTROL: Safe locked.");
      putIfAbsent("message.safe_unlock.name", "CONTROL: Safe unlocked.");
      putIfAbsent("message.automation_all.name", "AUTOMATION: Items can be inserted and extracted.");
      putIfAbsent("message.automation_disabled.name", "AUTOMATION: Disabled.");
      putIfAbsent("message.automation_insert.name", "AUTOMATION: Items can be inserted only.");
      putIfAbsent("message.automation_extract.name", "AUTOMATION: Items can be extracted only.");
      putIfAbsent("message.block_lock.name", "CONTROL: This block is locked.");
      putIfAbsent("message.sensitivity_sleep.name", "SENSITIVITY: Toggles state at player sleep threshold (sunrise and sunset).");
      putIfAbsent("message.sensitivity_monsters.name", "SENSITIVITY: Toggles state at monster spawn light threshold (including storms).");
      putIfAbsent("message.sensitivity_dynamic.name", "SENSITIVITY: Redstone output changes based on position of the sun.");
   }
}

