package com.astryxion.carpentersblocks.client.renderer.slope;

import com.astryxion.carpentersblocks.data.Slope;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HelperOrthoWedge extends SlopeRenderHelper {
   public static void renderFaceYNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.DOWN, icon);
      switch (slopeID) {
         case 0:
         case 28:
         case 40:
            setupVertex(xMin, yMin, zMax, uTR, vTR, 3);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            break;
         case 1:
         case 29:
         case 41:
            setupVertex(xMin, yMin, zMax, uTR, vTR, 3);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uTL, vTL, 0);
            break;
         case 2:
         case 30:
         case 42:
            setupVertex(xMin, yMin, zMax, uTR, vTR, 3);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMin, zMax, uTL, vTL, 0);
            break;
         case 3:
         case 31:
         case 43:
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uTL, vTL, 0);
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
      }

   }

   public static void renderFaceYPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.UP, icon);
      switch (slopeID) {
         case 0:
         case 32:
         case 36:
            setupVertex(xMax, yMax, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMax, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 1:
         case 33:
         case 37:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMax, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 2:
         case 34:
         case 38:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMin, yMax, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
            break;
         case 3:
         case 35:
         case 39:
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMax, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMax, zMin, uBR, vBR, 2);
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
      }

   }

   public static void renderFaceZNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      Slope slope = Slope.getSlopeById(slopeID);
      if (slope.isPositive) {
         if (slope.facings.contains(Direction.WEST)) {
            setupVertex(xMax, yMax, zMin, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMin, uBR, floatingIcon ? vTR : vBR, 2);
         } else {
            setupVertex(xMax, yMin, zMin, uBL, floatingIcon ? vTL : vBL, 1);
            setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMin, uTR, vTR, 3);
         }
      } else if (slope.facings.contains(Direction.WEST)) {
         setupVertex(xMax, yMax, zMin, uTL, vTL, 0);
         setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
         setupVertex(xMin, yMax, zMin, uTR, vTR, 3);
      } else {
         setupVertex(xMax, yMax, zMin, uTL, vTL, 0);
         setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
         setupVertex(xMin, yMax, zMin, uTR, vTR, 3);
      }

   }

   public static void renderFaceZPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      Slope slope = Slope.getSlopeById(slopeID);
      if (slope.isPositive) {
         if (slope.facings.contains(Direction.WEST)) {
            setupVertex(xMin, yMin, zMax, uBL, floatingIcon ? vTL : vBL, 1);
            setupVertex(xMax, yMin, zMax, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMax, uTR, vTR, 3);
         } else {
            setupVertex(xMin, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMin, yMin, zMax, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMax, uBR, floatingIcon ? vTR : vBR, 2);
         }
      } else if (slope.facings.contains(Direction.WEST)) {
         setupVertex(xMin, yMax, zMax, uTL, vTL, 0);
         setupVertex(xMax, yMin, zMax, uBR, vBR, 2);
         setupVertex(xMax, yMax, zMax, uTR, vTR, 3);
      } else {
         setupVertex(xMin, yMax, zMax, uTL, vTL, 0);
         setupVertex(xMin, yMin, zMax, uBL, vBL, 1);
         setupVertex(xMax, yMax, zMax, uTR, vTR, 3);
      }

   }

   public static void renderFaceXNeg(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      Slope slope = Slope.getSlopeById(slopeID);
      if (slope.isPositive) {
         if (slope.facings.contains(Direction.NORTH)) {
            setupVertex(xMin, yMin, zMin, uBL, floatingIcon ? vTL : vBL, 1);
            setupVertex(xMin, yMin, zMax, uBR, vBR, 2);
            setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
         } else {
            setupVertex(xMin, yMax, zMin, uTL, vTL, 0);
            setupVertex(xMin, yMin, zMin, uBL, vBL, 1);
            setupVertex(xMin, yMin, zMax, uBR, floatingIcon ? vTR : vBR, 2);
         }
      } else if (slope.facings.contains(Direction.NORTH)) {
         setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
         setupVertex(xMin, yMax, zMin, uTL, vTL, 0);
         setupVertex(xMin, yMin, zMax, uBR, vBR, 2);
      } else {
         setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
         setupVertex(xMin, yMax, zMin, uTL, vTL, 0);
         setupVertex(xMin, yMin, zMin, uBL, vBL, 1);
      }

   }

   public static void renderFaceXPos(int slopeID, TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      Slope slope = Slope.getSlopeById(slopeID);
      if (slope.isPositive) {
         if (slope.facings.contains(Direction.NORTH)) {
            setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
            setupVertex(xMax, yMin, zMax, uBL, vBL, 1);
            setupVertex(xMax, yMin, zMin, uBR, floatingIcon ? vTR : vBR, 2);
         } else {
            setupVertex(xMax, yMin, zMax, uBL, floatingIcon ? vTL : vBL, 1);
            setupVertex(xMax, yMin, zMin, uBR, vBR, 2);
            setupVertex(xMax, yMax, zMin, uTR, vTR, 3);
         }
      } else if (slope.facings.contains(Direction.NORTH)) {
         setupVertex(xMax, yMin, zMax, uBL, vBL, 1);
         setupVertex(xMax, yMax, zMin, uTR, vTR, 3);
         setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      } else {
         setupVertex(xMax, yMin, zMin, uBR, vBR, 2);
         setupVertex(xMax, yMax, zMin, uTR, vTR, 3);
         setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      }

   }
}
