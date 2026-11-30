package com.astryxion.carpentersblocks.client.renderer.slope;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HelperOblWedge extends SlopeRenderHelper {
   public static void renderSlopeZNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.85F;
      switch (slopeID) {
         case 1:
            setupVertex(xMax, yMax, zMin, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMax, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 2:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 3);
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            break;
         case 4:
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            break;
         case 8:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
      }

   }

   public static void renderSlopeZPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      currentLightness = 0.85F;
      switch (slopeID) {
         case 0:
            setupVertex(xMin, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMin, yMin, zMax, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 3);
         case 1:
         case 2:
         case 4:
         case 6:
         case 7:
         case 8:
         default:
            break;
         case 3:
            setupVertex(xMin, yMax, zMin, uTL, vTL, 0);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMax, uTR, vTR, 3);
            break;
         case 5:
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            break;
         case 9:
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
      }

   }

   public static void renderSlopeXNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      currentLightness = 0.75F;
      switch (slopeID) {
         case 6:
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            break;
         case 10:
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
      }

   }

   public static void renderSlopeXPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      currentLightness = 0.75F;
      switch (slopeID) {
         case 7:
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            break;
         case 11:
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
      }

   }
}
