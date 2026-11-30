package com.astryxion.carpentersblocks.proxy;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.client.renderer.TESRBase;
import com.astryxion.carpentersblocks.client.renderer.entity.RenderCarpentersTile;
import com.astryxion.carpentersblocks.util.handler.FallbackTranslations;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.client.Minecraft;
import com.astryxion.carpentersblocks.client.renderer.slope.SlopeItemStackRenderer;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.locale.Language;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

public class ClientProxy extends CommonProxy {
   public void preInit() {
      super.preInit();
   }

   public void init() {
      super.init();
      this.injectClientLocale();
   }

   public static void registerSpecialModels(RegisterSpecialModelRendererEvent event) {
      event.register(Identifier.fromNamespaceAndPath("carpentersblocks", "slope"), SlopeItemStackRenderer.Unbaked.MAP_CODEC);
   }

   public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
      if (CarpentersBlocks.ENTITY_TILE != null) {
         event.registerEntityRenderer(CarpentersBlocks.ENTITY_TILE, RenderCarpentersTile::new);
      }

      if (BlockRegistry.TE_BASE != null) {
         event.registerBlockEntityRenderer(BlockRegistry.TE_BASE, TESRBase::new);
      }

      if (BlockRegistry.TE_DAYLIGHT != null) {
         event.registerBlockEntityRenderer(BlockRegistry.TE_DAYLIGHT, TESRBase::new);
      }

      if (BlockRegistry.TE_FLOWERPOT != null) {
         event.registerBlockEntityRenderer(BlockRegistry.TE_FLOWERPOT, TESRBase::new);
      }

      if (BlockRegistry.TE_GARAGE != null) {
         event.registerBlockEntityRenderer(BlockRegistry.TE_GARAGE, TESRBase::new);
      }

      if (BlockRegistry.TE_SAFE != null) {
         event.registerBlockEntityRenderer(BlockRegistry.TE_SAFE, TESRBase::new);
      }

      if (BlockRegistry.TE_TORCH != null) {
         event.registerBlockEntityRenderer(BlockRegistry.TE_TORCH, TESRBase::new);
      }
   }

   public void postInit() {
      super.postInit();
      this.injectClientLocale();
      if (Minecraft.getInstance().getResourceManager() instanceof ReloadableResourceManager) {
         ((ReloadableResourceManager)Minecraft.getInstance().getResourceManager()).registerReloadListener((ResourceManagerReloadListener)(resourceManager) -> this.injectClientLocale());
      }

   }

   private void injectClientLocale() {
      Map<String, String> allTranslations = FallbackTranslations.getAll();

      try {
         Field instField = null;

         try {
            instField = Language.class.getDeclaredField("instance");
         } catch (NoSuchFieldException var10) {
            instField = Language.class.getDeclaredField("instance");
         }

         instField.setAccessible(true);
         Language langMap = (Language)instField.get((Object)null);
         if (langMap != null) {
            Field mapField = null;

            try {
               mapField = Language.class.getDeclaredField("storage");
            } catch (NoSuchFieldException var9) {
               mapField = Language.class.getDeclaredField("storage");
            }

            if (mapField != null) {
               mapField.setAccessible(true);
               Map<String, String> langList = (Map)mapField.get(langMap);
               if (langList != null) {
                  langList.putAll(allTranslations);
               }
            }
         }
      } catch (Throwable var11) {
      }

      try {
         Field localeField = null;

         try {
            localeField = I18n.class.getDeclaredField("language");
         } catch (NoSuchFieldException var7) {
            localeField = I18n.class.getDeclaredField("language");
         }

         if (localeField != null) {
            localeField.setAccessible(true);
            Object locale = localeField.get((Object)null);
            if (locale instanceof ClientLanguage) {
               Field propField = null;

               try {
                  propField = ClientLanguage.class.getDeclaredField("storage");
               } catch (NoSuchFieldException var6) {
                  propField = ClientLanguage.class.getDeclaredField("storage");
               }

               if (propField != null) {
                  propField.setAccessible(true);
                  Map<String, String> properties = (Map)propField.get(locale);
                  if (properties != null) {
                     properties.putAll(allTranslations);
                  }
               }
            }
         }
      } catch (Throwable var8) {
      }

   }
}
