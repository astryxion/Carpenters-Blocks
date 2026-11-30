package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;

public class Hinge {
   public static final byte TYPE_GLASS_TOP = 0;
   public static final byte TYPE_GLASS_TALL = 1;
   public static final byte TYPE_PANELS = 2;
   public static final byte TYPE_SCREEN_TALL = 3;
   public static final byte TYPE_FRENCH_GLASS = 4;
   public static final byte TYPE_HIDDEN = 5;
   public static final byte FACING_XP = 0;
   public static final byte FACING_ZP = 1;
   public static final byte FACING_XN = 2;
   public static final byte FACING_ZN = 3;
   public static final byte HINGE_LEFT = 0;
   public static final byte HINGE_RIGHT = 1;
   public static final byte STATE_CLOSED = 0;
   public static final byte STATE_OPEN = 1;
   public static final byte PIECE_BOTTOM = 0;
   public static final byte PIECE_TOP = 1;
   public static final byte HINGED_NONRIGID = 0;
   public static final byte HINGED_RIGID = 1;

   public static int getType(TEBase TE) {
      return TE.getData() & 7;
   }

   public static void setType(TEBase TE, int type) {
      int temp = TE.getData() & -8 | type;
      TE.setData(temp);
   }

   public static int getHinge(TEBase TE) {
      return (TE.getData() & 8) >> 3;
   }

   public static void setHingeSide(TEBase TE, int hingeSide) {
      int temp = TE.getData() & -9 | hingeSide << 3;
      TE.setData(temp);
   }

   public static int getFacing(TEBase TE) {
      return (TE.getData() & 48) >> 4;
   }

   public static void setFacing(TEBase TE, int facing) {
      int temp = TE.getData() & -49 | facing << 4;
      TE.setData(temp);
   }

   public static int getState(TEBase TE) {
      return (TE.getData() & 64) >> 6;
   }

   public static void setState(TEBase TE, int state, boolean playSound) {
      int temp = TE.getData() & -65 | state << 6;
      Level world = TE.getLevel();
      if (world != null && !world.isClientSide() && playSound) {
         boolean isIron = getRigidity(TE) == 1;
         boolean isOpen = state == 1;
         SoundEvent sound = isIron ? (isOpen ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE) : (isOpen ? SoundEvents.WOODEN_DOOR_OPEN : SoundEvents.WOODEN_DOOR_CLOSE);
         world.playSound((Player)null, TE.getBlockPos(), sound, SoundSource.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
      }

      TE.setData(temp);
   }

   public static int getPiece(TEBase TE) {
      return (TE.getData() & 128) >> 7;
   }

   public static void setPiece(TEBase TE, int piece) {
      int temp = TE.getData() & -129 | piece << 7;
      TE.setData(temp);
   }

   public static int getRigidity(TEBase TE) {
      return (TE.getData() & 256) >> 8;
   }

   public static void setRigidity(TEBase TE, int rigid) {
      int temp = TE.getData() & -257 | rigid << 8;
      TE.setData(temp);
   }
}

