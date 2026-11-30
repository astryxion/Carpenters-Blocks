package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.block.BlockCarpentersBarrier;
import com.astryxion.carpentersblocks.block.BlockCarpentersBed;
import com.astryxion.carpentersblocks.block.BlockCarpentersBlock;
import com.astryxion.carpentersblocks.block.BlockCarpentersButton;
import com.astryxion.carpentersblocks.block.BlockCarpentersCollapsibleBlock;
import com.astryxion.carpentersblocks.block.BlockCarpentersDaylightSensor;
import com.astryxion.carpentersblocks.block.BlockCarpentersDoor;
import com.astryxion.carpentersblocks.block.BlockCarpentersFlowerPot;
import com.astryxion.carpentersblocks.block.BlockCarpentersGarageDoor;
import com.astryxion.carpentersblocks.block.BlockCarpentersGate;
import com.astryxion.carpentersblocks.block.BlockCarpentersHatch;
import com.astryxion.carpentersblocks.block.BlockCarpentersLadder;
import com.astryxion.carpentersblocks.block.BlockCarpentersLever;
import com.astryxion.carpentersblocks.block.BlockCarpentersPressurePlate;
import com.astryxion.carpentersblocks.block.BlockCarpentersSafe;
import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.block.BlockCarpentersStairs;
import com.astryxion.carpentersblocks.block.BlockCarpentersTorch;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import java.util.function.Supplier;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersDaylightSensor;
import com.astryxion.carpentersblocks.tileentity.TECarpentersFlowerPot;
import com.astryxion.carpentersblocks.tileentity.TECarpentersGarageDoor;
import com.astryxion.carpentersblocks.tileentity.TECarpentersSafe;
import com.astryxion.carpentersblocks.tileentity.TECarpentersTorch;

public class BlockRegistry {
   public static Block blockCarpentersBarrier;
   public static Block blockCarpentersBed;
   public static Block blockCarpentersBlock;
   public static Block blockCarpentersButton;
   public static Block blockCarpentersCollapsibleBlock;
   public static Block blockCarpentersDaylightSensor;
   public static Block blockCarpentersDoor;
   public static Block blockCarpentersFlowerPot;
   public static Block blockCarpentersGarageDoor;
   public static Block blockCarpentersGate;
   public static Block blockCarpentersHatch;
   public static Block blockCarpentersLadder;
   public static Block blockCarpentersLever;
   public static Block blockCarpentersPressurePlate;
   public static Block blockCarpentersSafe;
   public static Block blockCarpentersSlope;
   public static Block blockCarpentersStairs;
   public static Block blockCarpentersTorch;
   public static boolean enableBarrier = true;
   public static boolean enableBed = true;
   public static boolean enableButton = true;
   public static boolean enableCollapsibleBlock = true;
   public static boolean enableDaylightSensor = true;
   public static boolean enableDoor = true;
   public static boolean enableFlowerPot = true;
   public static boolean enableGarageDoor = true;
   public static boolean enableGate = true;
   public static boolean enableHatch = true;
   public static boolean enableLadder = true;
   public static boolean enableLever = true;
   public static boolean enablePressurePlate = true;
   public static boolean enableSafe = true;
   public static boolean enableSlope = true;
   public static boolean enableStairs = true;
   public static boolean enableTorch = true;
   public static final List<Block> BLOCKS = new ArrayList();
   public static BlockEntityType<TEBase> TE_BASE;
   public static BlockEntityType<TECarpentersDaylightSensor> TE_DAYLIGHT;
   public static BlockEntityType<TECarpentersFlowerPot> TE_FLOWERPOT;
   public static BlockEntityType<TECarpentersGarageDoor> TE_GARAGE;
   public static BlockEntityType<TECarpentersSafe> TE_SAFE;
   public static BlockEntityType<TECarpentersTorch> TE_TORCH;

   public static FeatureRegistry.BooleanValue ENABLE_BARRIER;
   public static FeatureRegistry.BooleanValue ENABLE_BED;
   public static FeatureRegistry.BooleanValue ENABLE_BUTTON;
   public static FeatureRegistry.BooleanValue ENABLE_COLLAPSIBLE_BLOCK;
   public static FeatureRegistry.BooleanValue ENABLE_DAYLIGHT_SENSOR;
   public static FeatureRegistry.BooleanValue ENABLE_DOOR;
   public static FeatureRegistry.BooleanValue ENABLE_FLOWER_POT;
   public static FeatureRegistry.BooleanValue ENABLE_GARAGE_DOOR;
   public static FeatureRegistry.BooleanValue ENABLE_GATE;
   public static FeatureRegistry.BooleanValue ENABLE_HATCH;
   public static FeatureRegistry.BooleanValue ENABLE_LADDER;
   public static FeatureRegistry.BooleanValue ENABLE_LEVER;
   public static FeatureRegistry.BooleanValue ENABLE_PRESSURE_PLATE;
   public static FeatureRegistry.BooleanValue ENABLE_SAFE;
   public static FeatureRegistry.BooleanValue ENABLE_SLOPE;
   public static FeatureRegistry.BooleanValue ENABLE_STAIRS;
   public static FeatureRegistry.BooleanValue ENABLE_TORCH;

