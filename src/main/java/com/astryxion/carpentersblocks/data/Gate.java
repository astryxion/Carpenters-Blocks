package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class Gate {
   public static final byte TYPE_VANILLA = 0;
   public static final byte TYPE_VANILLA_X1 = 1;
   public static final byte TYPE_VANILLA_X2 = 2;
   public static final byte TYPE_VANILLA_X3 = 3;
   public static final byte TYPE_PICKET = 4;
   public static final byte TYPE_SHADOWBOX = 5;
   public static final byte TYPE_WALL = 6;
   public static final byte FACING_ON_X = 0;
   public static final byte FACING_ON_Z = 1;
   public static final byte STATE_CLOSED = 0;
   public static final byte STATE_OPEN = 1;
   public static final byte DIR_POS = 0;
   public static final byte DIR_NEG = 1;

   public static int getType(TEBase TE) {
      return TE.getData() & 15;
   }

   public static void setType(TEBase TE, int type) {
      int temp = TE.getData() & -16 | type;
      TE.setData(temp);
   }

   public static int getFacing(TEBase TE) {
      return (TE.getData() & 32) >> 5;
   }

   public static void setFacing(TEBase TE, int facing) {
      int temp = TE.getData() & -33 | facing << 5;
      TE.setData(temp);
   }

   public static int getState(TEBase TE) {
      return (TE.getData() & 64) >> 6;
   }

   public static void setState(TEBase TE, int state, boolean playSound) {
      int temp = TE.getData() & -65 | state << 6;
      Level world = TE.getLevel();
      if (world != null && !world.isClientSide() && playSound) {
         world.levelEvent((Player)null, 1008, TE.getBlockPos(), 0);
      }

      TE.setData(temp);
   }

   public static int getDirOpen(TEBase TE) {
      return (TE.getData() & 16) >> 4;
   }

   public static void setDirOpen(TEBase TE, int dirOpen) {
      int temp = TE.getData() & -17 | dirOpen << 4;
      TE.setData(temp);
   }
}

