package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.EntityLivingUtil;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.Container;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;

public class Safe {
   public static final byte STATE_CLOSED = 0;
   public static final byte STATE_OPEN = 1;
   public static final byte LOCK_SET = 0;
   public static final byte LOCK_UNSET = 1;
   public static final byte AUTOMATION_DISABLED = 0;
   public static final byte AUTOMATION_SEND = 1;
   public static final byte AUTOMATION_RECEIVE = 2;
   public static final byte AUTOMATION_ALL = 3;

   public static Direction getFacing(TEBase TE) {
      return EntityLivingUtil.getRotationFacing(TE.getData() & 3).getOpposite();
   }

   public static void setFacing(TEBase TE, int facing) {
      int temp = TE.getData() & -4 | facing;
      TE.setData(temp);
   }

   public static int getState(TEBase TE) {
      return (TE.getData() & 4) >> 2;
   }

   public static void setState(TEBase TE, int state) {
      int temp = TE.getData() & -5 | state << 2;
      TE.setData(temp);
   }

   public static boolean isLocked(TEBase TE) {
      return (TE.getData() & 8) == 0;
   }

   public static void setLocked(TEBase TE, boolean isLocked) {
      int temp = TE.getData() & -9 | (isLocked ? 0 : 1) << 3;
      TE.setData(temp);
   }

   public static int getAutoPerm(TEBase TE) {
      return (TE.getData() & 48) >> 4;
   }

   public static void setAutoPerm(TEBase TE, int autoPerm) {
      int temp = TE.getData() & -49 | autoPerm << 4;
      TE.setData(temp);
   }

   public static boolean isOpen(TEBase TE) {
      if (getState(TE) == 1 && TE.getLevel() != null) {
         float f = 5.0F;
         BlockPos pos = TE.getBlockPos();
         AABB aabb = new AABB((double)((float)pos.getX() - f), (double)((float)pos.getY() - f), (double)((float)pos.getZ() - f), (double)((float)(pos.getX() + 1) + f), (double)((float)(pos.getY() + 1) + f), (double)((float)(pos.getZ() + 1) + f));

         for(Player entityPlayer : TE.getLevel().getEntitiesOfClass(Player.class, aabb)) {
            if (entityPlayer.containerMenu instanceof ChestMenu) {
               Container iinventory = ((ChestMenu)entityPlayer.containerMenu).getContainer();
               if (iinventory.equals(TE)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean allowsInsertion(TEBase TE) {
      int autoPerm = getAutoPerm(TE);
      return autoPerm == 2 || autoPerm == 3;
   }

   public static boolean allowsExtraction(TEBase TE) {
      int autoPerm = getAutoPerm(TE);
      return autoPerm == 1 || autoPerm == 3;
   }
}

