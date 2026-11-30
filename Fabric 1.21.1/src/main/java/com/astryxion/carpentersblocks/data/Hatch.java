package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;

public class Hatch {
   public static final byte TYPE_HIDDEN = 0;
   public static final byte TYPE_WINDOW = 1;
   public static final byte TYPE_SCREEN = 2;
   public static final byte TYPE_FRENCH_WINDOW = 3;
   public static final byte TYPE_PANEL = 4;
   public static final byte STATE_CLOSED = 0;
   public static final byte STATE_OPEN = 1;
   public static final byte POSITION_LOW = 0;
   public static final byte POSITION_HIGH = 1;
   public static final byte DIR_Z_NEG = 0;
   public static final byte DIR_Z_POS = 1;
   public static final byte DIR_X_NEG = 2;
   public static final byte DIR_X_POS = 3;
   public static final byte HINGED_NONRIGID = 0;
   public static final byte HINGED_RIGID = 1;

   public static int getType(TEBase TE) {
      return TE.getData() & 7;
   }

   public static void setType(TEBase TE, int type) {
      int temp = TE.getData() & -8 | type;
      TE.setData(temp);
   }

   public static int getBlockPos(TEBase TE) {
      return (TE.getData() & 8) >> 3;
   }

   public static void set(TEBase TE, int position) {
      int temp = TE.getData() & -9 | position << 3;
      TE.setData(temp);
   }

   public static int getState(TEBase TE) {
      return (TE.getData() & 16) >> 4;
   }

   public static void setState(TEBase TE, int state) {
      int temp = TE.getData() & -17 | state << 4;
      TE.setData(temp);
   }

   public static int getDir(TEBase TE) {
      return (TE.getData() & 96) >> 5;
   }

   public static void setDir(TEBase TE, int dir) {
      int temp = TE.getData() & -97 | dir << 5;
      TE.setData(temp);
   }

   public static int getRigidity(TEBase TE) {
      return (TE.getData() & 128) >> 7;
   }

   public static void setRigidity(TEBase TE, int rigid) {
      int temp = TE.getData() & -129 | rigid << 7;
      TE.setData(temp);
   }
}

