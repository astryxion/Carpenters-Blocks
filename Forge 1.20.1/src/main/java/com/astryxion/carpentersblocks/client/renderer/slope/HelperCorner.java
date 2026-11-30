package com.astryxion.carpentersblocks.client.renderer.slope;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HelperCorner extends SlopeRenderHelper {
   public static void renderSlopeZNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      currentLightness = 0.85F;
      switch (slopeID) {
         case 13:
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            break;
         case 14:
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
         case 15:
         case 16:
         case 19:
         case 20:
         case 23:
         case 24:
         default:
            break;
         case 17:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 18:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 21:
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            break;
         case 22:
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            break;
         case 25:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            break;
         case 26:
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
      }

   }

   public static void renderSlopeZPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      currentLightness = 0.85F;
      switch (slopeID) {
         case 12:
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
         case 13:
         case 14:
         case 17:
         case 18:
         case 21:
         case 22:
         case 25:
         case 26:
         default:
            break;
         case 15:
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            break;
         case 16:
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            break;
         case 19:
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            break;
         case 20:
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            break;
         case 23:
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            break;
         case 24:
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            break;
         case 27:
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
      }

   }

   public static void renderSlopeXNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      currentLightness = 0.75F;
      switch (slopeID) {
         case 13:
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
         case 14:
         case 16:
         case 18:
         case 20:
         case 22:
         case 24:
         case 26:
         default:
            break;
         case 15:
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            break;
         case 17:
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            break;
         case 19:
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            break;
         case 21:
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 0);
            break;
         case 23:
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            setupVertex(xMin, yMax, zMin, uTL, vTL, 2);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            break;
         case 25:
            setupVertex(xMax, yMax, zMax, uTR, vTR, 0);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
            break;
         case 27:
            setupVertex(xMax, yMax, zMin, uTL, vTL, 1);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 2);
            setupVertex(xMin, yMin, zMax, uBR, vBR, 3);
      }

   }

   public static void renderSlopeXPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      currentLightness = 0.75F;
      switch (slopeID) {
         case 12:
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
         case 13:
         case 15:
         case 17:
         case 19:
         case 21:
         case 23:
         case 25:
         default:
            break;
         case 14:
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            break;
         case 16:
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            break;
         case 18:
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
            break;
         case 20:
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            break;
         case 22:
            setupVertex(xMin, yMin, zMax, uBL, vBL, 3);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 1);
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            break;
         case 24:
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 2);
            break;
         case 26:
            setupVertex(xMax, yMin, zMax, uBL, vBL, 0);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 1);
            setupVertex(xMin, yMax, zMax, uTL, vTL, 3);
      }

   }
}
