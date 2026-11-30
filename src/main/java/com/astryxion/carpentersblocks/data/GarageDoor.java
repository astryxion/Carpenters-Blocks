package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class GarageDoor extends AbstractMultiBlock implements ISided {
   public static final GarageDoor INSTANCE = new GarageDoor();
   public static final int TYPE_DEFAULT = 0;
   public static final int TYPE_GLASS_TOP = 1;
   public static final int TYPE_GLASS = 2;
   public static final int TYPE_SIDING = 3;
   public static final int TYPE_HIDDEN = 4;
   public static final int STATE_CLOSED = 0;
   public static final int STATE_OPEN = 1;
   public static final byte DOOR_NONRIGID = 0;
   public static final byte DOOR_RIGID = 1;

   public int getType(TEBase TE) {
      return TE.getData() & 15;
   }

   public void setType(TEBase TE, int type) {
      int temp = TE.getData() & -16 | type;
      TE.setData(temp);
   }

   public Direction getDirection(TEBase TE) {
      int side = (TE.getData() & 112) >> 4;
      return Direction.from3DDataValue(side);
   }

   public boolean setDirection(TEBase TE, Direction dir) {
      int temp = TE.getData() & -113 | dir.get3DDataValue() << 4;
      return TE.setData(temp);
   }

   public int getState(TEBase TE) {
      return (TE.getData() & 128) >> 7;
   }

   public void setState(TEBase TE, int state) {
      int temp = TE.getData() & -129 | state << 7;
      TE.setData(temp);
   }

   public boolean isRigid(TEBase TE) {
      return this.getRigidity(TE) == 1;
   }

   public int getRigidity(TEBase TE) {
      return (TE.getData() & 256) >> 8;
   }

   public void setRigidity(TEBase TE, int rigidity) {
      int temp = TE.getData() & -257 | rigidity << 8;
      TE.setData(temp);
   }

   public void setHost(TEBase TE) {
      int temp = TE.getData() | 512;
      TE.setData(temp);
   }

   public boolean isHost(TEBase TE) {
      return (TE.getData() & 512) > 0;
   }

   @OnlyIn(Dist.CLIENT)
   public void playStateChangeSound(TEBase TE) {
      Set<TEBase> set = this.getBlocks(TE, BlockRegistry.blockCarpentersGarageDoor);
      List<TEBase> list = new ArrayList(set);
      if (!list.isEmpty()) {
         Collections.sort(list, new DoorPieceDistanceComparator());
         if (((TEBase)list.get(0)).equals(TE) && TE.getLevel() != null) {
            TE.getLevel().levelEvent((Player)null, 1003, TE.getBlockPos(), 0);
         }
      }

   }

   public TEBase findReferencePiece(Level world, BlockPos pos, Direction axis) {
      Direction dir = axis.getClockWise();
      BlockPos current = pos;

      do {
         TEBase temp1 = BlockProperties.getBlockEntity(BlockRegistry.blockCarpentersGarageDoor, world, current.relative(dir));
         TEBase temp2 = BlockProperties.getBlockEntity(BlockRegistry.blockCarpentersGarageDoor, world, current.relative(dir.getOpposite()));
         if (temp1 != null && this.getDirection(temp1).equals(axis)) {
            return temp1;
         }

         if (temp2 != null && this.getDirection(temp2).equals(axis)) {
            return temp2;
         }

         current = current.below();
      } while(current.getY() > 1 && world.getBlockState(current).getBlock() == Blocks.AIR);

      return null;
   }

   public TEBase findReferencePiece(Level world, int x, int y, int z, Direction axis) {
      return this.findReferencePiece(world, new BlockPos(x, y, z), axis);
   }

   public void replicate(TEBase src, TEBase dest) {
      this.setDirection(dest, this.getDirection(src));
      this.setRigidity(dest, this.getRigidity(src));
      this.setState(dest, this.getState(src));
      this.setType(dest, this.getType(src));
      dest.copyOwner(src);
   }

   public boolean isOpen(TEBase TE) {
      return this.getState(TE) == 1;
   }

   public boolean isBottommost(TEBase TE) {
      if (TE.getLevel() == null) {
         return false;
      } else {
         return TE.getLevel().getBlockState(TE.getBlockPos().below()).getBlock() != BlockRegistry.blockCarpentersGarageDoor;
      }
   }

   public TEBase getTopmost(Level world, BlockPos pos) {
      BlockPos current;
      for(current = pos; world.getBlockState(current.above()).getBlock() == BlockRegistry.blockCarpentersGarageDoor; current = current.above()) {
      }

      BlockEntity te = world.getBlockEntity(current);
      return te instanceof TEBase ? (TEBase)te : null;
   }

   public TEBase getTopmost(Level world, int x, int y, int z) {
      return this.getTopmost(world, new BlockPos(x, y, z));
   }

   public TEBase getBottommost(Level world, BlockPos pos) {
      BlockPos current;
      for(current = pos; world.getBlockState(current.below()).getBlock() == BlockRegistry.blockCarpentersGarageDoor; current = current.below()) {
      }

      BlockEntity te = world.getBlockEntity(current);
      return te instanceof TEBase ? (TEBase)te : null;
   }

   public TEBase getBottommost(Level world, int x, int y, int z) {
      return this.getBottommost(world, new BlockPos(x, y, z));
   }

   public boolean isVisible(TEBase TE) {
      return this.isOpen(TE) ? this.isHost(TE) : true;
   }

   public int getMatchingDataPattern(TEBase TE) {
      return TE.getData() & 112;
   }

   public Direction[] getLocateDirs(TEBase TE) {
      Direction dirPlane = this.getDirection(TE).getClockWise();
      Direction[] dirs = new Direction[]{Direction.UP, Direction.DOWN, dirPlane, dirPlane.getOpposite()};
      return dirs;
   }

   @OnlyIn(Dist.CLIENT)
   class DoorPieceDistanceComparator implements Comparator<TEBase> {
      public int compare(TEBase tileEntity1, TEBase tileEntity2) {
         double dist1 = Minecraft.getInstance().player.distanceToSqr(net.minecraft.world.phys.Vec3.atCenterOf(tileEntity1.getBlockPos()));
         double dist2 = Minecraft.getInstance().player.distanceToSqr(net.minecraft.world.phys.Vec3.atCenterOf(tileEntity2.getBlockPos()));
         return Double.compare(dist1, dist2);
      }
   }
}
