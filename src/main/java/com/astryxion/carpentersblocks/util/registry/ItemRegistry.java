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
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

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
   public static FeatureRegistry.BooleanValue ENABLE_HAMMER;
   public static FeatureRegistry.BooleanValue ENABLE_CHISEL;
   public static FeatureRegistry.BooleanValue ENABLE_TILE;
   public static FeatureRegistry.IntValue ITEM_CARPENTERS_TOOLS_USES;
   public static FeatureRegistry.BooleanValue ITEM_CARPENTERS_TOOLS_DAMAGEABLE;
   public static FeatureRegistry.DoubleValue ITEM_HAMMER_DAMAGE_CHANCE_FROM_SLOPES;
   public static FeatureRegistry.DoubleValue ITEM_HAMMER_DAMAGE_CHANCE_FROM_STAIRS;
   public static FeatureRegistry.DoubleValue ITEM_HAMMER_DAMAGE_CHANCE_FROM_COLLAPSIBLE;

   public static void preInit(FeatureRegistry.Builder config) {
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

   private static Item registerItem(Supplier<Item> factory, String name) {
      Identifier id = Identifier.fromNamespaceAndPath("carpentersblocks", name.toLowerCase(java.util.Locale.ROOT));
      pendingItemKey = ResourceKey.create(Registries.ITEM, id);
      Item item = factory.get();
      Registry.register(BuiltInRegistries.ITEM, id, item);
      ITEMS.add(item);
      return item;
   }

   public static void register() {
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

            Registry.register(BuiltInRegistries.ITEM, blockId, itemBlock);
            ITEMS.add(itemBlock);
         }
      }

      if (enableHammer) {
         itemCarpentersHammer = registerItem(ItemCarpentersHammer::new, "itemCarpentersHammer");
      }

      if (enableChisel) {
         itemCarpentersChisel = registerItem(ItemCarpentersChisel::new, "itemCarpentersChisel");
      }

      if (enableTile) {
         itemCarpentersTile = registerItem(ItemCarpentersTile::new, "itemCarpentersTile");
      }

      if (BlockRegistry.enableDoor && BlockRegistry.blockCarpentersDoor != null) {
         itemCarpentersDoor = registerItem(ItemCarpentersDoor::new, "itemCarpentersDoor");
      }

      if (BlockRegistry.enableBed) {
         itemCarpentersBed = registerItem(ItemCarpentersBed::new, "itemCarpentersBed");
      }

      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Ð—Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ð¾ Ð¿Ñ€ÐµÐ´Ð¼ÐµÑ‚Ð¾Ð²: " + ITEMS.size());
   }
}

