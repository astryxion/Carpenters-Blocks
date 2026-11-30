package com.astryxion.carpentersblocks.proxy;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.client.renderer.TESRBase;
import com.astryxion.carpentersblocks.client.renderer.entity.RenderCarpentersTile;
import com.astryxion.carpentersblocks.util.handler.FallbackTranslations;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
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
      if (CarpentersBlocks.ENTITY_TILE != null) {
         net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry.register(CarpentersBlocks.ENTITY_TILE, RenderCarpentersTile::new);
      }

      if (BlockRegistry.TE_BASE != null) {
         BlockEntityRenderers.register(BlockRegistry.TE_BASE, TESRBase::new);
      }

      if (BlockRegistry.TE_DAYLIGHT != null) {
         BlockEntityRenderers.register(BlockRegistry.TE_DAYLIGHT, TESRBase::new);
      }

      if (BlockRegistry.TE_FLOWERPOT != null) {
         BlockEntityRenderers.register(BlockRegistry.TE_FLOWERPOT, TESRBase::new);
      }

      if (BlockRegistry.TE_GARAGE != null) {
         BlockEntityRenderers.register(BlockRegistry.TE_GARAGE, TESRBase::new);
      }

      if (BlockRegistry.TE_SAFE != null) {
         BlockEntityRenderers.register(BlockRegistry.TE_SAFE, TESRBase::new);
      }

      if (BlockRegistry.TE_TORCH != null) {
         BlockEntityRenderers.register(BlockRegistry.TE_TORCH, TESRBase::new);
      }

      if (BlockRegistry.blockCarpentersSlope != null) {
         try {
            java.lang.reflect.Field mapperField = net.minecraft.client.renderer.special.SpecialModelRenderers.class.getDeclaredField("ID_MAPPER");
            mapperField.setAccessible(true);
            Object mapper = mapperField.get((Object)null);
            java.lang.reflect.Method put = null;
            for(java.lang.reflect.Method method : mapper.getClass().getMethods()) {
               if ("put".equals(method.getName()) && method.getParameterCount() == 2) {
                  put = method;
                  break;
               }
            }
            if (put != null) {
               put.invoke(mapper, net.minecraft.resources.Identifier.fromNamespaceAndPath("carpentersblocks", "slope"), com.astryxion.carpentersblocks.client.renderer.slope.SlopeItemStackRenderer.Unbaked.MAP_CODEC);
            }
         } catch (Exception e) {
            throw new RuntimeException(e);
         }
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

