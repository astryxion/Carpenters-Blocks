package com.astryxion.carpentersblocks.client.renderer.collapsible;

import com.astryxion.carpentersblocks.client.renderer.slope.SlopeRenderHelper;
import com.astryxion.carpentersblocks.data.Collapsible;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.collapsible.CollapsibleUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CollapsibleModelRenderer {
   public static void renderCollapsible(TEBase te, TextureAtlasSprite sprite) {
      if (te != null) {
         CollapsibleUtil.computeOffsets(te);
         SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
         boolean isPositive = Collapsible.INSTANCE.isPositive(te);
         double offNN = CollapsibleUtil.offset_XZNN;
         double offNP = CollapsibleUtil.offset_XZNP;
         double offPN = CollapsibleUtil.offset_XZPN;
         double offPP = CollapsibleUtil.offset_XZPP;
         double midY = CollapsibleUtil.CENTER_YMAX;
         int turf = SlopeRenderHelper.turfType != 0 ? SlopeRenderHelper.turfType : SlopeRenderHelper.getTurfType(te);
         Minecraft mc = Minecraft.getInstance();
         TextureAtlasSprite turfTop = turf != 0 ? (SlopeRenderHelper.turfTop != null ? SlopeRenderHelper.turfTop : SlopeRenderHelper.getTurfTopSprite(turf)) : null;
         TextureAtlasSprite turfSide = turf != 0 ? (SlopeRenderHelper.turfSide != null ? SlopeRenderHelper.turfSide : SlopeRenderHelper.getTurfSideSprite(turf)) : null;
         TextureAtlasSprite turfOverlay = turf != 0 ? (SlopeRenderHelper.turfOverlay != null ? SlopeRenderHelper.turfOverlay : SlopeRenderHelper.getTurfOverlaySprite(turf)) : null;
         TextureAtlasSprite turfDirt = turf != 0 ? (SlopeRenderHelper.turfDirt != null ? SlopeRenderHelper.turfDirt : SlopeRenderHelper.dirtSprite()) : null;
         float origR = SlopeRenderHelper.baseR;
         float origG = SlopeRenderHelper.baseG;
         float origB = SlopeRenderHelper.baseB;
         boolean isDyed = te.hasAttribute(TEBase.ATTR_DYE[6]);
         float tintR = 1.0F;
         float tintG = 1.0F;
         float tintB = 1.0F;
         if (turf != 0) {
            float[] tints = SlopeRenderHelper.getTurfTint(turf, SlopeRenderHelper.world, SlopeRenderHelper.pos, isDyed);
            tintR = tints[0];
            tintG = tints[1];
            tintB = tints[2];
         }

         TextureAtlasSprite slopedSprite = sprite;
         if (turf != 0) {
            if (isPositive) {
               slopedSprite = turfTop;
               SlopeRenderHelper.baseR = origR * tintR;
               SlopeRenderHelper.baseG = origG * tintG;
               SlopeRenderHelper.baseB = origB * tintB;
            } else {
               slopedSprite = turfDirt;
               SlopeRenderHelper.baseR = 1.0F;
               SlopeRenderHelper.baseG = 1.0F;
               SlopeRenderHelper.baseB = 1.0F;
            }
         }

         SlopeRenderHelper.startDrawing(4);
         if (isPositive) {
            SlopeRenderHelper.prepareRender(Direction.UP, slopedSprite);
            if (SlopeRenderHelper.currentSide != null) {
               TextureAtlasSprite icon = slopedSprite;
               if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.UP.get3DDataValue()] != null) {
                  icon = SlopeRenderHelper.faceSprites[Direction.UP.get3DDataValue()];
               }

               if (icon != null) {
                  double uMid = (double)icon.getU((float)((8.0F)/16.0F));
                  double vMid = (double)icon.getV((float)((8.0F)/16.0F));
                  double u0 = (double)icon.getU((float)((0.0F)/16.0F));
                  double u16 = (double)icon.getU((float)((16.0F)/16.0F));
                  double v0 = (double)icon.getV((float)((0.0F)/16.0F));
                  double v16 = (double)icon.getV((float)((16.0F)/16.0F));
                  shadeTriangle((double)0.5F, midY, (double)0.5F, (double)1.0F, offPN, (double)0.0F, (double)0.0F, offNN, (double)0.0F);
                  SlopeRenderHelper.setupVertex((double)0.5F, midY, (double)0.5F, uMid, vMid, 4);
                  SlopeRenderHelper.setupVertex((double)1.0F, offPN, (double)0.0F, u16, v0, 1);
                  SlopeRenderHelper.setupVertex((double)0.0F, offNN, (double)0.0F, u0, v0, 2);
                  shadeTriangle((double)1.0F, offPP, (double)1.0F, (double)0.5F, midY, (double)0.5F, (double)0.0F, offNP, (double)1.0F);
                  SlopeRenderHelper.setupVertex((double)1.0F, offPP, (double)1.0F, u16, v16, 0);
                  SlopeRenderHelper.setupVertex((double)0.5F, midY, (double)0.5F, uMid, vMid, 5);
                  SlopeRenderHelper.setupVertex((double)0.0F, offNP, (double)1.0F, u0, v16, 3);
                  shadeTriangle((double)0.5F, midY, (double)0.5F, (double)0.0F, offNN, (double)0.0F, (double)0.0F, offNP, (double)1.0F);
                  SlopeRenderHelper.setupVertex((double)0.5F, midY, (double)0.5F, uMid, vMid, 6);
                  SlopeRenderHelper.setupVertex((double)0.0F, offNN, (double)0.0F, u0, v0, 2);
                  SlopeRenderHelper.setupVertex((double)0.0F, offNP, (double)1.0F, u0, v16, 3);
                  shadeTriangle((double)1.0F, offPP, (double)1.0F, (double)1.0F, offPN, (double)0.0F, (double)0.5F, midY, (double)0.5F);
                  SlopeRenderHelper.setupVertex((double)1.0F, offPP, (double)1.0F, u16, v16, 0);
                  SlopeRenderHelper.setupVertex((double)1.0F, offPN, (double)0.0F, u16, v0, 1);
                  SlopeRenderHelper.setupVertex((double)0.5F, midY, (double)0.5F, uMid, vMid, 7);
               }
            }
         } else {
            SlopeRenderHelper.prepareRender(Direction.DOWN, slopedSprite);
            if (SlopeRenderHelper.currentSide != null) {
               TextureAtlasSprite icon = slopedSprite;
               if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.DOWN.get3DDataValue()] != null) {
                  icon = SlopeRenderHelper.faceSprites[Direction.DOWN.get3DDataValue()];
               }

               if (icon != null) {
                  double uMid = (double)icon.getU((float)((8.0F)/16.0F));
                  double vMid = (double)icon.getV((float)((8.0F)/16.0F));
                  double u0 = (double)icon.getU((float)((0.0F)/16.0F));
                  double u16 = (double)icon.getU((float)((16.0F)/16.0F));
                  double v0 = (double)icon.getV((float)((0.0F)/16.0F));
                  double v16 = (double)icon.getV((float)((16.0F)/16.0F));
                  shadeTriangle((double)0.0F, (double)1.0F - offNN, (double)0.0F, (double)1.0F, (double)1.0F - offPN, (double)0.0F, (double)0.5F, (double)1.0F - midY, (double)0.5F);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNN, (double)0.0F, u0, v0, 2);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPN, (double)0.0F, u16, v0, 1);
                  SlopeRenderHelper.setupVertex((double)0.5F, (double)1.0F - midY, (double)0.5F, uMid, vMid, 4);
                  shadeTriangle((double)0.0F, (double)1.0F - offNP, (double)1.0F, (double)0.5F, (double)1.0F - midY, (double)0.5F, (double)1.0F, (double)1.0F - offPP, (double)1.0F);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNP, (double)1.0F, u0, v16, 3);
                  SlopeRenderHelper.setupVertex((double)0.5F, (double)1.0F - midY, (double)0.5F, uMid, vMid, 5);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPP, (double)1.0F, u16, v16, 0);
                  shadeTriangle((double)0.0F, (double)1.0F - offNP, (double)1.0F, (double)0.0F, (double)1.0F - offNN, (double)0.0F, (double)0.5F, (double)1.0F - midY, (double)0.5F);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNP, (double)1.0F, u0, v16, 3);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNN, (double)0.0F, u0, v0, 2);
                  SlopeRenderHelper.setupVertex((double)0.5F, (double)1.0F - midY, (double)0.5F, uMid, vMid, 6);
                  shadeTriangle((double)0.5F, (double)1.0F - midY, (double)0.5F, (double)1.0F, (double)1.0F - offPN, (double)0.0F, (double)1.0F, (double)1.0F - offPP, (double)1.0F);
                  SlopeRenderHelper.setupVertex((double)0.5F, (double)1.0F - midY, (double)0.5F, uMid, vMid, 7);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPN, (double)0.0F, u16, v0, 1);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPP, (double)1.0F, u16, v16, 0);
               }
            }
         }

         SlopeRenderHelper.startDrawing(7);
         TextureAtlasSprite flatSprite = sprite;
         if (turf != 0) {
            if (isPositive) {
               flatSprite = turfDirt;
               SlopeRenderHelper.baseR = 1.0F;
               SlopeRenderHelper.baseG = 1.0F;
               SlopeRenderHelper.baseB = 1.0F;
            } else {
               flatSprite = turfTop;
               SlopeRenderHelper.baseR = origR * tintR;
               SlopeRenderHelper.baseG = origG * tintG;
               SlopeRenderHelper.baseB = origB * tintB;
            }
         }

         if (isPositive) {
            SlopeRenderHelper.prepareRender(Direction.DOWN, flatSprite);
            if (SlopeRenderHelper.currentSide != null) {
               TextureAtlasSprite icon = flatSprite;
               if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.DOWN.get3DDataValue()] != null) {
                  icon = SlopeRenderHelper.faceSprites[Direction.DOWN.get3DDataValue()];
               }

               if (icon != null) {
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)0.0F, (double)1.0F, (double)icon.getU((float)((0.0F)/16.0F)), (double)icon.getV((float)((16.0F)/16.0F)), 3);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)0.0F, (double)0.0F, (double)icon.getU((float)((0.0F)/16.0F)), (double)icon.getV((float)((0.0F)/16.0F)), 2);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)0.0F, (double)0.0F, (double)icon.getU((float)((16.0F)/16.0F)), (double)icon.getV((float)((0.0F)/16.0F)), 1);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)0.0F, (double)1.0F, (double)icon.getU((float)((16.0F)/16.0F)), (double)icon.getV((float)((16.0F)/16.0F)), 0);
               }
            }
         } else {
            SlopeRenderHelper.prepareRender(Direction.UP, flatSprite);
            if (SlopeRenderHelper.currentSide != null) {
               TextureAtlasSprite icon = flatSprite;
               if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.UP.get3DDataValue()] != null) {
                  icon = SlopeRenderHelper.faceSprites[Direction.UP.get3DDataValue()];
               }

               if (icon != null) {
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F, (double)1.0F, (double)icon.getU((float)((16.0F)/16.0F)), (double)icon.getV((float)((16.0F)/16.0F)), 0);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F, (double)0.0F, (double)icon.getU((float)((16.0F)/16.0F)), (double)icon.getV((float)((0.0F)/16.0F)), 1);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F, (double)0.0F, (double)icon.getU((float)((0.0F)/16.0F)), (double)icon.getV((float)((0.0F)/16.0F)), 2);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F, (double)1.0F, (double)icon.getU((float)((0.0F)/16.0F)), (double)icon.getV((float)((16.0F)/16.0F)), 3);
               }
            }
         }

         if (turf != 0) {
            SlopeRenderHelper.baseR = 1.0F;
            SlopeRenderHelper.baseG = 1.0F;
            SlopeRenderHelper.baseB = 1.0F;
            renderSideFaces(offNN, offNP, offPN, offPP, isPositive, turfSide, false);
            if (turfOverlay != null) {
               SlopeRenderHelper.baseR = origR * tintR;
               SlopeRenderHelper.baseG = origG * tintG;
               SlopeRenderHelper.baseB = origB * tintB;
               renderSideFaces(offNN, offNP, offPN, offPP, isPositive, turfOverlay, true);
            }

            SlopeRenderHelper.baseR = origR;
            SlopeRenderHelper.baseG = origG;
            SlopeRenderHelper.baseB = origB;
         } else {
            renderSideFaces(offNN, offNP, offPN, offPP, isPositive, sprite, false);
         }

      }
   }

   private static void shadeTriangle(double ax, double ay, double az, double bx, double by, double bz, double cx, double cy, double cz) {
      double ux = bx - ax;
      double uy = by - ay;
      double uz = bz - az;
      double vx = cx - ax;
      double vy = cy - ay;
      double vz = cz - az;
      double nx = uy * vz - uz * vy;
      double ny = uz * vx - ux * vz;
      double nz = ux * vy - uy * vx;
      double len = Math.sqrt(nx * nx + ny * ny + nz * nz);
      if (!(len < 1.0E-9)) {
         nx /= len;
         ny /= len;
         nz /= len;
         double lightness = nx * nx * 0.6 + ny * ny * (ny > (double)0.0F ? (double)1.0F : (double)0.5F) + nz * nz * 0.8;
         SlopeRenderHelper.currentLightness = (float)Math.min(lightness, (double)1.0F);
      }
   }

   private static void renderSideFaces(double offNN, double offNP, double offPN, double offPP, boolean isPositive, TextureAtlasSprite sprite, boolean floating) {
      if (offNN + offPN > 0.001) {
         SlopeRenderHelper.prepareRender(Direction.NORTH, sprite);
         if (SlopeRenderHelper.currentSide != null) {
            TextureAtlasSprite icon = sprite;
            if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.NORTH.get3DDataValue()] != null) {
               icon = SlopeRenderHelper.faceSprites[Direction.NORTH.get3DDataValue()];
            }

            if (icon != null) {
               if (isPositive) {
                  double vTL = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offPN * (double)16.0F))/16.0F));
                  double vTR = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offNN * (double)16.0F))/16.0F));
                  double vBL = floating ? (double)icon.getV((float)(((offPN * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double vBR = floating ? (double)icon.getV((float)(((offNN * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)1.0F, offPN, (double)0.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)0.0F, (double)0.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)0.0F, (double)0.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)0.0F, offNN, (double)0.0F, uR, vTR, 3);
               } else {
                  double vTL = (double)icon.getV((float)((0.0F)/16.0F));
                  double vBL = (double)icon.getV((float)(((offPN * (double)16.0F))/16.0F));
                  double vBR = (double)icon.getV((float)(((offNN * (double)16.0F))/16.0F));
                  double vTR = (double)icon.getV((float)((0.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F, (double)0.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPN, (double)0.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNN, (double)0.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F, (double)0.0F, uR, vTR, 3);
               }
            }
         }
      }

      if (offNP + offPP > 0.001) {
         SlopeRenderHelper.prepareRender(Direction.SOUTH, sprite);
         if (SlopeRenderHelper.currentSide != null) {
            TextureAtlasSprite icon = sprite;
            if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.SOUTH.get3DDataValue()] != null) {
               icon = SlopeRenderHelper.faceSprites[Direction.SOUTH.get3DDataValue()];
            }

            if (icon != null) {
               if (isPositive) {
                  double vTL = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offNP * (double)16.0F))/16.0F));
                  double vTR = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offPP * (double)16.0F))/16.0F));
                  double vBL = floating ? (double)icon.getV((float)(((offNP * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double vBR = floating ? (double)icon.getV((float)(((offPP * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)0.0F, offNP, (double)1.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)0.0F, (double)1.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)0.0F, (double)1.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)1.0F, offPP, (double)1.0F, uR, vTR, 3);
               } else {
                  double vTL = (double)icon.getV((float)((0.0F)/16.0F));
                  double vBL = (double)icon.getV((float)(((offNP * (double)16.0F))/16.0F));
                  double vBR = (double)icon.getV((float)(((offPP * (double)16.0F))/16.0F));
                  double vTR = (double)icon.getV((float)((0.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F, (double)1.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNP, (double)1.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPP, (double)1.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F, (double)1.0F, uR, vTR, 3);
               }
            }
         }
      }

      if (offNN + offNP > 0.001) {
         SlopeRenderHelper.prepareRender(Direction.WEST, sprite);
         if (SlopeRenderHelper.currentSide != null) {
            TextureAtlasSprite icon = sprite;
            if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.WEST.get3DDataValue()] != null) {
               icon = SlopeRenderHelper.faceSprites[Direction.WEST.get3DDataValue()];
            }

            if (icon != null) {
               if (isPositive) {
                  double vTL = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offNN * (double)16.0F))/16.0F));
                  double vTR = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offNP * (double)16.0F))/16.0F));
                  double vBL = floating ? (double)icon.getV((float)(((offNN * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double vBR = floating ? (double)icon.getV((float)(((offNP * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)0.0F, offNN, (double)0.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)0.0F, (double)0.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)0.0F, (double)1.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)0.0F, offNP, (double)1.0F, uR, vTR, 3);
               } else {
                  double vTL = (double)icon.getV((float)((0.0F)/16.0F));
                  double vBL = (double)icon.getV((float)(((offNN * (double)16.0F))/16.0F));
                  double vBR = (double)icon.getV((float)(((offNP * (double)16.0F))/16.0F));
                  double vTR = (double)icon.getV((float)((0.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F, (double)0.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNN, (double)0.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F - offNP, (double)1.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)0.0F, (double)1.0F, (double)1.0F, uR, vTR, 3);
               }
            }
         }
      }

      if (offPN + offPP > 0.001) {
         SlopeRenderHelper.prepareRender(Direction.EAST, sprite);
         if (SlopeRenderHelper.currentSide != null) {
            TextureAtlasSprite icon = sprite;
            if (SlopeRenderHelper.faceSprites != null && SlopeRenderHelper.faceSprites[Direction.EAST.get3DDataValue()] != null) {
               icon = SlopeRenderHelper.faceSprites[Direction.EAST.get3DDataValue()];
            }

            if (icon != null) {
               if (isPositive) {
                  double vTL = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offPP * (double)16.0F))/16.0F));
                  double vTR = floating ? (double)icon.getV((float)((0.0F)/16.0F)) : (double)icon.getV((float)((((float)16.0F - offPN * (double)16.0F))/16.0F));
                  double vBL = floating ? (double)icon.getV((float)(((offPP * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double vBR = floating ? (double)icon.getV((float)(((offPN * (double)16.0F))/16.0F)) : (double)icon.getV((float)((16.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)1.0F, offPP, (double)1.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)0.0F, (double)1.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)0.0F, (double)0.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)1.0F, offPN, (double)0.0F, uR, vTR, 3);
               } else {
                  double vTL = (double)icon.getV((float)((0.0F)/16.0F));
                  double vBL = (double)icon.getV((float)(((offPP * (double)16.0F))/16.0F));
                  double vBR = (double)icon.getV((float)(((offPN * (double)16.0F))/16.0F));
                  double vTR = (double)icon.getV((float)((0.0F)/16.0F));
                  double uL = (double)icon.getU((float)((0.0F)/16.0F));
                  double uR = (double)icon.getU((float)((16.0F)/16.0F));
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F, (double)1.0F, uL, vTL, 0);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPP, (double)1.0F, uL, vBL, 1);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F - offPN, (double)0.0F, uR, vBR, 2);
                  SlopeRenderHelper.setupVertex((double)1.0F, (double)1.0F, (double)0.0F, uR, vTR, 3);
               }
            }
         }
      }

   }
}
