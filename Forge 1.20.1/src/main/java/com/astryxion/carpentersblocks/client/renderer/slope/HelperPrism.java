package com.astryxion.carpentersblocks.client.renderer.slope;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HelperPrism extends SlopeRenderHelper {
   public static void renderSlopeYNegZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.7F;
      double uBM = uBR - (uBR - uBL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
      setupVertex(xMid, yMin, zMax, uBM, vBR, 4);
      setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
   }

   public static void renderSlopeYNegZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      currentLightness = 0.7F;
      double uBM = uBR - (uBR - uBL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
      setupVertex(xMid, yMin, zMin, uBM, vBR, 5);
      setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
   }

   public static void renderSlopeYNegXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      currentLightness = 0.65F;
      double uBM = uBR - (uBR - uBL) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
      setupVertex(xMax, yMin, zMid, uBM, vBR, 6);
      setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderSlopeYNegXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      currentLightness = 0.65F;
      double uBM = uBR - (uBR - uBL) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMin, yMin, zMid, uBM, vBR, 7);
      setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
   }

   public static void renderSlopeYPosZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.85F;
      double uTM = uTR - (uTR - uTL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      setupVertex(xMid, yMax, zMax, uTM, vTL, 4);
      setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
   }

   public static void renderSlopeYPosZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      currentLightness = 0.85F;
      double uTM = uTR - (uTR - uTL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      setupVertex(xMid, yMax, zMin, uTM, vTL, 5);
      setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
      setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
   }

   public static void renderSlopeYPosXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      currentLightness = 0.8F;
      double uTM = uTR - (uTR - uTL) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      setupVertex(xMax, yMax, zMid, uTM, vTL, 6);
      setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
      setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
   }

   public static void renderSlopeYPosXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      currentLightness = 0.8F;
      double uTM = uTR - (uTR - uTL) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      setupVertex(xMin, yMax, zMid, uTM, vTR, 7);
      setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
      setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
   }

   public static void renderWestPointSlopeZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.85F;
      setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
      setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderWestPointSlopeZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      currentLightness = 0.85F;
      setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
      setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
      setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
   }

   public static void renderEastPointSlopeZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.85F;
      setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderEastPointSlopeZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      currentLightness = 0.85F;
      setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
      setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
      setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
   }

   public static void renderNorthPointSlopeXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      currentLightness = 0.75F;
      setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
      setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
      setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
   }

   public static void renderNorthPointSlopeXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      currentLightness = 0.75F;
      setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
      setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
      setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
   }

   public static void renderSouthPointSlopeXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      currentLightness = 0.75F;
      setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
      setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
      setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
   }

   public static void renderSouthPointSlopeXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      currentLightness = 0.75F;
      setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
      setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
      setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
   }

   public static void renderWedgeSlopeZNeg(TextureAtlasSprite icon) {
      HelperOblWedge.renderSlopeZNeg(8, icon);
   }

   public static void renderWedgeSlopeZPos(TextureAtlasSprite icon) {
      HelperOblWedge.renderSlopeZPos(9, icon);
   }

   public static void renderWedgeSlopeXNeg(TextureAtlasSprite icon) {
      HelperOblWedge.renderSlopeXNeg(10, icon);
   }

   public static void renderWedgeSlopeXPos(TextureAtlasSprite icon) {
      HelperOblWedge.renderSlopeXPos(11, icon);
   }
}
