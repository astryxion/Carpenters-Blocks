package com.astryxion.carpentersblocks;

import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile;
import com.astryxion.carpentersblocks.network.PacketHandler;
import com.astryxion.carpentersblocks.proxy.ClientProxy;
import com.astryxion.carpentersblocks.proxy.CommonProxy;
import com.astryxion.carpentersblocks.util.handler.DesignHandler;
import com.astryxion.carpentersblocks.util.handler.OverlayHandler;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import com.astryxion.carpentersblocks.util.registry.ItemRegistry;
import java.io.InputStream;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CarpentersBlocks implements ModInitializer, ClientModInitializer {
   public static final String MOD_ID = "carpentersblocks";
   public static final String MODID = "carpentersblocks";
   public static final String MOD_NAME = "Carpenter's Blocks (Reforged)";
   public static final String VERSION = "0.3.4";
   public static CarpentersBlocks INSTANCE;
   public static Logger logger;
   public static CreativeModeTab tabCarpentersBlocks;
   public static EntityType<EntityCarpentersTile> ENTITY_TILE;
   public static CommonProxy proxy;

   public void onInitialize() {
      INSTANCE = this;
      logger = LogManager.getLogger();
      if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
         proxy = new ClientProxy();
      } else {
         proxy = new CommonProxy();
      }
      FeatureRegistry.Builder config = new FeatureRegistry.Builder();
      FeatureRegistry.preInit(config);
      BlockRegistry.preInit(config);
      ItemRegistry.preInit(config);
      FeatureRegistry.SPEC = config.build();
      FeatureRegistry.apply();
      BlockRegistry.apply();
      ItemRegistry.apply();
      BlockRegistry.register();
      ItemRegistry.register();
      this.registerEntities();
      tabCarpentersBlocks = net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup.builder().title(Component.translatable("itemGroup.carpentersBlocks")).icon(() -> {
         return ItemRegistry.itemCarpentersHammer != null ? new ItemStack(ItemRegistry.itemCarpentersHammer) : new ItemStack(Blocks.CRAFTING_TABLE);
      }).displayItems((params, output) -> {
         NonNullList<ItemStack> list = NonNullList.create();
         this.fillItemList(list);

         for(ItemStack stack : list) {
            output.accept(stack);
         }

      }).build();
      Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath("carpentersblocks", "carpenters_blocks"), tabCarpentersBlocks);
      this.preInit();
      com.astryxion.carpentersblocks.util.handler.EventHandler.register();
      com.astryxion.carpentersblocks.util.registry.RecipeRegistry.register();
      logger.info("[Carpenter's block (Port)] Ð˜Ð½Ð¸Ñ†Ð¸Ð°Ð»Ð¸Ð·Ð°Ñ†Ð¸Ñ...");
      if (FabricLoader.getInstance().getEnvironmentType() != EnvType.CLIENT) {
         proxy.init();
         logger.info("[Carpenter's block (Port)] ÐŸÐ¾ÑÑ‚-Ð¸Ð½Ð¸Ñ†Ð¸Ð°Ð»Ð¸Ð·Ð°Ñ†Ð¸Ñ...");
         proxy.postInit();
      }
   }

   public void onInitializeClient() {
      if (proxy == null) {
         proxy = new ClientProxy();
      }
      com.astryxion.carpentersblocks.util.registry.IconRegistry.register();
      com.astryxion.carpentersblocks.util.registry.ModelRegistry.register();
      proxy.init();
      logger.info("[Carpenter's block (Port)] ÐŸÐ¾ÑÑ‚-Ð¸Ð½Ð¸Ñ†Ð¸Ð°Ð»Ð¸Ð·Ð°Ñ†Ð¸Ñ...");
      proxy.postInit();
   }

   public void fillItemList(NonNullList<ItemStack> list) {
      if (BlockRegistry.blockCarpentersBlock != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersBlock));
      }

      if (BlockRegistry.enableBarrier && BlockRegistry.blockCarpentersBarrier != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersBarrier));
      }

      if (BlockRegistry.enableButton && BlockRegistry.blockCarpentersButton != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersButton));
      }

      if (BlockRegistry.enableCollapsibleBlock && BlockRegistry.blockCarpentersCollapsibleBlock != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersCollapsibleBlock));
      }

      if (BlockRegistry.enableDaylightSensor && BlockRegistry.blockCarpentersDaylightSensor != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersDaylightSensor));
      }

      if (BlockRegistry.enableFlowerPot && BlockRegistry.blockCarpentersFlowerPot != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersFlowerPot));
      }

      if (BlockRegistry.enableGarageDoor && BlockRegistry.blockCarpentersGarageDoor != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersGarageDoor));
      }

      if (BlockRegistry.enableGate && BlockRegistry.blockCarpentersGate != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersGate));
      }

      if (BlockRegistry.enableHatch && BlockRegistry.blockCarpentersHatch != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersHatch));
      }

      if (BlockRegistry.enableLadder && BlockRegistry.blockCarpentersLadder != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersLadder));
      }

      if (BlockRegistry.enableLever && BlockRegistry.blockCarpentersLever != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersLever));
      }

      if (BlockRegistry.enablePressurePlate && BlockRegistry.blockCarpentersPressurePlate != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersPressurePlate));
      }

      if (BlockRegistry.enableSafe && BlockRegistry.blockCarpentersSafe != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersSafe));
      }

      if (BlockRegistry.enableSlope && BlockRegistry.blockCarpentersSlope != null) {
         for(int i = 0; i < BlockCarpentersSlope.slopeType.length; ++i) {
            ItemStack stack = new ItemStack(BlockRegistry.blockCarpentersSlope, 1);
            stack.setDamageValue(i);
            final int slopeMeta = i;
            net.minecraft.world.item.component.CustomData.update(net.minecraft.core.component.DataComponents.CUSTOM_DATA, stack, (tag) -> tag.putInt("cbSlope", slopeMeta));
            stack.set(net.minecraft.core.component.DataComponents.CUSTOM_MODEL_DATA, new net.minecraft.world.item.component.CustomModelData(slopeMeta));
            list.add(stack);
         }
      }

      if (BlockRegistry.enableStairs && BlockRegistry.blockCarpentersStairs != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersStairs));
      }

      if (BlockRegistry.enableTorch && BlockRegistry.blockCarpentersTorch != null) {
         list.add(new ItemStack(BlockRegistry.blockCarpentersTorch));
      }

      if (ItemRegistry.enableHammer && ItemRegistry.itemCarpentersHammer != null) {
         list.add(new ItemStack(ItemRegistry.itemCarpentersHammer));
      }

      if (ItemRegistry.enableChisel && ItemRegistry.itemCarpentersChisel != null) {
         list.add(new ItemStack(ItemRegistry.itemCarpentersChisel));
      }

      if (ItemRegistry.enableTile && ItemRegistry.itemCarpentersTile != null) {
         list.add(new ItemStack(ItemRegistry.itemCarpentersTile));
      }

      if (BlockRegistry.enableDoor && ItemRegistry.itemCarpentersDoor != null) {
         list.add(new ItemStack(ItemRegistry.itemCarpentersDoor));
      }

      if (BlockRegistry.enableBed && ItemRegistry.itemCarpentersBed != null) {
         list.add(new ItemStack(ItemRegistry.itemCarpentersBed));
      }

   }

   public void preInit() {
      logger.info("[Carpenter's block (Port)] Pre-Ð¸Ð½Ð¸Ñ†Ð¸Ð°Ð»Ð¸Ð·Ð°Ñ†Ð¸Ñ...");

      try {
         InputStream is = CarpentersBlocks.class.getResourceAsStream("/assets/carpentersblocks/lang/en_us.lang");
         if (is != null) {
            Language.getInstance();
            is.close();
         }
      } catch (Throwable t) {
         logger.warn("[Carpenter's block (Port)] Failed to inject fallback language entries: " + t.getMessage());
      }

      DesignHandler.preInit();
      OverlayHandler.init();
      PacketHandler.init();
      this.registerTileEntities();
      proxy.preInit();
   }

   private void registerEntities() {
      ENTITY_TILE = Registry.register(BuiltInRegistries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("carpentersblocks", "carpenters_tile"), EntityType.Builder.<EntityCarpentersTile>of(EntityCarpentersTile::new, MobCategory.MISC).sized(1.0F, 1.0F).clientTrackingRange(64).updateInterval(20).build());
      logger.info("[Carpenter's block (Port)] Ð¡ÑƒÑ‰Ð½Ð¾ÑÑ‚Ð¸ ÑƒÑÐ¿ÐµÑˆÐ½Ð¾ Ð·Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ñ‹.");
   }

   private void registerTileEntities() {
      logger.info("[Carpenter's block (Port)] BlockEntity ÑƒÑÐ¿ÐµÑˆÐ½Ð¾ Ð·Ð°Ñ€ÐµÐ³Ð¸ÑÑ‚Ñ€Ð¸Ñ€Ð¾Ð²Ð°Ð½Ñ‹.");
   }
}

