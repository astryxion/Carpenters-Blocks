package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.block.ItemBlockCarpenters;
import com.astryxion.carpentersblocks.block.ItemBlockCarpentersSlope;
import com.astryxion.carpentersblocks.item.ItemCarpentersBed;
import com.astryxion.carpentersblocks.item.ItemCarpentersChisel;
import com.astryxion.carpentersblocks.item.ItemCarpentersDoor;
import com.astryxion.carpentersblocks.item.ItemCarpentersHammer;
import com.astryxion.carpentersblocks.item.ItemCarpentersTile;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(
   modid = "carpentersblocks"
)
public class ItemRegistry {
   public static Item itemCarpentersHammer;
   public static Item itemCarpentersChisel;
   public static Item itemCarpentersDoor;
   public static Item itemCarpentersBed;
   public static Item itemCarpentersTile;
   public static boolean enableHammer = true;
   public static boolean enableChisel = true;
   public static boolean enableTile = true;
   public static int itemCarpentersToolsUses = 400;
   public static boolean itemCarpentersToolsDamageable = true;
   public static double itemHammerDamageChanceFromSlopes = (double)0.75F;
   public static double itemHammerDamageChanceFromStairs = (double)1.0F;
   public static double itemHammerDamageChanceFromCollapsible = 0.2;
   public static final List<Item> ITEMS = new ArrayList();
   public static ModConfigSpec.BooleanValue ENABLE_HAMMER;
   public static ModConfigSpec.BooleanValue ENABLE_CHISEL;
   public static ModConfigSpec.BooleanValue ENABLE_TILE;
   public static ModConfigSpec.IntValue ITEM_CARPENTERS_TOOLS_USES;
   public static ModConfigSpec.BooleanValue ITEM_CARPENTERS_TOOLS_DAMAGEABLE;
   public static ModConfigSpec.DoubleValue ITEM_HAMMER_DAMAGE_CHANCE_FROM_SLOPES;
   public static ModConfigSpec.DoubleValue ITEM_HAMMER_DAMAGE_CHANCE_FROM_STAIRS;
   public static ModConfigSpec.DoubleValue ITEM_HAMMER_DAMAGE_CHANCE_FROM_COLLAPSIBLE;

   public static void preInit(ModConfigSpec.Builder config) {
      config.push("items");
      ENABLE_HAMMER = config.define("Enable Hammer", enableHammer);
      ENABLE_CHISEL = config.define("Enable Chisel", enableChisel);
      ENABLE_TILE = config.define("Enable Tile", enableTile);
      ITEM_CARPENTERS_TOOLS_USES = config.defineInRange("Vanilla Tool Uses", itemCarpentersToolsUses, 1, Integer.MAX_VALUE);
      ITEM_CARPENTERS_TOOLS_DAMAGEABLE = config.define("Vanilla Tools Damageable", itemCarpentersToolsDamageable);
      ITEM_HAMMER_DAMAGE_CHANCE_FROM_SLOPES = config.defineInRange("itemHammerDamageChanceFromSlopes", itemHammerDamageChanceFromSlopes, 0.0D, 1.0D);
      ITEM_HAMMER_DAMAGE_CHANCE_FROM_STAIRS = config.defineInRange("itemHammerDamageChanceFromStairs", itemHammerDamageChanceFromStairs, 0.0D, 1.0D);
      ITEM_HAMMER_DAMAGE_CHANCE_FROM_COLLAPSIBLE = config.defineInRange("itemHammerDamageChanceFromCollapsible", itemHammerDamageChanceFromCollapsible, 0.0D, 1.0D);
      config.pop();
   }

   public static void apply() {
      enableHammer = ENABLE_HAMMER.get();
      enableChisel = ENABLE_CHISEL.get();
      enableTile = ENABLE_TILE.get();
      itemCarpentersToolsUses = ITEM_CARPENTERS_TOOLS_USES.get();
      itemCarpentersToolsDamageable = ITEM_CARPENTERS_TOOLS_DAMAGEABLE.get();
      itemHammerDamageChanceFromSlopes = ITEM_HAMMER_DAMAGE_CHANCE_FROM_SLOPES.get();
      itemHammerDamageChanceFromStairs = ITEM_HAMMER_DAMAGE_CHANCE_FROM_STAIRS.get();
      itemHammerDamageChanceFromCollapsible = ITEM_HAMMER_DAMAGE_CHANCE_FROM_COLLAPSIBLE.get();
   }

   public static ResourceKey<Item> pendingItemKey;

   private static Item registerItem(RegisterEvent.RegisterHelper<Item> helper, Supplier<Item> factory, String name) {
      Identifier id = Identifier.fromNamespaceAndPath("carpentersblocks", name.toLowerCase(java.util.Locale.ROOT));
      pendingItemKey = ResourceKey.create(Registries.ITEM, id);
      Item item = factory.get();
      helper.register(id, item);
      ITEMS.add(item);
      return item;
   }

   @SubscribeEvent
   public static void registerItems(RegisterEvent event) {
      if (!event.getRegistryKey().equals(Registries.ITEM)) {
         return;
      }
      event.register(Registries.ITEM, (helper) -> {
         ITEMS.clear();

         for(Block block : BlockRegistry.BLOCKS) {
            if (block != BlockRegistry.blockCarpentersDoor && block != BlockRegistry.blockCarpentersBed) {
               Identifier blockId = BuiltInRegistries.BLOCK.getKey(block);
               pendingItemKey = ResourceKey.create(Registries.ITEM, blockId);
               BlockItem itemBlock;
               if (block == BlockRegistry.blockCarpentersSlope) {
                  itemBlock = new ItemBlockCarpentersSlope(block);
               } else {
                  itemBlock = new ItemBlockCarpenters(block);
               }

               helper.register(blockId, itemBlock);
               ITEMS.add(itemBlock);
            }
         }

         if (enableHammer) {
            itemCarpentersHammer = registerItem(helper, ItemCarpentersHammer::new, "itemCarpentersHammer");
         }

         if (enableChisel) {
            itemCarpentersChisel = registerItem(helper, ItemCarpentersChisel::new, "itemCarpentersChisel");
         }

         if (enableTile) {
            itemCarpentersTile = registerItem(helper, ItemCarpentersTile::new, "itemCarpentersTile");
         }

         if (BlockRegistry.enableDoor && BlockRegistry.blockCarpentersDoor != null) {
            itemCarpentersDoor = registerItem(helper, ItemCarpentersDoor::new, "itemCarpentersDoor");
         }

         if (BlockRegistry.enableBed) {
            itemCarpentersBed = registerItem(helper, ItemCarpentersBed::new, "itemCarpentersBed");
         }

         CarpentersBlocks.logger.info("[Carpenter's block (Port)] Зарегистрировано предметов: " + ITEMS.size());
      });
   }
}
