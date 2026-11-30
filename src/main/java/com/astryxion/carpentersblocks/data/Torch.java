package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

public class Torch implements ISided {
   public static final byte TYPE_VANILLA = 0;
   public static final byte TYPE_LANTERN = 1;

   public Direction getDirection(TEBase TE) {
      return Direction.from3DDataValue(TE.getData() & 7);
   }

   public boolean setDirection(TEBase TE, Direction dir) {
      int temp = TE.getData() & -8 | dir.get3DDataValue();
      return TE.setData(temp);
   }

   public int getType(TEBase TE) {
      return (TE.getData() & 480) >> 5;
   }

   public void setType(TEBase TE, int type) {
      int temp = TE.getData() & -481 | (type & 15) << 5;
      TE.setData(temp);
   }

   public State getState(TEBase TE) {
      int temp = (TE.getData() & 24) >> 3;
      return temp == Torch.State.LIT.ordinal() ? Torch.State.LIT : (temp == Torch.State.SMOLDERING.ordinal() ? Torch.State.SMOLDERING : Torch.State.UNLIT);
   }

   public void setState(TEBase TE, State state) {
      if (state.ordinal() > this.getState(TE).ordinal()) {
         double[] headCoords = this.getHeadCoordinates(TE);
         Level world = TE.getLevel();
         if (world != null) {
            world.playSound((Player)null, headCoords[0], headCoords[1], headCoords[2], SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 2.6F + (world.getRandom().nextFloat() - world.getRandom().nextFloat()) * 0.8F);
         }
      }

      int temp = TE.getData() & -25 | state.ordinal() << 3;
      TE.setData(temp);
   }

   public double[] getHeadCoordinates(TEBase TE) {
      double xOffset = (double)((float)TE.getBlockPos().getX() + 0.5F);
      double yOffset = (double)((float)TE.getBlockPos().getY() + 0.7F);
      double zOffset = (double)((float)TE.getBlockPos().getZ() + 0.5F);
      double[] coords;
      if (this.getType(TE) == 0) {
         double offset1 = (double)0.22F;
         double offset2 = (double)0.27F;
         Direction side = this.getDirection(TE);
         switch (side) {
            case NORTH:
               coords = new double[]{xOffset, yOffset + offset1, zOffset + offset2};
               break;
            case SOUTH:
               coords = new double[]{xOffset, yOffset + offset1, zOffset - offset2};
               break;
            case WEST:
               coords = new double[]{xOffset + offset2, yOffset + offset1, zOffset};
               break;
            case EAST:
               coords = new double[]{xOffset - offset2, yOffset + offset1, zOffset};
               break;
            default:
               coords = new double[]{xOffset, yOffset, zOffset};
         }
      } else {
         coords = new double[]{xOffset, (double)((float)TE.getBlockPos().getY() + 0.5625F), zOffset};
      }

      return coords;
   }

   public static enum State {
      LIT,
      SMOLDERING,
      UNLIT;
   }
}

