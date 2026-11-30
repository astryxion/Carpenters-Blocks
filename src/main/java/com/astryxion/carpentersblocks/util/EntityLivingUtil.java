package com.astryxion.carpentersblocks.util;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;

public class EntityLivingUtil {
   private static final Direction[] ROTATION_FACING;

   public static void decrementCurrentSlot(Player entityPlayer) {
      ItemStack itemStack = entityPlayer.getMainHandItem();
      if (!itemStack.isEmpty() && !entityPlayer.getAbilities().instabuild) {
         itemStack.shrink(1);
      }

   }

   public static int getRotationValue(LivingEntity entity) {
      return Mth.floor((double)(entity.getYRot() * 4.0F / 360.0F) + (double)0.5F) & 3;
   }

   public static Direction getRotationFacing(int rot) {
      return ROTATION_FACING[rot & 3];
   }

   public static Direction getFacing(LivingEntity entity) {
      return entity.getDirection();
   }

   static {
      ROTATION_FACING = new Direction[]{Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
   }
}

