package com.astryxion.carpentersblocks.util.registry;

import com.astryxion.carpentersblocks.util.handler.DesignHandler;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;

@Environment(EnvType.CLIENT)
public class IconRegistry {
   public static TextureAtlasSprite icon_uncovered_quartered;
   public static TextureAtlasSprite icon_uncovered_full;
   public static TextureAtlasSprite icon_uncovered_oblique_pos;
   public static TextureAtlasSprite icon_uncovered_oblique_neg;
   public static TextureAtlasSprite icon_overlay_fast_grass_side;
   public static TextureAtlasSprite icon_overlay_hay_side;
   public static TextureAtlasSprite icon_overlay_snow_side;
   public static TextureAtlasSprite icon_overlay_mycelium_side;
   public static TextureAtlasSprite icon_overlay_podzol_side;
   public static TextureAtlasSprite icon_lever;
   public static TextureAtlasSprite icon_bed_pillow;
   public static TextureAtlasSprite icon_hatch_glass;
   public static TextureAtlasSprite icon_hatch_screen;
   public static TextureAtlasSprite icon_hatch_french_glass;
   public static TextureAtlasSprite icon_garage_glass;
   public static TextureAtlasSprite icon_garage_glass_top;
   public static TextureAtlasSprite icon_door_screen_tall;
   public static TextureAtlasSprite icon_door_glass_tall_top;
   public static TextureAtlasSprite icon_door_glass_tall_bottom;
   public static TextureAtlasSprite icon_door_glass_top;
   public static TextureAtlasSprite icon_door_french_glass_top;
   public static TextureAtlasSprite icon_door_french_glass_bottom;
   public static TextureAtlasSprite icon_daylight_sensor_glass_top;
   public static TextureAtlasSprite icon_safe_light;
   public static TextureAtlasSprite icon_tile_blank;
   public static TextureAtlasSprite icon_uncovered_solid;
   public static TextureAtlasSprite icon_flower_pot;
   public static TextureAtlasSprite icon_flower_pot_glass;
   public static TextureAtlasSprite icon_torch;
   public static TextureAtlasSprite icon_torch_head_lit;
   public static TextureAtlasSprite icon_torch_head_smoldering;
   public static TextureAtlasSprite icon_torch_head_unlit;
   public static TextureAtlasSprite icon_lantern_glass;
   public static final Map<String, TextureAtlasSprite> icon_chisel = new HashMap();
   public static final Map<String, TextureAtlasSprite[]> icon_design_bed = new HashMap();
   public static final Map<String, TextureAtlasSprite> icon_design_tile = new HashMap();
   public static final Map<String, TextureAtlasSprite> icon_design_flower_pot = new HashMap();

