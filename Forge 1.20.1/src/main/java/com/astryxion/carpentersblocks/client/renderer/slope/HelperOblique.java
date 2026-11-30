package com.astryxion.carpentersblocks.client.renderer.slope;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HelperOblique extends SlopeRenderHelper {
   public static void renderIntObliqueYNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.7F;
      double uMI = uTR - (uTR - uTL) / (double)2.0F;
      double vMI = vTL;
      switch (slopeID) {
         case 28:
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMax, yMax, zMax, uMI, vMI, 0);
            break;
         case 29:
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            setupVertex(xMin, yMax, zMin, uMI, vMI, 2);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            break;
         case 30:
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMin, uMI, vMI, 1);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            break;
         case 31:
            setupVertex(xMin, yMax, zMax, uMI, vMI, 3);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
      }

   }

   public static void renderIntObliqueYPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.9F;
      double uMI = uTR - (uTR - uTL) / (double)2.0F;
      double vMI = vBR;
      switch (slopeID) {
         case 32:
            setupVertex(xMax, yMin, zMax, uMI, vMI, 0);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            break;
         case 33:
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMin, yMin, zMin, uMI, vMI, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 34:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMin, uMI, vMI, 1);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            break;
         case 35:
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMin, yMin, zMax, uMI, vMI, 3);
      }

   }

   public static void renderExtObliqueYNegLeft(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.65F;
      double uTOP_MIDDLE = uTR;
      double uTOP_RIGHT_MIDDLE = uTOP_MIDDLE - (uTR - uTL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      switch (slopeID) {
         case 36:
            setupVertex(xMin, yMax, zMax, uTOP_RIGHT_MIDDLE, vTL, 0);
            setupVertex(xMin, yMin, zMin, uTOP_MIDDLE, vBL, 1);
            setupVertex(xMid, yMax, zMid, uTOP_MIDDLE, vTR, 4);
            break;
         case 37:
            setupVertex(xMid, yMax, zMid, uTOP_MIDDLE, vTR, 4);
            setupVertex(xMax, yMax, zMin, uTOP_RIGHT_MIDDLE, vTL, 0);
            setupVertex(xMax, yMin, zMax, uTOP_MIDDLE, vBL, 1);
            break;
         case 38:
            setupVertex(xMin, yMin, zMax, uTOP_MIDDLE, vBL, 1);
            setupVertex(xMid, yMax, zMid, uTOP_MIDDLE, vTR, 4);
            setupVertex(xMax, yMax, zMax, uTOP_RIGHT_MIDDLE, vTL, 0);
            break;
         case 39:
            setupVertex(xMin, yMax, zMin, uTOP_RIGHT_MIDDLE, vTL, 0);
            setupVertex(xMax, yMin, zMin, uTOP_MIDDLE, vBL, 1);
            setupVertex(xMid, yMax, zMid, uTOP_MIDDLE, vTR, 4);
      }

   }

   public static void renderExtObliqueYNegRight(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.65F;
      double uTOP_MIDDLE = uTR - (uTR - uTL) / (double)2.0F;
      double uTOP_LEFT_MIDDLE = uTOP_MIDDLE - (uTR - uTL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      switch (slopeID) {
         case 36:
            setupVertex(xMid, yMax, zMid, uTOP_LEFT_MIDDLE, vTL, 4);
            setupVertex(xMin, yMin, zMin, uTOP_LEFT_MIDDLE, vBL, 1);
            setupVertex(xMax, yMax, zMin, uTOP_MIDDLE, vTR, 3);
            break;
         case 37:
            setupVertex(xMin, yMax, zMax, uTOP_MIDDLE, vTR, 3);
            setupVertex(xMid, yMax, zMid, uTOP_LEFT_MIDDLE, vTL, 4);
            setupVertex(xMax, yMin, zMax, uTOP_LEFT_MIDDLE, vBL, 1);
            break;
         case 38:
            setupVertex(xMin, yMin, zMax, uTOP_LEFT_MIDDLE, vBL, 1);
            setupVertex(xMin, yMax, zMin, uTOP_MIDDLE, vTR, 3);
            setupVertex(xMid, yMax, zMid, uTOP_LEFT_MIDDLE, vTL, 4);
            break;
         case 39:
            setupVertex(xMid, yMax, zMid, uTOP_LEFT_MIDDLE, vTL, 4);
            setupVertex(xMax, yMin, zMin, uTOP_LEFT_MIDDLE, vBL, 1);
            setupVertex(xMax, yMax, zMax, uTOP_MIDDLE, vTR, 3);
      }

   }

   public static void renderExtObliqueYPosLeft(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.9F;
      double uMI1 = uBR;
      double uMI2 = uMI1 - (uBR - uBL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      switch (slopeID) {
         case 40:
            setupVertex(xMin, yMax, zMin, uMI1, vTL, 0);
            setupVertex(xMin, yMin, zMax, uMI2, vBL, 1);
            setupVertex(xMid, yMin, zMid, uMI1, vBR, 5);
            break;
         case 41:
            setupVertex(xMax, yMax, zMax, uMI1, vTL, 0);
            setupVertex(xMax, yMin, zMin, uMI2, vBL, 1);
            setupVertex(xMid, yMin, zMid, uMI1, vBR, 5);
            break;
         case 42:
            setupVertex(xMax, yMin, zMax, uMI2, vBL, 1);
            setupVertex(xMid, yMin, zMid, uMI1, vBR, 5);
            setupVertex(xMin, yMax, zMax, uMI1, vTL, 0);
            break;
         case 43:
            setupVertex(xMid, yMin, zMid, uMI1, vBR, 5);
            setupVertex(xMax, yMax, zMin, uMI1, vTL, 0);
            setupVertex(xMin, yMin, zMin, uMI2, vBL, 1);
      }

   }

   public static void renderExtObliqueYPosRight(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.9F;
      double uBOTTOM_MIDDLE = uBR - (uBR - uBL) / (double)2.0F;
      double uBOTTOM_LEFT_MIDDLE = uBOTTOM_MIDDLE - (uBR - uBL) / (double)2.0F;
      double xMid = xMax - (xMax - xMin) / (double)2.0F;
      double zMid = zMax - (zMax - zMin) / (double)2.0F;
      switch (slopeID) {
         case 40:
            setupVertex(xMid, yMin, zMid, uBOTTOM_LEFT_MIDDLE, vBL, 5);
            setupVertex(xMax, yMin, zMin, uBOTTOM_MIDDLE, vBR, 2);
            setupVertex(xMin, yMax, zMin, uBOTTOM_LEFT_MIDDLE, vTL, 0);
            break;
         case 41:
            setupVertex(xMax, yMax, zMax, uBOTTOM_LEFT_MIDDLE, vTL, 0);
            setupVertex(xMid, yMin, zMid, uBOTTOM_LEFT_MIDDLE, vBL, 5);
            setupVertex(xMin, yMin, zMax, uBOTTOM_MIDDLE, vBR, 2);
            break;
         case 42:
            setupVertex(xMid, yMin, zMid, uBOTTOM_LEFT_MIDDLE, vBL, 5);
            setupVertex(xMin, yMin, zMin, uBOTTOM_MIDDLE, vBR, 2);
            setupVertex(xMin, yMax, zMax, uBOTTOM_LEFT_MIDDLE, vTL, 0);
            break;
         case 43:
            setupVertex(xMax, yMin, zMax, uBOTTOM_MIDDLE, vBR, 2);
            setupVertex(xMax, yMax, zMin, uBOTTOM_LEFT_MIDDLE, vTL, 0);
            setupVertex(xMid, yMin, zMid, uBOTTOM_LEFT_MIDDLE, vBL, 5);
      }

   }
}
