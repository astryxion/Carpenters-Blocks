package com.astryxion.carpentersblocks.client.renderer.slope;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HelperTriangle extends SlopeRenderHelper {
   public static void renderFaceZNegXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      setupVertex(xMax, yMin, zMin, uBL, floatingIcon ? vTL : vBL, 1);
      setupVertex(xMin, yMin, zMin, uBR, vBR, 2);
      setupVertex(xMin, yMax, zMin, uTR, vTR, 3);
   }

   public static void renderFaceZNegXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.NORTH, icon);
      setupVertex(xMax, yMax, zMin, uTL, vTL, 0);
      setupVertex(xMax, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMin, zMin, uBR, floatingIcon ? vTR : vBR, 2);
   }

   public static void renderFaceZPosXNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      setupVertex(xMin, yMin, zMax, uBL, floatingIcon ? vTL : vBL, 1);
      setupVertex(xMax, yMin, zMax, uBR, vBR, 2);
      setupVertex(xMax, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderFaceZPosXPos(TextureAtlasSprite icon) {
      prepareRender(Direction.SOUTH, icon);
      setupVertex(xMin, yMin, zMax, uBL, vBL, 1);
      setupVertex(xMax, yMin, zMax, uBR, floatingIcon ? vTR : vBR, 2);
      setupVertex(xMin, yMax, zMax, uTL, vTL, 0);
   }

   public static void renderFaceXNegZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      setupVertex(xMin, yMin, zMin, uBL, floatingIcon ? vTL : vBL, 1);
      setupVertex(xMin, yMin, zMax, uBR, vBR, 2);
      setupVertex(xMin, yMax, zMax, uTR, vTR, 3);
   }

   public static void renderFaceXNegZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.WEST, icon);
      setupVertex(xMin, yMax, zMin, uTL, vTL, 0);
      setupVertex(xMin, yMin, zMin, uBL, vBL, 1);
      setupVertex(xMin, yMin, zMax, uBR, floatingIcon ? vTR : vBR, 2);
   }

   public static void renderFaceXPosZPos(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      setupVertex(xMax, yMin, zMax, uBL, floatingIcon ? vTL : vBL, 1);
      setupVertex(xMax, yMin, zMin, uBR, vBR, 2);
      setupVertex(xMax, yMax, zMin, uTR, vTR, 3);
   }

   public static void renderFaceXPosZNeg(TextureAtlasSprite icon) {
      prepareRender(Direction.EAST, icon);
      setupVertex(xMax, yMax, zMax, uTL, vTL, 0);
      setupVertex(xMax, yMin, zMax, uBL, vBL, 1);
      setupVertex(xMax, yMin, zMin, uBR, floatingIcon ? vTR : vBR, 2);
   }
}
