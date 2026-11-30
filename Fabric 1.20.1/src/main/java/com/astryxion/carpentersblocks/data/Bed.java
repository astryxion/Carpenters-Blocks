package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.EntityLivingUtil;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class Bed {
   public static final byte TYPE_NORMAL = 0;

   public static final int getType(TEBase TE) {
      return TE != null ? TE.getData() & 15 : 0;
   }

   public static void setType(TEBase TE, int type) {
      if (TE != null) {
         int temp = TE.getData() & -16 | type & 15;
         TE.setData(temp);
      }

   }

   public static boolean isOccupied(TEBase TE) {
      return TE != null && (TE.getData() & 16) != 0;
   }

   public static void setOccupied(TEBase TE, boolean isOccupied) {
      if (TE != null) {
         int temp = TE.getData() & -17;
         if (isOccupied) {
            temp |= 16;
         }

         TE.setData(temp);
      }

   }

   public static TEBase getOppositeTE(TEBase TE) {
      if (TE == null) {
         return null;
      } else {
         Direction dir = getDirection(TE);
         BlockPos targetPos = isHeadOfBed(TE) ? TE.getBlockPos().relative(dir) : TE.getBlockPos().relative(dir.getOpposite());
         Level world = TE.getLevel();
         if (world != null && targetPos != null && world.getBlockState(targetPos).getBlock() == BlockRegistry.blockCarpentersBed) {
            BlockEntity te = world.getBlockEntity(targetPos);
            if (te instanceof TEBase) {
               return (TEBase)te;
            }
         }

         return null;
      }
   }

   public static boolean isHeadOfBed(TEBase TE) {
      return TE != null && (TE.getData() & 32768) != 0;
   }

   public static void setHeadOfBed(TEBase TE) {
      if (TE != null) {
         int temp = (TE.getData() & ~32768) | 32768;
         TE.setData(temp);
      }

   }

   public static Direction getDirection(TEBase TE) {
      if (TE == null) {
         return Direction.NORTH;
      } else {
         int rot = (TE.getData() & 24576) >> 13;
         return EntityLivingUtil.getRotationFacing(rot).getOpposite();
      }
   }

   public static void setDirection(TEBase TE, int facing) {
      if (TE != null) {
         int temp = TE.getData() & -24577 | (facing & 3) << 13;
         TE.setData(temp);
      }

   }
}

