package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import java.util.Arrays;
import net.minecraft.core.Direction;

public class Slab implements ISided {
   public static final byte BLOCK_FULL = 0;
   public static final byte SLAB_X_NEG = 1;
   public static final byte SLAB_X_POS = 2;
   public static final byte SLAB_Y_NEG = 3;
   public static final byte SLAB_Y_POS = 4;
   public static final byte SLAB_Z_NEG = 5;
   public static final byte SLAB_Z_POS = 6;
   private static final Integer[] DIR_MAP = new Integer[]{4, 5, 0, 1, 2, 3};

   public boolean setDirection(TEBase TE, Direction dir) {
      if (dir == null) {
         return false;
      } else {
         int data = TE.getData();
         int newData = Arrays.asList(DIR_MAP).indexOf(dir.get3DDataValue()) + 1;
         if (data != newData) {
            TE.setData(newData);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean setFullCube(TEBase TE) {
      return TE.setData(0);
   }

   public Direction getDirection(TEBase TE) {
      if (this.isCollisionShapeFullBlock(TE)) {
         return null;
      } else {
         int data = TE.getData();
         return data >= 1 && data <= DIR_MAP.length ? Direction.from3DDataValue(DIR_MAP[data - 1]) : null;
      }
   }

   public boolean isCollisionShapeFullBlock(TEBase TE) {
      return TE.getData() == 0;
   }
}