   public static void register() {
      net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register((client) -> {
         if (icon_uncovered_full == null) {
            try {
               onTextureStitchPost();
            } catch (IllegalArgumentException | IllegalStateException e) {
            }
         }
      });
      ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
         public Identifier getFabricId() {
            return Identifier.fromNamespaceAndPath("carpentersblocks", "icons");
         }

         public void onResourceManagerReload(ResourceManager resourceManager) {
            try {
               onTextureStitchPost();
            } catch (IllegalArgumentException | IllegalStateException e) {
            }
         }
      });
   }

   public static void onTextureStitchPost() {
      if (Minecraft.getInstance().getAtlasManager() == null) {
         return;
      }

      net.minecraft.client.renderer.texture.TextureAtlas map = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS);
      try {
         map.getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
      } catch (IllegalStateException e) {
         return;
      }
      icon_uncovered_quartered = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/general/quartered_frame"));
      icon_uncovered_full = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/general/full_frame"));
      icon_uncovered_oblique_pos = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/slope/oblique_pos"));
      icon_uncovered_oblique_neg = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/slope/oblique_neg"));
      icon_overlay_fast_grass_side = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/overlay/overlay_fast_grass_side"));
      icon_overlay_hay_side = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/overlay/overlay_hay_side"));
      icon_overlay_snow_side = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/overlay/overlay_snow_side"));
      icon_overlay_mycelium_side = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/overlay/overlay_mycelium_side"));
      icon_overlay_podzol_side = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/overlay/overlay_podzol_side"));
      icon_lever = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/lever/lever"));
      icon_bed_pillow = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/bed/bed_pillow"));
      icon_hatch_glass = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/hatch/hatch_glass"));
      icon_hatch_screen = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/hatch/hatch_screen"));
      icon_hatch_french_glass = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/hatch/hatch_french_glass"));
      icon_garage_glass = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/garagedoor/glass"));
      icon_garage_glass_top = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/garagedoor/glass_top"));
      icon_door_screen_tall = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/door/door_screen_tall"));
      icon_door_glass_tall_top = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/door/door_glass_tall_top"));
      icon_door_glass_tall_bottom = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/door/door_glass_tall_bottom"));
      icon_door_glass_top = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/door/door_glass_top"));
      icon_door_french_glass_top = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/door/door_french_glass_top"));
      icon_door_french_glass_bottom = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/door/door_french_glass_bottom"));
      icon_daylight_sensor_glass_top = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/daylightsensor/daylight_sensor_glass_top"));
      icon_safe_light = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/safe/safe_light"));
      icon_tile_blank = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/tile/blank"));
      icon_uncovered_solid = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/general/solid"));
      icon_flower_pot = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/flowerpot/flower_pot"));
      icon_flower_pot_glass = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/flowerpot/flower_pot_glass"));
      icon_torch = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/torch/torch"));
      icon_torch_head_lit = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/torch/torch_head_lit"));
      icon_torch_head_smoldering = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/torch/torch_head_smoldering"));
      icon_torch_head_unlit = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/torch/torch_head_unlit"));
      icon_lantern_glass = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/torch/lantern_glass"));
      icon_chisel.clear();

      for(String design : DesignHandler.listChisel) {
         TextureAtlasSprite sprite = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/chisel/" + design));
         icon_chisel.put(design, sprite);
      }

      icon_design_tile.clear();

      for(String tileDesign : DesignHandler.listTile) {
         TextureAtlasSprite sprite = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/tile/" + tileDesign));
         icon_design_tile.put(tileDesign, sprite);
      }

      icon_design_flower_pot.clear();

      for(String potDesign : DesignHandler.listFlowerPot) {
         TextureAtlasSprite sprite = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/flowerpot/" + potDesign));
         icon_design_flower_pot.put(potDesign, sprite);
      }

      icon_design_bed.clear();

      for(String bedDesign : DesignHandler.listBed) {
         TextureAtlasSprite[] sprites = new TextureAtlasSprite[8];

         for(int i = 0; i < 8; ++i) {
            sprites[i] = map.getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/bed/cache/" + bedDesign + "_" + i));
         }

         icon_design_bed.put(bedDesign, sprites);
      }

   }

   public static TextureAtlasSprite getFlowerPotSprite(String design) {
      if (design != null && !design.isEmpty()) {
         TextureAtlasSprite sprite = (TextureAtlasSprite)icon_design_flower_pot.get(design);
         if (sprite == null) {
            sprite = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/flowerpot/" + design));
            if (sprite != null) {
               icon_design_flower_pot.put(design, sprite);
            }
         }

         return sprite;
      } else {
         return null;
      }
   }

   public static TextureAtlasSprite getChiselSprite(String design) {
      if (design != null && !design.isEmpty()) {
         TextureAtlasSprite sprite = (TextureAtlasSprite)icon_chisel.get(design);
         if (sprite == null) {
            sprite = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/chisel/" + design));
            if (sprite != null) {
               icon_chisel.put(design, sprite);
            }
         }

         return sprite;
      } else {
         return null;
      }
   }

   public static TextureAtlasSprite getTileSprite(String design) {
      if (design != null && !design.isEmpty()) {
         TextureAtlasSprite sprite = (TextureAtlasSprite)icon_design_tile.get(design);
         if (sprite == null) {
            sprite = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/tile/" + design));
            if (sprite != null) {
               icon_design_tile.put(design, sprite);
            }
         }

         return sprite != null ? sprite : icon_tile_blank;
      } else {
         return icon_tile_blank;
      }
   }

   public static TextureAtlasSprite[] getBedSprites(String design) {
      if (design != null && !design.isEmpty()) {
         TextureAtlasSprite[] sprites = (TextureAtlasSprite[])icon_design_bed.get(design);
         if (sprites == null) {
            sprites = new TextureAtlasSprite[8];

            for(int i = 0; i < 8; ++i) {
               sprites[i] = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(Identifier.fromNamespaceAndPath("carpentersblocks", "blocks/designs/bed/cache/" + design + "_" + i));
            }

            icon_design_bed.put(design, sprites);
         }

         return sprites;
      } else {
         return null;
      }
   }
}

