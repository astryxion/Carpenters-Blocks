package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.collapsible.CollapsibleUtil;
import net.minecraft.core.Direction;

public class Collapsible implements ISided {
   public static final Collapsible INSTANCE = new Collapsible();
   public static final int QUAD_XZNN = 0;
   public static final int QUAD_XZNP = 1;
   public static final int QUAD_XZPN = 2;
   public static final int QUAD_XZPP = 3;

   public static int getQuad(double hitX, double hitZ) {
      int xOffset = (int)Math.round(Math.max((double)0.0F, Math.min((double)1.0F, hitX)));
      int zOffset = (int)Math.round(Math.max((double)0.0F, Math.min((double)1.0F, hitZ)));
      if (xOffset == 0) {
         return zOffset == 0 ? 0 : 1;
      } else {
         return zOffset == 0 ? 2 : 3;
      }
   }

   public static void setQuadDepth(TEBase TE, int quad, int depth, boolean setChanged) {
      if (depth < 0) {
         depth = 0;
      } else if (depth > 16) {
         depth = 16;
      }

      int data = TE.getData();
      switch (quad) {
         case 0:
            data &= -8126465;
            data |= depth << 18;
            break;
         case 1:
            data &= -253953;
            data |= depth << 13;
            break;
         case 2:
            data &= -7937;
            data |= depth << 8;
            break;
         case 3:
            data &= -249;
            data |= depth << 3;
      }

      if (TE.getData() != data) {
         TE.setData(data);
         if (setChanged) {
            TE.setChanged();
            TE.markBlockForUpdate();
         }
      }

   }

   public static int getQuadDepth(TEBase TE, int quad) {
      int steps = 0;
      int data = TE.getData();
      switch (quad) {
         case 0:
            data &= 8126464;
            steps = data >> 18;
            break;
         case 1:
            data &= 253952;
            steps = data >> 13;
            break;
         case 2:
            data &= 7936;
            steps = data >> 8;
            break;
         case 3:
            data &= 248;
            steps = data >> 3;
      }

      return steps > 16 ? 16 : steps;
   }

   public static boolean isSideSolid(TEBase TE, Direction side) {
      switch (side) {
         case DOWN:
            return true;
         case UP:
            return CollapsibleUtil.isMax(TE);
         case NORTH:
            return getQuadDepth(TE, 0) + getQuadDepth(TE, 2) == 32;
         case SOUTH:
            return getQuadDepth(TE, 1) + getQuadDepth(TE, 3) == 32;
         case WEST:
            return getQuadDepth(TE, 1) + getQuadDepth(TE, 0) == 32;
         case EAST:
            return getQuadDepth(TE, 2) + getQuadDepth(TE, 3) == 32;
         default:
            return true;
      }
   }

   public boolean match(TEBase TE_1, TEBase TE_2) {
      return this.isPositive(TE_1) == this.isPositive(TE_2);
   }

   public boolean setDirection(TEBase TE, Direction dir) {
      int temp = TE.getData() & -8 | dir.get3DDataValue();
      return TE.setData(temp);
   }

   public Direction getDirection(TEBase TE) {
      return Direction.from3DDataValue(TE.getData() & 7);
   }

   public boolean isPositive(TEBase TE) {
      return this.getDirection(TE) == Direction.UP;
   }
}