   public static void preInit(FeatureRegistry.Builder config) {
      config.push("blocks");
      ENABLE_BARRIER = config.define("Enable Barrier", enableBarrier);
      ENABLE_BED = config.define("Enable Bed", enableBed);
      ENABLE_BUTTON = config.define("Enable Button", enableButton);
      ENABLE_COLLAPSIBLE_BLOCK = config.define("Enable Collapsible Block", enableCollapsibleBlock);
      ENABLE_DAYLIGHT_SENSOR = config.define("Enable Daylight Sensor", enableDaylightSensor);
      ENABLE_DOOR = config.define("Enable Door", enableDoor);
      ENABLE_FLOWER_POT = config.define("Enable Flower Pot", enableFlowerPot);
      ENABLE_GARAGE_DOOR = config.define("Enable Garage Door", enableGarageDoor);
      ENABLE_GATE = config.define("Enable Gate", enableGate);
      ENABLE_HATCH = config.define("Enable Hatch", enableHatch);
      ENABLE_LADDER = config.define("Enable Ladder", enableLadder);
      ENABLE_LEVER = config.define("Enable Lever", enableLever);
      ENABLE_PRESSURE_PLATE = config.define("Enable Pressure Plate", enablePressurePlate);
      ENABLE_SAFE = config.define("Enable Safe", enableSafe);
      ENABLE_SLOPE = config.define("Enable Slope", enableSlope);
      ENABLE_STAIRS = config.define("Enable Stairs", enableStairs);
      ENABLE_TORCH = config.define("Enable Torch", enableTorch);
      config.pop();
   }

   public static void apply() {
      enableBarrier = ENABLE_BARRIER.get();
      enableBed = ENABLE_BED.get();
      enableButton = ENABLE_BUTTON.get();
      enableCollapsibleBlock = ENABLE_COLLAPSIBLE_BLOCK.get();
      enableDaylightSensor = ENABLE_DAYLIGHT_SENSOR.get();
      enableDoor = ENABLE_DOOR.get();
      enableFlowerPot = ENABLE_FLOWER_POT.get();
      enableGarageDoor = ENABLE_GARAGE_DOOR.get();
      enableGate = ENABLE_GATE.get();
      enableHatch = ENABLE_HATCH.get();
      enableLadder = ENABLE_LADDER.get();
      enableLever = ENABLE_LEVER.get();
      enablePressurePlate = ENABLE_PRESSURE_PLATE.get();
      enableSafe = ENABLE_SAFE.get();
      enableSlope = ENABLE_SLOPE.get();
      enableStairs = ENABLE_STAIRS.get();
      enableTorch = ENABLE_TORCH.get();
   }

   public static ResourceKey<Block> pendingBlockKey;

   private static Block registerBlock(Supplier<Block> factory, String name) {
      Identifier id = Identifier.fromNamespaceAndPath("carpentersblocks", name.toLowerCase(java.util.Locale.ROOT));
      pendingBlockKey = ResourceKey.create(Registries.BLOCK, id);
      Block block = factory.get();
      Registry.register(BuiltInRegistries.BLOCK, id, block);
      BLOCKS.add(block);
      return block;
   }

   public static void register() {
      registerBlocksInternal();
      TE_BASE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_base"), net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(TEBase::new, BLOCKS.toArray(new Block[0])).build());
      if (blockCarpentersDaylightSensor != null) {
         TE_DAYLIGHT = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_daylight_sensor"), net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(TECarpentersDaylightSensor::new, blockCarpentersDaylightSensor).build());
      }
      if (blockCarpentersFlowerPot != null) {
         TE_FLOWERPOT = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_flower_pot"), net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(TECarpentersFlowerPot::new, blockCarpentersFlowerPot).build());
      }
      if (blockCarpentersGarageDoor != null) {
         TE_GARAGE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_garage_door"), net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(TECarpentersGarageDoor::new, blockCarpentersGarageDoor).build());
      }
      if (blockCarpentersSafe != null) {
         TE_SAFE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_safe"), net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(TECarpentersSafe::new, blockCarpentersSafe).build());
      }
      if (blockCarpentersTorch != null) {
         TE_TORCH = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_torch"), net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder.create(TECarpentersTorch::new, blockCarpentersTorch).build());
      }
   }

