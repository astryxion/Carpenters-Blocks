package com.astryxion.carpentersblocks.client.renderer.slope;

import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.OverlayHandler;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.GrassColor;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.BlockGetter;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SlopeRenderHelper {
   public static final int TOP_LEFT = 0;
   public static final int BOTTOM_LEFT = 1;
   public static final int BOTTOM_RIGHT = 2;
   public static final int TOP_RIGHT = 3;
   public static final int SOUTHEAST = 0;
   public static final int NORTHEAST = 1;
   public static final int NORTHWEST = 2;
   public static final int SOUTHWEST = 3;
   public static final int TOP_CENTER = 4;
   public static final int BOTTOM_CENTER = 5;
   public static final int LEFT_CENTER = 6;
   public static final int RIGHT_CENTER = 7;
   public static VertexConsumer buffer;
   public static PoseStack.Pose pose;
   public static boolean entityFormat;
   public static int overlay = OverlayTexture.NO_OVERLAY;
   public static int skyLight;
   public static int blockLight;
   public static float baseR = 1.0F;
   public static float baseG = 1.0F;
   public static float baseB = 1.0F;
   public static BlockGetter world;
   public static BlockPos pos;
   public static int minLight = 0;
   public static int packedLightFallback = 0;
   private static final double[] pendX = new double[4];
   private static final double[] pendY = new double[4];
   private static final double[] pendZ = new double[4];
   private static final double[] pendU = new double[4];
   private static final double[] pendV = new double[4];
   private static int pendCount;
   public static int[] cornerBrightness = new int[4];
   public static float[] cornerAO = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   public static double renderMinX = (double)0.0F;
   public static double renderMaxX = (double)1.0F;
   public static double renderMinY = (double)0.0F;
   public static double renderMaxY = (double)1.0F;
   public static double renderMinZ = (double)0.0F;
   public static double renderMaxZ = (double)1.0F;
   public static double offsetX = (double)0.0F;
   public static double offsetY = (double)0.0F;
   public static double offsetZ = (double)0.0F;
   public static double xMin;
   public static double xMax;
   public static double yMin;
   public static double yMax;
   public static double zMin;
   public static double zMax;
   public static double uTL;
   public static double vTL;
   public static double uBL;
   public static double vBL;
   public static double uBR;
   public static double vBR;
   public static double uTR;
   public static double vTR;
   public static int drawMode = 7;
   private static int triVertexCount = 0;
   public static float currentLightness = 1.0F;
   public static Direction currentSide = null;
   public static TextureAtlasSprite[] faceSprites = null;
   public static int uvRotateTop = 0;
   public static int uvRotateBottom = 0;
   public static boolean floatingIcon = false;
   public static boolean maxLuminosity = false;
   public static final int TURF_NONE = 0;
   public static final int TURF_GRASS = 1;
   public static final int TURF_MYCELIUM = 2;
   public static final int TURF_PODZOL = 3;
   public static int turfType = 0;
   public static boolean isGrass = false;
   public static TextureAtlasSprite activeCoverSprite = null;
   public static TextureAtlasSprite turfTop = null;
   public static TextureAtlasSprite turfSide = null;
   public static TextureAtlasSprite turfOverlay = null;
   public static TextureAtlasSprite turfDirt = null;
   public static float turfTintR = 1.0F;
   public static float turfTintG = 1.0F;
   public static float turfTintB = 1.0F;
   public static TextureAtlasSprite grassTop = null;
   public static TextureAtlasSprite grassSide = null;
   public static TextureAtlasSprite grassOverlay = null;
   public static TextureAtlasSprite grassDirt = null;
   public static float grassTintR = 1.0F;
   public static float grassTintG = 1.0F;
   public static float grassTintB = 1.0F;
   private static boolean smoothFace = false;
   private static int smoothAxisU;
   private static int smoothAxisV;
   private static int smoothCellU;
   private static int smoothCellV;
   private static final BlockPos.MutableBlockPos aoSamplePos = new BlockPos.MutableBlockPos();
   private static int sampledLight;
   private static float sampledAO;
   private static boolean sampledOccluder;

   public static int getTurfType(TEBase te) {
      if (te == null) {
         return 0;
      } else {
         ItemStack cover = BlockProperties.getCover(te, 6);
         if (cover.isEmpty()) {
            cover = BlockProperties.getCover(te, 1);
         }

         int type = getTurfTypeFromStack(cover);
         if (type != 0) {
            return type;
         } else {
            for(int s : new int[]{6, 1}) {
               if (te.hasAttribute(TEBase.ATTR_OVERLAY[s])) {
                  ItemStack overlayStack = te.getAttribute(TEBase.ATTR_OVERLAY[s]);
                  OverlayHandler.Overlay overlay = OverlayHandler.getOverlayType(overlayStack);
                  if (overlay == OverlayHandler.Overlay.GRASS) {
                     return 1;
                  }

                  if (overlay == OverlayHandler.Overlay.MYCELIUM) {
                     return 2;
                  }
               }
            }

            return 0;
         }
      }
   }

   public static int getTurfTypeFromStack(ItemStack stack) {
      if (stack != null && !stack.isEmpty()) {
         Block b = BlockProperties.toBlock(stack);
         if (b == Blocks.GRASS_BLOCK) {
            return 1;
         } else if (b == Blocks.MYCELIUM) {
            return 2;
         } else {
            return b != Blocks.DIRT || stack.getDamageValue() != 2 && stack.getDamageValue() != 2 ? 0 : 3;
         }
      } else {
         return 0;
      }
   }

   private static List<BakedQuad> quadsFor(BlockState state, Direction face) {
      BlockStateModel model = Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(state);
      List<BlockStateModelPart> parts = new java.util.ArrayList();
      model.collectParts(RandomSource.create(0L), parts);
      List<BakedQuad> quads = new java.util.ArrayList();

      for(BlockStateModelPart part : parts) {
         quads.addAll(part.getQuads(face));
      }

      return quads;
   }

   public static int tintColor(BlockState state, BlockGetter world, BlockPos pos) {
      net.minecraft.client.color.block.BlockTintSource src = Minecraft.getInstance().getBlockColors().getTintSource(state, 0);
      return src == null ? -1 : src.colorInWorld(state, (net.minecraft.client.renderer.block.BlockAndTintGetter)world, pos);
   }

   public static TextureAtlasSprite spriteForState(BlockState state, Direction face) {
      Minecraft mc = Minecraft.getInstance();
      List<BakedQuad> quads = quadsFor(state, face);
      if (quads != null && !quads.isEmpty()) {
         return quads.get(0).materialInfo().sprite();
      } else {
         quads = quadsFor(state, (Direction)null);
         if (quads != null && !quads.isEmpty()) {
            return quads.get(0).materialInfo().sprite();
         } else {
            TextureAtlasSprite particle = mc.getModelManager().getBlockStateModelSet().getParticleMaterial(state).sprite();
            return particle != null ? particle : mc.getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(MissingTextureAtlasSprite.getLocation());
         }
      }
   }

   public static TextureAtlasSprite spriteForCover(ItemStack cover, Direction face) {
      if (cover != null && !cover.isEmpty()) {
         Block b = BlockProperties.toBlock(cover);
         if (b != Blocks.AIR && !(b instanceof BlockCoverable)) {
            return spriteForState(b.defaultBlockState(), face);
         }
      }

      return null;
   }

   public static TextureAtlasSprite dirtSprite() {
      return spriteForState(Blocks.DIRT.defaultBlockState(), Direction.UP);
   }

   public static TextureAtlasSprite getTurfTopSprite(int turf) {
      if (turf == 1) {
         return spriteForState(Blocks.GRASS_BLOCK.defaultBlockState(), Direction.UP);
      } else if (turf == 2) {
         return spriteForState(Blocks.MYCELIUM.defaultBlockState(), Direction.UP);
      } else {
         return turf == 3 ? spriteForState(Blocks.PODZOL.defaultBlockState(), Direction.UP) : null;
      }
   }

   public static TextureAtlasSprite getTurfSideSprite(int turf) {
      if (turf == 1) {
         return spriteForState(Blocks.GRASS_BLOCK.defaultBlockState(), Direction.NORTH);
      } else if (turf == 2) {
         return spriteForState(Blocks.MYCELIUM.defaultBlockState(), Direction.NORTH);
      } else {
         return turf == 3 ? spriteForState(Blocks.PODZOL.defaultBlockState(), Direction.NORTH) : null;
      }
   }

   public static TextureAtlasSprite getTurfOverlaySprite(int turf) {
      Minecraft mc = Minecraft.getInstance();
      if (turf == 1) {
         if (Minecraft.getInstance().options.graphicsPreset().get() == net.minecraft.client.GraphicsPreset.FAST && IconRegistry.icon_overlay_fast_grass_side != null) {
            return IconRegistry.icon_overlay_fast_grass_side;
         } else {
            List<BakedQuad> quads = quadsFor(Blocks.GRASS_BLOCK.defaultBlockState(), Direction.NORTH);
            if (quads != null && quads.size() > 1) {
               return quads.get(1).materialInfo().sprite();
            } else {
               return mc.getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.Identifier.parse("minecraft:block/grass_block_side_overlay"));
            }
         }
      } else if (turf == 2) {
         return IconRegistry.icon_overlay_mycelium_side != null ? IconRegistry.icon_overlay_mycelium_side : mc.getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.Identifier.parse("carpentersblocks:blocks/overlay/overlay_mycelium_side"));
      } else if (turf == 3) {
         return IconRegistry.icon_overlay_podzol_side != null ? IconRegistry.icon_overlay_podzol_side : mc.getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.Identifier.parse("carpentersblocks:blocks/overlay/overlay_podzol_side"));
      } else {
         return null;
      }
   }

   public static float[] getTurfTint(int turf, BlockGetter world, BlockPos pos, boolean isDyed) {
      if (isDyed) {
         return new float[]{1.0F, 1.0F, 1.0F};
      } else if (turf == 1) {
         Minecraft mc = Minecraft.getInstance();
         int grassColor = -1;
         if (world != null && pos != null) {
            grassColor = tintColor(Blocks.GRASS_BLOCK.defaultBlockState(), world, pos);
         }

         if (grassColor == -1) {
            grassColor = GrassColor.get((double)0.5F, (double)1.0F);
         }

         return new float[]{(float)(grassColor >> 16 & 255) / 255.0F, (float)(grassColor >> 8 & 255) / 255.0F, (float)(grassColor & 255) / 255.0F};
      } else {
         return new float[]{1.0F, 1.0F, 1.0F};
      }
   }

   public static void setRenderBounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      renderMinX = minX;
      renderMinY = minY;
      renderMinZ = minZ;
      renderMaxX = maxX;
      renderMaxY = maxY;
      renderMaxZ = maxZ;
   }

   public static void startDrawing(int inDrawMode) {
      drawMode = inDrawMode;
      triVertexCount = 0;
      pendCount = 0;
   }

   private static void setCornerUV(double t_uTL, double t_vTL, double t_uBL, double t_vBL, double t_uBR, double t_vBR, double t_uTR, double t_vTR) {
      uTL = t_uTL;
      vTL = t_vTL;
      uBL = t_uBL;
      vBL = t_vBL;
      uBR = t_uBR;
      vBR = t_vBR;
      uTR = t_uTR;
      vTR = t_vTR;
   }

   public static void prepareRender(Direction side, TextureAtlasSprite icon) {
      if (faceSprites != null) {
         if (side != null) {
            icon = faceSprites[side.get3DDataValue()];
         }

         if (icon == null) {
            currentSide = null;
            return;
         }
      }

      currentSide = side;
      double uMin = (double)0.0F;
      double uMax = (double)0.0F;
      double vMin = (double)0.0F;
      double vMax = (double)0.0F;
      xMin = renderMinX;
      xMax = renderMaxX;
      yMin = renderMinY;
      yMax = renderMaxY;
      zMin = renderMinZ;
      zMax = renderMaxZ;
      switch (side) {
         case DOWN:
            currentLightness = 0.5F;
            break;
         case UP:
            currentLightness = 1.0F;
            break;
         case NORTH:
         case SOUTH:
            currentLightness = 0.8F;
            break;
         case WEST:
         case EAST:
            currentLightness = 0.6F;
      }

      smoothFace = false;
      if (world != null && pos != null) {
         computeFaceLighting(side);
      }

      if (icon == null) {
         icon = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
      }

      double bMinX = renderMinX - Math.floor(renderMinX);
      double bMaxX = renderMaxX - Math.floor(renderMinX);
      double bMinY = renderMinY - Math.floor(renderMinY);
      double bMaxY = renderMaxY - Math.floor(renderMinY);
      double bMinZ = renderMinZ - Math.floor(renderMinZ);
      double bMaxZ = renderMaxZ - Math.floor(renderMinZ);
      int rot;
      switch (side) {
         case DOWN:
            rot = uvRotateBottom;
            switch (rot) {
               case 1:
                  uMin = (double)icon.getU((float)((((float)16.0F - bMaxZ * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)((((float)16.0F - bMinZ * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)(((bMinX * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)(((bMaxX * (double)16.0F))/16.0F));
                  setCornerUV(uMin, vMax, uMax, vMax, uMax, vMin, uMin, vMin);
                  return;
               case 2:
                  uMin = (double)icon.getU((float)((((float)16.0F - bMinX * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)((((float)16.0F - bMaxX * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)((((float)16.0F - bMinZ * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)((((float)16.0F - bMaxZ * (double)16.0F))/16.0F));
                  setCornerUV(uMax, vMax, uMax, vMin, uMin, vMin, uMin, vMax);
                  return;
               case 3:
                  uMin = (double)icon.getU((float)(((bMaxZ * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)(((bMinZ * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)((((float)16.0F - bMinX * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)((((float)16.0F - bMaxX * (double)16.0F))/16.0F));
                  setCornerUV(uMin, vMax, uMax, vMax, uMax, vMin, uMin, vMin);
                  return;
               default:
                  uMin = (double)icon.getU((float)(((bMinX * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)(((bMaxX * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)(((bMinZ * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)(((bMaxZ * (double)16.0F))/16.0F));
                  setCornerUV(uMax, vMax, uMax, vMin, uMin, vMin, uMin, vMax);
                  return;
            }
         case UP:
            rot = uvRotateTop;
            switch (rot) {
               case 1:
                  uMin = (double)icon.getU((float)(((bMaxZ * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)(((bMinZ * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)((((float)16.0F - bMinX * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)((((float)16.0F - bMaxX * (double)16.0F))/16.0F));
                  setCornerUV(uMin, vMax, uMax, vMax, uMax, vMin, uMin, vMin);
                  return;
               case 2:
                  uMin = (double)icon.getU((float)((((float)16.0F - bMinX * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)((((float)16.0F - bMaxX * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)((((float)16.0F - bMinZ * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)((((float)16.0F - bMaxZ * (double)16.0F))/16.0F));
                  setCornerUV(uMax, vMax, uMax, vMin, uMin, vMin, uMin, vMax);
                  return;
               case 3:
                  uMin = (double)icon.getU((float)((((float)16.0F - bMaxZ * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)((((float)16.0F - bMinZ * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)(((bMinX * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)(((bMaxX * (double)16.0F))/16.0F));
                  setCornerUV(uMin, vMax, uMax, vMax, uMax, vMin, uMin, vMin);
                  return;
               default:
                  uMin = (double)icon.getU((float)(((bMinX * (double)16.0F))/16.0F));
                  uMax = (double)icon.getU((float)(((bMaxX * (double)16.0F))/16.0F));
                  vMin = (double)icon.getV((float)(((bMinZ * (double)16.0F))/16.0F));
                  vMax = (double)icon.getV((float)(((bMaxZ * (double)16.0F))/16.0F));
                  setCornerUV(uMax, vMax, uMax, vMin, uMin, vMin, uMin, vMax);
                  return;
            }
         case NORTH:
            uMin = (double)icon.getU((float)((((float)16.0F - bMaxX * (double)16.0F))/16.0F));
            uMax = (double)icon.getU((float)((((float)16.0F - bMinX * (double)16.0F))/16.0F));
            vMin = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F - (bMaxY - bMinY) : bMinY) * (double)16.0F))/16.0F));
            vMax = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F : bMaxY) * (double)16.0F))/16.0F));
            setCornerUV(uMin, vMax, uMin, vMin, uMax, vMin, uMax, vMax);
            break;
         case SOUTH:
            uMin = (double)icon.getU((float)(((bMinX * (double)16.0F))/16.0F));
            uMax = (double)icon.getU((float)(((bMaxX * (double)16.0F))/16.0F));
            vMin = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F - (bMaxY - bMinY) : bMinY) * (double)16.0F))/16.0F));
            vMax = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F : bMaxY) * (double)16.0F))/16.0F));
            setCornerUV(uMin, vMax, uMin, vMin, uMax, vMin, uMax, vMax);
            break;
         case WEST:
            uMin = (double)icon.getU((float)(((bMinZ * (double)16.0F))/16.0F));
            uMax = (double)icon.getU((float)(((bMaxZ * (double)16.0F))/16.0F));
            vMax = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F : bMaxY) * (double)16.0F))/16.0F));
            vMin = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F - (bMaxY - bMinY) : bMinY) * (double)16.0F))/16.0F));
            setCornerUV(uMin, vMax, uMin, vMin, uMax, vMin, uMax, vMax);
            break;
         case EAST:
            uMin = (double)icon.getU((float)((((float)16.0F - bMaxZ * (double)16.0F))/16.0F));
            uMax = (double)icon.getU((float)((((float)16.0F - bMinZ * (double)16.0F))/16.0F));
            vMax = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F : bMaxY) * (double)16.0F))/16.0F));
            vMin = (double)icon.getV((float)((((float)16.0F - (floatingIcon ? (double)1.0F - (bMaxY - bMinY) : bMinY) * (double)16.0F))/16.0F));
            setCornerUV(uMin, vMax, uMin, vMin, uMax, vMin, uMax, vMax);
      }

   }

   public static TextureAtlasSprite beginCustomFace(Direction side, TextureAtlasSprite icon) {
      if (faceSprites != null) {
         icon = faceSprites[side.get3DDataValue()];
         if (icon == null) {
            currentSide = null;
            return null;
         }
      }

      currentSide = side;
      xMin = renderMinX;
      xMax = renderMaxX;
      yMin = (double)1.0F;
      yMax = renderMaxY;
      zMin = renderMinZ;
      zMax = renderMaxZ;
      switch (side) {
         case DOWN:
            currentLightness = 0.5F;
            break;
         case UP:
            currentLightness = 1.0F;
            break;
         case NORTH:
         case SOUTH:
            currentLightness = 0.8F;
            break;
         default:
            currentLightness = 0.6F;
      }

      smoothFace = false;
      if (world != null && pos != null) {
         computeFaceLighting(side);
      }

      if (icon == null) {
         icon = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
      }

      return icon;
   }

   private static void computeFaceLighting(Direction side) {
      BlockPos samplePos = pos;
      switch (side) {
         case DOWN:
            if (renderMinY + offsetY <= 0.001) {
               samplePos = pos.below();
            }
            break;
         case UP:
            if (renderMaxY + offsetY >= 0.999) {
               samplePos = pos.above();
            }
            break;
         case NORTH:
            if (renderMinZ + offsetZ <= 0.001) {
               samplePos = pos.north();
            }
            break;
         case SOUTH:
            if (renderMaxZ + offsetZ >= 0.999) {
               samplePos = pos.south();
            }
            break;
         case WEST:
            if (renderMinX + offsetX <= 0.001) {
               samplePos = pos.west();
            }
            break;
         case EAST:
            if (renderMaxX + offsetX >= 0.999) {
               samplePos = pos.east();
            }
      }

      if (samplePos != pos && world.getBlockState(samplePos).useShapeForLightOcclusion()) {
         samplePos = pos;
      }

      int combined = net.minecraft.client.renderer.LevelRenderer.getLightCoords((net.minecraft.world.level.BlockAndLightGetter)world, samplePos);
      if (combined == 0) {
         combined = net.minecraft.client.renderer.LevelRenderer.getLightCoords((net.minecraft.world.level.BlockAndLightGetter)world, pos);
      }
      if (combined == 0 && packedLightFallback != 0) {
         combined = packedLightFallback;
      }

      skyLight = combined >> 16 & '\uffff';
      blockLight = combined & '\uffff';
      smoothFace = Minecraft.getInstance().options.ambientOcclusion().get() && drawMode != 4;
      if (smoothFace) {
         computeSmoothLighting(side);
      }

   }

   private static void computeSmoothLighting(Direction side) {
      double[] min = new double[]{renderMinX + offsetX, renderMinY + offsetY, renderMinZ + offsetZ};
      double[] max = new double[]{renderMaxX + offsetX, renderMaxY + offsetY, renderMaxZ + offsetZ};
      int n = side.getAxis().ordinal();
      boolean positive = side.getAxisDirection() == AxisDirection.POSITIVE;
      int u = (n + 1) % 3;
      int v = (n + 2) % 3;
      double plane = positive ? max[n] : min[n];
      int cellN = (int)Math.floor(positive ? plane - 1.0E-4 : plane + 1.0E-4);
      double frac = plane - (double)cellN;
      boolean onBoundary = positive ? frac >= 0.999 : frac <= 0.001;
      smoothAxisU = u;
      smoothAxisV = v;
      smoothCellU = (int)Math.floor((min[u] + max[u]) * (double)0.5F);
      smoothCellV = (int)Math.floor((min[v] + max[v]) * (double)0.5F);
      int[] cell = new int[3];
      cell[n] = cellN;
      cell[u] = smoothCellU;
      cell[v] = smoothCellV;
      int[] dirN = new int[3];
      dirN[n] = positive ? 1 : -1;
      int[] center = cell.clone();
      if (onBoundary) {
         center[n] += dirN[n];
      }

      sample(center[0], center[1], center[2]);
      int lightC = sampledLight;
      if (sampledOccluder || lightC == 0) {
         lightC = net.minecraft.client.renderer.LevelRenderer.getLightCoords((net.minecraft.world.level.BlockAndLightGetter)world, pos.offset(cell[0], cell[1], cell[2]));
      }

      sample(cell[0] + dirN[0], cell[1] + dirN[1], cell[2] + dirN[2]);
      float aoC = sampledAO;

      for(int corner = 0; corner < 4; ++corner) {
         int[] du = new int[3];
         int[] dv = new int[3];
         du[u] = (corner & 1) != 0 ? 1 : -1;
         dv[v] = (corner & 2) != 0 ? 1 : -1;
         sample(center[0] + du[0], center[1] + du[1], center[2] + du[2]);
         int lightA = sampledLight;
         float aoA = sampledAO;
         boolean occA = sampledOccluder;
         sample(center[0] + dv[0], center[1] + dv[1], center[2] + dv[2]);
         int lightB = sampledLight;
         float aoB = sampledAO;
         boolean occB = sampledOccluder;
         int lightD;
         float aoD;
         if (occA && occB) {
            lightD = lightA;
            aoD = aoA;
         } else {
            sample(center[0] + du[0] + dv[0], center[1] + du[1] + dv[1], center[2] + du[2] + dv[2]);
            lightD = sampledLight;
            aoD = sampledAO;
         }

         cornerBrightness[corner] = averageBrightness(lightA, lightB, lightD, lightC);
         cornerAO[corner] = (aoA + aoB + aoD + aoC) * 0.25F;
      }

   }

   private static void sample(int dx, int dy, int dz) {
      aoSamplePos.set(pos.getX() + dx, pos.getY() + dy, pos.getZ() + dz);
      BlockState state = world.getBlockState(aoSamplePos);
      float ao;
      if (state.getBlock() instanceof BlockCoverable || !state.isSolidRender()) {
         ao = 1.0F;
      } else {
         ao = state.getShadeBrightness(world, aoSamplePos);
      }

      sampledAO = ao;
      sampledOccluder = ao < 1.0F;
      sampledLight = LevelRenderer.getLightCoords((BlockAndLightGetter)world, aoSamplePos);
      if (sampledLight == 0) {
         sampledLight = LevelRenderer.getLightCoords((BlockAndLightGetter)world, pos);
      }
      if (sampledLight == 0 && packedLightFallback != 0) {
         sampledLight = packedLightFallback;
      }
   }

   private static int averageBrightness(int a, int b, int c, int center) {
      if (a == 0) {
         a = center;
      }

      if (b == 0) {
         b = center;
      }

      if (c == 0) {
         c = center;
      }

      return a + b + c + center >> 2 & 16711935;
   }

   private static void emitVertex(double x, double y, double z, float r, float g, float b, double u, double v, int bl, int s, float nx, float ny, float nz) {
      if (pose != null) {
         if (entityFormat) {
            buffer.addVertex(pose.pose(), (float)x, (float)y, (float)z).setColor(r, g, b, 1.0F).setUv((float)u, (float)v).setOverlay(overlay).setUv2(bl, s).setNormal(pose, nx, ny, nz);
         } else {
            buffer.addVertex(pose.pose(), (float)x, (float)y, (float)z).setColor(r, g, b, 1.0F).setUv((float)u, (float)v).setUv2(bl, s).setNormal(pose, nx, ny, nz);
         }
      } else {
         buffer.addVertex((float)x, (float)y, (float)z).setColor(r, g, b, 1.0F).setUv((float)u, (float)v).setUv2(bl, s).setNormal(nx, ny, nz);
      }
   }

   public static void setupVertex(double x, double y, double z, double u, double v, int corner) {
      if (currentSide != null) {
         pendX[pendCount] = x + offsetX;
         pendY[pendCount] = y + offsetY;
         pendZ[pendCount] = z + offsetZ;
         pendU[pendCount] = u;
         pendV[pendCount] = v;
         ++pendCount;
         int needed = drawMode == 4 ? 3 : 4;
         if (pendCount >= needed) {
            flushPendingFace();
         }
      }
   }

   private static float shadeFromNormal(float nx, float ny, float nz) {
      float yFactor = (3.0F + ny) / 4.0F;
      return Math.min(nx * nx * 0.6F + ny * ny * yFactor + nz * nz * 0.8F, 1.0F);
   }

   private static void flushPendingFace() {
      float nx = currentSide.getStepX();
      float ny = currentSide.getStepY();
      float nz = currentSide.getStepZ();
      if (pendCount >= 3) {
         double ax = pendX[1] - pendX[0];
         double ay = pendY[1] - pendY[0];
         double az = pendZ[1] - pendZ[0];
         double bx = pendX[2] - pendX[0];
         double by = pendY[2] - pendY[0];
         double bz = pendZ[2] - pendZ[0];
         double cx = ay * bz - az * by;
         double cy = az * bx - ax * bz;
         double cz = ax * by - ay * bx;
         double len = Math.sqrt(cx * cx + cy * cy + cz * cz);
         if (len > 1.0E-6) {
            nx = (float)(cx / len);
            ny = (float)(cy / len);
            nz = (float)(cz / len);
            if (nx * (float)currentSide.getStepX() + ny * (float)currentSide.getStepY() + nz * (float)currentSide.getStepZ() < 0.0F) {
               nx = -nx;
               ny = -ny;
               nz = -nz;
            }
         }
      }

      boolean axisAligned = Math.abs(nx) > 0.99F || Math.abs(ny) > 0.99F || Math.abs(nz) > 0.99F;
      boolean flatHorizontal = axisAligned && Math.abs(ny) > 0.99F;
      float faceShade;
      if (maxLuminosity) {
         faceShade = 1.0F;
      } else if (flatHorizontal) {
         faceShade = shadeFromNormal(nx, ny, nz);
      } else {
         faceShade = 0.85F;
      }

      for(int i = 0; i < pendCount; ++i) {
         emitLitVertex(pendX[i], pendY[i], pendZ[i], pendU[i], pendV[i], faceShade, nx, ny, nz, flatHorizontal);
      }

      if (drawMode == 4) {
         int last = pendCount - 1;
         emitLitVertex(pendX[last], pendY[last], pendZ[last], pendU[last], pendV[last], faceShade, nx, ny, nz, flatHorizontal);
      }

      pendCount = 0;
      triVertexCount = 0;
   }

   private static void emitLitVertex(double x, double y, double z, double u, double v, float faceShade, float nx, float ny, float nz, boolean flatHorizontal) {
      float lightness = faceShade;
      int s = skyLight;
      int bl = blockLight;
      if (!flatHorizontal && packedLightFallback != 0) {
         s = packedLightFallback >> 16 & '\uffff';
         bl = packedLightFallback & '\uffff';
      }
      if (smoothFace && !maxLuminosity && flatHorizontal) {
         double[] p = new double[]{x, y, z};
         double fu = Mth.clamp(p[smoothAxisU] - (double)smoothCellU, (double)0.0F, (double)1.0F);
         double fv = Mth.clamp(p[smoothAxisV] - (double)smoothCellV, (double)0.0F, (double)1.0F);
         double w0 = ((double)1.0F - fu) * ((double)1.0F - fv);
         double w1 = fu * ((double)1.0F - fv);
         double w2 = ((double)1.0F - fu) * fv;
         double w3 = fu * fv;
         double sky = (double)0.0F;
         double blk = (double)0.0F;
         double ao = (double)0.0F;
         double[] w = new double[]{w0, w1, w2, w3};

         for(int i = 0; i < 4; ++i) {
            sky += w[i] * (double)(cornerBrightness[i] >> 16 & '\uffff');
            blk += w[i] * (double)(cornerBrightness[i] & '\uffff');
            ao += w[i] * (double)cornerAO[i];
         }

         s = (int)sky;
         bl = Math.max((int)blk, minLight << 4);
         lightness *= (float)ao;
      }

      float r = baseR * lightness;
      float g = baseG * lightness;
      float b = baseB * lightness;
      if (maxLuminosity) {
         s = 240;
         bl = 240;
      }

      emitVertex(x, y, z, r, g, b, u, v, bl, s, nx, ny, nz);
   }

   public static void renderFaceYNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.DOWN, icon);
      setupVertex(xMin, yMin, zMax, uTR, vTR, 3);
      setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
      setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMax, yMin, zMax, uTL, vTL, 0);
   }

   public static void renderFaceYPos(TextureAtlasSprite icon) {
      prepareRender(Direction.UP, icon);
      setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMax, yMax, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMax, zMin, uBR, vBR, 2);
      setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderFaceZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      setupVertex(xMax, yMax, zMin, uTL, vTL, 0);
      setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
      setupVertex(xMin, yMax, zMin, uTR, vTR, 3);
   }

   public static void renderFaceZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      setupVertex(xMin, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMin, yMin, zMax, uBL, vBL, 1);
      setupVertex(xMax, yMin, zMax, uBR, vBR, 2);
      setupVertex(xMax, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderFaceXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      setupVertex(xMin, yMax, zMin, uTL, vTL, 0);
      setupVertex(xMin, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMin, zMax, uBR, vBR, 2);
      setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderFaceXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMax, yMin, zMax, uBL, vBL, 1);
      setupVertex(xMax, yMin, zMin, uBR, vBR, 2);
      setupVertex(xMax, yMax, zMin, uTR, vTR, 3);
   }

   public static void renderBox(TextureAtlasSprite icon) {
      if ((turfType != 0 || isGrass) && isTurfTarget(icon)) {
         renderBoxTurf();
      } else {
         renderFaceYNeg(icon);
         renderFaceYPos(icon);
         renderFaceZNeg(icon);
         renderFaceZPos(icon);
         renderFaceXNeg(icon);
         renderFaceXPos(icon);
      }
   }

   private static boolean isTurfTarget(TextureAtlasSprite icon) {
      if (icon == null) {
         return false;
      } else if (icon == activeCoverSprite) {
         return true;
      } else if (icon != turfDirt && icon != turfTop && icon != turfSide && icon != turfOverlay) {
         if (icon != grassDirt && icon != grassTop && icon != grassSide && icon != grassOverlay) {
            String name = icon.contents().name().toString();
            return name != null && (name.contains("dirt") || name.contains("grass") || name.contains("mycelium") || name.contains("podzol"));
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public static void renderBoxGrass() {
      renderBoxTurf();
   }

   public static void renderBoxTurf() {
      float origR = baseR;
      float origG = baseG;
      float origB = baseB;
      TextureAtlasSprite downSprite = turfDirt != null ? turfDirt : grassDirt;
      TextureAtlasSprite upSprite = turfTop != null ? turfTop : grassTop;
      TextureAtlasSprite sideSprite = turfSide != null ? turfSide : grassSide;
      TextureAtlasSprite overSprite = turfOverlay != null ? turfOverlay : grassOverlay;
      baseR = 1.0F;
      baseG = 1.0F;
      baseB = 1.0F;
      renderFaceYNeg(downSprite);
      baseR = origR * turfTintR;
      baseG = origG * turfTintG;
      baseB = origB * turfTintB;
      renderFaceYPos(upSprite);
      baseR = 1.0F;
      baseG = 1.0F;
      baseB = 1.0F;
      renderFaceZNeg(sideSprite);
      renderFaceZPos(sideSprite);
      renderFaceXNeg(sideSprite);
      renderFaceXPos(sideSprite);
      if (overSprite != null) {
         baseR = origR * turfTintR;
         baseG = origG * turfTintG;
         baseB = origB * turfTintB;
         floatingIcon = true;
         renderFaceZNeg(overSprite);
         renderFaceZPos(overSprite);
         renderFaceXNeg(overSprite);
         renderFaceXPos(overSprite);
         floatingIcon = false;
      }

      baseR = origR;
      baseG = origG;
      baseB = origB;
   }

   public static void renderBox(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, TextureAtlasSprite icon) {
      setRenderBounds(minX, minY, minZ, maxX, maxY, maxZ);
      renderBox(icon);
   }
}
