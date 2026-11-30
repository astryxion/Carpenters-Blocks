package com.astryxion.carpentersblocks.util.collapsible;

import com.astryxion.carpentersblocks.data.Collapsible;
import com.astryxion.carpentersblocks.tileentity.TEBase;

public class CollapsibleUtil {
   private static Collapsible data = new Collapsible();
   public static double CENTER_YMAX;
   public static double offset_XZNN;
   public static double offset_XZNP;
   public static double offset_XZPN;
   public static double offset_XZPP;

   public static boolean isMin(TEBase TE) {
      for(int quad = 0; quad < 4; ++quad) {
         if (Collapsible.getQuadDepth(TE, quad) > 0) {
            return false;
         }
      }

      return true;
   }

   public static boolean isMax(TEBase TE) {
      for(int quad = 0; quad < 4; ++quad) {
         if (Collapsible.getQuadDepth(TE, quad) < 16) {
            return false;
         }
      }

      return true;
   }

   public static void computeOffsets(TEBase TE) {
      double BIAS = isMin(TE) ? (double)9.765625E-4F : (double)0.0F;
      offset_XZNN = (double)Collapsible.getQuadDepth(TE, 0) / (double)16.0F + BIAS;
      offset_XZNP = (double)Collapsible.getQuadDepth(TE, 1) / (double)16.0F + BIAS;
      offset_XZPN = (double)Collapsible.getQuadDepth(TE, 2) / (double)16.0F + BIAS;
      offset_XZPP = (double)Collapsible.getQuadDepth(TE, 3) / (double)16.0F + BIAS;
      double NW_SE = Math.abs(offset_XZNN - offset_XZPP);
      double NE_SW = Math.abs(offset_XZPN - offset_XZNP);
      if (NW_SE < NE_SW) {
         CENTER_YMAX = (offset_XZPN + offset_XZNP) / (double)2.0F;
      } else {
         CENTER_YMAX = (offset_XZNN + offset_XZPP) / (double)2.0F;
      }

   }

   public static float getBoundsMaxDepth(TEBase TE) {
      float maxDepth = 0.0F;

      for(int quad = 0; quad < 4; ++quad) {
         float depth = (float)Collapsible.getQuadDepth(TE, quad) / 16.0F;
         if (depth > maxDepth) {
            maxDepth = depth;
         }
      }

      return maxDepth;
   }

   public static float[] genBounds(TEBase TE, int quad) {
      float xMin = 0.0F;
      float zMin = 0.0F;
      float xMax = 1.0F;
      float zMax = 1.0F;
      switch (quad) {
         case 0:
            xMax = 0.5F;
            zMax = 0.5F;
            break;
         case 1:
            xMax = 0.5F;
            zMin = 0.5F;
            break;
         case 2:
            xMin = 0.5F;
            zMax = 0.5F;
            break;
         case 3:
            xMin = 0.5F;
            zMin = 0.5F;
      }

      float maxDepth = getBoundsMaxDepth(TE);
      float depth = (float)Collapsible.getQuadDepth(TE, quad) / 16.0F;
      if (data.isPositive(TE)) {
         if (maxDepth - depth > 0.5F) {
            depth = maxDepth - 0.5F;
         }

         return new float[]{xMin, 0.0F, zMin, xMax, depth, zMax};
      } else {
         return new float[]{xMin, 1.0F - depth, zMin, xMax, 1.0F, zMax};
      }
   }
}