   private static void registerBlocksInternal() {
      BLOCKS.clear();
      blockCarpentersBlock = registerBlock(() -> new BlockCarpentersBlock(MapColor.WOOD), "blockCarpentersBlock");
      com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersBlock, 5, 20);
      if (enableBarrier) {
         blockCarpentersBarrier = registerBlock(() -> new BlockCarpentersBarrier(MapColor.WOOD), "blockCarpentersBarrier");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersBarrier, 5, 20);
      }

      if (enableBed) {
         blockCarpentersBed = registerBlock(() -> new BlockCarpentersBed(MapColor.WOOD), "blockCarpentersBed");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersBed, 5, 20);
      }

      if (enableButton) {
         blockCarpentersButton = registerBlock(() -> new BlockCarpentersButton(MapColor.NONE), "blockCarpentersButton");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersButton, 5, 20);
      }

      if (enableCollapsibleBlock) {
         blockCarpentersCollapsibleBlock = registerBlock(() -> new BlockCarpentersCollapsibleBlock(MapColor.WOOD), "blockCarpentersCollapsibleBlock");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersCollapsibleBlock, 5, 20);
      }

      if (enableDaylightSensor) {
         blockCarpentersDaylightSensor = registerBlock(() -> new BlockCarpentersDaylightSensor(MapColor.WOOD), "blockCarpentersDaylightSensor");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersDaylightSensor, 5, 20);
      }

      if (enableDoor) {
         blockCarpentersDoor = registerBlock(() -> new BlockCarpentersDoor(MapColor.WOOD), "blockCarpentersDoor");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersDoor, 5, 20);
      }

      if (enableFlowerPot) {
         blockCarpentersFlowerPot = registerBlock(() -> new BlockCarpentersFlowerPot(MapColor.NONE), "blockCarpentersFlowerPot");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersFlowerPot, 5, 20);
      }

      if (enableGarageDoor) {
         blockCarpentersGarageDoor = registerBlock(() -> new BlockCarpentersGarageDoor(MapColor.WOOD), "blockCarpentersGarageDoor");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersGarageDoor, 5, 20);
      }

      if (enableGate) {
         blockCarpentersGate = registerBlock(() -> new BlockCarpentersGate(MapColor.WOOD), "blockCarpentersGate");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersGate, 5, 20);
      }

      if (enableHatch) {
         blockCarpentersHatch = registerBlock(() -> new BlockCarpentersHatch(MapColor.WOOD), "blockCarpentersHatch");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersHatch, 5, 20);
      }

      if (enableLadder) {
         blockCarpentersLadder = registerBlock(() -> new BlockCarpentersLadder(MapColor.WOOD), "blockCarpentersLadder");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersLadder, 5, 20);
      }

      if (enableLever) {
         blockCarpentersLever = registerBlock(() -> new BlockCarpentersLever(MapColor.NONE), "blockCarpentersLever");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersLever, 5, 20);
      }

      if (enablePressurePlate) {
         blockCarpentersPressurePlate = registerBlock(() -> new BlockCarpentersPressurePlate(MapColor.NONE), "blockCarpentersPressurePlate");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersPressurePlate, 5, 20);
      }

      if (enableSafe) {
         blockCarpentersSafe = registerBlock(() -> new BlockCarpentersSafe(MapColor.WOOD), "blockCarpentersSafe");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersSafe, 5, 20);
      }

      if (enableSlope) {
         blockCarpentersSlope = registerBlock(() -> new BlockCarpentersSlope(MapColor.WOOD), "blockCarpentersSlope");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersSlope, 5, 20);
      }

      if (enableStairs) {
         blockCarpentersStairs = registerBlock(() -> new BlockCarpentersStairs(MapColor.WOOD), "blockCarpentersStairs");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersStairs, 5, 20);
      }

      if (enableTorch) {
         blockCarpentersTorch = registerBlock(() -> new BlockCarpentersTorch(MapColor.NONE), "blockCarpentersTorch");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersTorch, 5, 20);
      }

      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Ð—Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ð¾ Ð±Ð»Ð¾ÐºÐ¾Ð²: " + BLOCKS.size());
   }
}

