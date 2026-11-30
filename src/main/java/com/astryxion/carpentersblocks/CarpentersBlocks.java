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
import net.minecraft.core.registries.Registries;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("carpentersblocks")
public class CarpentersBlocks {
   public static final String MOD_ID = "carpentersblocks";
   public static final String MODID = "carpentersblocks";
   public static final String MOD_NAME = "Carpenter's Blocks (Reforged)";
   public static final String VERSION = "0.3.4";
   public static CarpentersBlocks INSTANCE;
   public static Logger logger;
   public static CreativeModeTab tabCarpentersBlocks;
   public static EntityType<EntityCarpentersTile> ENTITY_TILE;
   public static CommonProxy proxy;

   public CarpentersBlocks(IEventBus modBus, ModContainer modContainer) {
      INSTANCE = this;
      logger = LogManager.getLogger();
      if (FMLEnvironment.getDist() == Dist.CLIENT) {
         proxy = new ClientProxy();
         modBus.addListener(ClientProxy::registerRenderers);
         modBus.addListener(ClientProxy::registerSpecialModels);
      } else {
         proxy = new CommonProxy();
      }
      ModConfigSpec.Builder config = new ModConfigSpec.Builder();
      FeatureRegistry.preInit(config);
      BlockRegistry.preInit(config);
      ItemRegistry.preInit(config);
      FeatureRegistry.SPEC = config.build();
      modContainer.registerConfig(ModConfig.Type.STARTUP, FeatureRegistry.SPEC);
      this.preInit();
      PacketHandler.init(modBus);
      modBus.addListener(this::onCommonSetup);
      modBus.addListener(this::onRegister);
      modBus.addListener(this::onConfigLoad);
      NeoForge.EVENT_BUS.register(new com.astryxion.carpentersblocks.util.handler.EventHandler());
   }

   private void onConfigLoad(ModConfigEvent event) {
      if (event.getConfig().getSpec() == FeatureRegistry.SPEC) {
         FeatureRegistry.apply();
         BlockRegistry.apply();
         ItemRegistry.apply();
      }
   }

   private void onRegister(RegisterEvent event) {
      event.register(Registries.ENTITY_TYPE, (helper) -> {
         this.registerEntities(helper);
      });
      event.register(Registries.CREATIVE_MODE_TAB, (helper) -> {
         tabCarpentersBlocks = CreativeModeTab.builder().title(Component.translatable("itemGroup.carpentersBlocks")).icon(() -> {
            return ItemRegistry.itemCarpentersHammer != null ? new ItemStack(ItemRegistry.itemCarpentersHammer) : new ItemStack(Blocks.CRAFTING_TABLE);
         }).displayItems((params, output) -> {
            NonNullList<ItemStack> list = NonNullList.create();
            this.fillItemList(list);

            for(ItemStack stack : list) {
               output.accept(stack);
            }

         }).build();
         helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_blocks"), tabCarpentersBlocks);
      });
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
            CustomData.update(DataComponents.CUSTOM_DATA, stack, (tag) -> tag.putInt("cbSlope", slopeMeta));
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
      logger.info("[Carpenter's block (Port)] Pre-инициализация...");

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
      this.registerTileEntities();
      proxy.preInit();
   }

   private void onCommonSetup(FMLCommonSetupEvent event) {
      logger.info("[Carpenter's block (Port)] Инициализация...");
      proxy.init();
      event.enqueueWork(() -> {
         logger.info("[Carpenter's block (Port)] Пост-инициализация...");
         proxy.postInit();
      });
   }

   private void registerEntities(RegisterEvent.RegisterHelper<EntityType<?>> helper) {
      ENTITY_TILE = EntityType.Builder.<EntityCarpentersTile>of(EntityCarpentersTile::new, MobCategory.MISC).sized(1.0F, 1.0F).clientTrackingRange(64).updateInterval(20).build(net.minecraft.resources.ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_tile")));
      helper.register(Identifier.fromNamespaceAndPath("carpentersblocks", "carpenters_tile"), ENTITY_TILE);
      logger.info("[Carpenter's block (Port)] Сущности успешно зарегистрированы.");
   }

   private void registerTileEntities() {
      logger.info("[Carpenter's block (Port)] BlockEntity успешно зарегистрированы.");
   }
}
