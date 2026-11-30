package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;

public class FlowerPot {
   public static final byte COLOR_NATURAL = 0;
   public static final byte COLOR_ENRICHED = 1;

   public static int getAngle(TEBase TE) {
      return (TE.getData() & 3840) >> 8;
   }

   public static void setAngle(TEBase TE, int angle) {
      int temp = TE.getData() & -3841 | angle << 8;
      TE.setData(temp);
   }
}

