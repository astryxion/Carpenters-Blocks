package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;

public class Barrier {
   public static final byte TYPE_VANILLA = 0;
   public static final byte TYPE_VANILLA_X1 = 1;
   public static final byte TYPE_VANILLA_X2 = 2;
   public static final byte TYPE_VANILLA_X3 = 3;
   public static final byte TYPE_PICKET = 4;
   public static final byte TYPE_SHADOWBOX = 5;
   public static final byte TYPE_WALL = 6;
   public static final byte NO_POST = 0;
   public static final byte HAS_POST = 1;

   public static int getType(TEBase TE) {
      return TE.getData() & 15;
   }

   public static void setType(TEBase TE, int type) {
      int temp = TE.getData() & -16 | type;
      TE.setData(temp);
   }

   public static int getPost(TEBase TE) {
      return (TE.getData() & 16) >> 4;
   }

   public static void setPost(TEBase TE, int post) {
      int temp = TE.getData() & -17 | post << 4;
      TE.setData(temp);
   }
}

