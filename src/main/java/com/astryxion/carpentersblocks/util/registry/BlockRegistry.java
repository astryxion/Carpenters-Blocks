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
import net.neoforged.neoforge.common.ModConfigSpec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersDaylightSensor;
import com.astryxion.carpentersblocks.tileentity.TECarpentersFlowerPot;
import com.astryxion.carpentersblocks.tileentity.TECarpentersGarageDoor;
import com.astryxion.carpentersblocks.tileentity.TECarpentersSafe;
import com.astryxion.carpentersblocks.tileentity.TECarpentersTorch;

@EventBusSubscriber(
   modid = "carpentersblocks"
)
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

   public static ModConfigSpec.BooleanValue ENABLE_BARRIER;
   public static ModConfigSpec.BooleanValue ENABLE_BED;
   public static ModConfigSpec.BooleanValue ENABLE_BUTTON;
   public static ModConfigSpec.BooleanValue ENABLE_COLLAPSIBLE_BLOCK;
   public static ModConfigSpec.BooleanValue ENABLE_DAYLIGHT_SENSOR;
   public static ModConfigSpec.BooleanValue ENABLE_DOOR;
   public static ModConfigSpec.BooleanValue ENABLE_FLOWER_POT;
   public static ModConfigSpec.BooleanValue ENABLE_GARAGE_DOOR;
   public static ModConfigSpec.BooleanValue ENABLE_GATE;
   public static ModConfigSpec.BooleanValue ENABLE_HATCH;
   public static ModConfigSpec.BooleanValue ENABLE_LADDER;
   public static ModConfigSpec.BooleanValue ENABLE_LEVER;
   public static ModConfigSpec.BooleanValue ENABLE_PRESSURE_PLATE;
   public static ModConfigSpec.BooleanValue ENABLE_SAFE;
   public static ModConfigSpec.BooleanValue ENABLE_SLOPE;
   public static ModConfigSpec.BooleanValue ENABLE_STAIRS;
   public static ModConfigSpec.BooleanValue ENABLE_TORCH;

   public static void preInit(ModConfigSpec.Builder config) {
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

   private static Block registerBlock(RegisterEvent.RegisterHelper<Block> helper, Supplier<Block> factory, String name) {
      Identifier id = Identifier.fromNamespaceAndPath("carpentersblocks", name.toLowerCase(java.util.Locale.ROOT));
      pendingBlockKey = ResourceKey.create(Registries.BLOCK, id);
      Block block = factory.get();
      helper.register(id, block);
      BLOCKS.add(block);
      return block;
   }

   @SubscribeEvent
   public static void registerBlocks(RegisterEvent event) {
      if (!event.getRegistryKey().equals(Registries.BLOCK)) {
         if (event.getRegistryKey().equals(Registries.BLOCK_ENTITY_TYPE)) {
            event.register(Registries.BLOCK_ENTITY_TYPE, (helper) -> {
               TE_BASE = new BlockEntityType<>(TEBase::new, BLOCKS.toArray(new Block[0]));
               helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_base"), TE_BASE);
               if (blockCarpentersDaylightSensor != null) {
                  TE_DAYLIGHT = new BlockEntityType<>(TECarpentersDaylightSensor::new, blockCarpentersDaylightSensor);
                  helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_daylight_sensor"), TE_DAYLIGHT);
               }
               if (blockCarpentersFlowerPot != null) {
                  TE_FLOWERPOT = new BlockEntityType<>(TECarpentersFlowerPot::new, blockCarpentersFlowerPot);
                  helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_flower_pot"), TE_FLOWERPOT);
               }
               if (blockCarpentersGarageDoor != null) {
                  TE_GARAGE = new BlockEntityType<>(TECarpentersGarageDoor::new, blockCarpentersGarageDoor);
                  helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_garage_door"), TE_GARAGE);
               }
               if (blockCarpentersSafe != null) {
                  TE_SAFE = new BlockEntityType<>(TECarpentersSafe::new, blockCarpentersSafe);
                  helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_safe"), TE_SAFE);
               }
               if (blockCarpentersTorch != null) {
                  TE_TORCH = new BlockEntityType<>(TECarpentersTorch::new, blockCarpentersTorch);
                  helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_torch"), TE_TORCH);
               }
            });
         }
         return;
      }
      event.register(Registries.BLOCK, (helper) -> {
      registerBlocksInternal(helper);
      });
   }

   private static void registerBlocksInternal(RegisterEvent.RegisterHelper<Block> event) {
      BLOCKS.clear();
      blockCarpentersBlock = registerBlock(event, () -> new BlockCarpentersBlock(MapColor.WOOD), "blockCarpentersBlock");
      com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersBlock, 5, 20);
      if (enableBarrier) {
         blockCarpentersBarrier = registerBlock(event, () -> new BlockCarpentersBarrier(MapColor.WOOD), "blockCarpentersBarrier");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersBarrier, 5, 20);
      }

      if (enableBed) {
         blockCarpentersBed = registerBlock(event, () -> new BlockCarpentersBed(MapColor.WOOD), "blockCarpentersBed");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersBed, 5, 20);
      }

      if (enableButton) {
         blockCarpentersButton = registerBlock(event, () -> new BlockCarpentersButton(MapColor.NONE), "blockCarpentersButton");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersButton, 5, 20);
      }

      if (enableCollapsibleBlock) {
         blockCarpentersCollapsibleBlock = registerBlock(event, () -> new BlockCarpentersCollapsibleBlock(MapColor.WOOD), "blockCarpentersCollapsibleBlock");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersCollapsibleBlock, 5, 20);
      }

      if (enableDaylightSensor) {
         blockCarpentersDaylightSensor = registerBlock(event, () -> new BlockCarpentersDaylightSensor(MapColor.WOOD), "blockCarpentersDaylightSensor");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersDaylightSensor, 5, 20);
      }

      if (enableDoor) {
         blockCarpentersDoor = registerBlock(event, () -> new BlockCarpentersDoor(MapColor.WOOD), "blockCarpentersDoor");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersDoor, 5, 20);
      }

      if (enableFlowerPot) {
         blockCarpentersFlowerPot = registerBlock(event, () -> new BlockCarpentersFlowerPot(MapColor.NONE), "blockCarpentersFlowerPot");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersFlowerPot, 5, 20);
      }

      if (enableGarageDoor) {
         blockCarpentersGarageDoor = registerBlock(event, () -> new BlockCarpentersGarageDoor(MapColor.WOOD), "blockCarpentersGarageDoor");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersGarageDoor, 5, 20);
      }

      if (enableGate) {
         blockCarpentersGate = registerBlock(event, () -> new BlockCarpentersGate(MapColor.WOOD), "blockCarpentersGate");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersGate, 5, 20);
      }

      if (enableHatch) {
         blockCarpentersHatch = registerBlock(event, () -> new BlockCarpentersHatch(MapColor.WOOD), "blockCarpentersHatch");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersHatch, 5, 20);
      }

      if (enableLadder) {
         blockCarpentersLadder = registerBlock(event, () -> new BlockCarpentersLadder(MapColor.WOOD), "blockCarpentersLadder");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersLadder, 5, 20);
      }

      if (enableLever) {
         blockCarpentersLever = registerBlock(event, () -> new BlockCarpentersLever(MapColor.NONE), "blockCarpentersLever");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersLever, 5, 20);
      }

      if (enablePressurePlate) {
         blockCarpentersPressurePlate = registerBlock(event, () -> new BlockCarpentersPressurePlate(MapColor.NONE), "blockCarpentersPressurePlate");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersPressurePlate, 5, 20);
      }

      if (enableSafe) {
         blockCarpentersSafe = registerBlock(event, () -> new BlockCarpentersSafe(MapColor.WOOD), "blockCarpentersSafe");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersSafe, 5, 20);
      }

      if (enableSlope) {
         blockCarpentersSlope = registerBlock(event, () -> new BlockCarpentersSlope(MapColor.WOOD), "blockCarpentersSlope");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersSlope, 5, 20);
      }

      if (enableStairs) {
         blockCarpentersStairs = registerBlock(event, () -> new BlockCarpentersStairs(MapColor.WOOD), "blockCarpentersStairs");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersStairs, 5, 20);
      }

      if (enableTorch) {
         blockCarpentersTorch = registerBlock(event, () -> new BlockCarpentersTorch(MapColor.NONE), "blockCarpentersTorch");
         com.astryxion.carpentersblocks.block.BlockCoverable.applyVanillaFireInfo(blockCarpentersTorch, 5, 20);
      }

      CarpentersBlocks.logger.info("[Carpenter's block (Port)] Зарегистрировано блоков: " + BLOCKS.size());
   }
}
