package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.core.Direction;

public class Ladder implements ISided {
   public static final byte DIR_ON_X = 0;
   public static final byte DIR_ON_Z = 1;
   public static final byte TYPE_DEFAULT = 0;
   public static final byte TYPE_RAIL = 1;
   public static final byte TYPE_POLE = 2;

   public Direction getDirection(TEBase TE) {
      return Direction.from3DDataValue(TE.getData() & 7);
   }

   public boolean setDirection(TEBase TE, Direction dir) {
      int temp = TE.getData() & -8 | dir.get3DDataValue();
      return TE.setData(temp);
   }

   public boolean isFreestanding(TEBase TE) {
      return this.getDirection(TE).get3DDataValue() < 2;
   }

   public int getType(TEBase TE) {
      return (TE.getData() & 120) >>> 3;
   }

   public void setType(TEBase TE, int type) {
      int temp = TE.getData() & -121 | type << 3;
      TE.setData(temp);
   }
}

