package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

public class PressurePlate implements ISided {
   public static final byte POLARITY_POSITIVE = 0;
   public static final byte POLARITY_NEGATIVE = 1;
   public static final byte STATE_OFF = 0;
   public static final byte STATE_ON = 1;
   public static final byte TRIGGER_PLAYER = 0;
   public static final byte TRIGGER_MONSTER = 1;
   public static final byte TRIGGER_ANIMAL = 2;
   public static final byte TRIGGER_ALL = 3;

   public Direction getDirection(TEBase TE) {
      return Direction.from3DDataValue(TE.getData() & 7);
   }

   public boolean setDirection(TEBase TE, Direction dir) {
      int temp = TE.getData() & -8 | dir.get3DDataValue();
      return TE.setData(temp);
   }

   public int getState(TEBase TE) {
      return (TE.getData() & 8) >> 3;
   }

   public void setState(TEBase TE, int state, boolean playSound) {
      int temp = TE.getData() & -9 | state << 3;
      Level world = TE.getLevel();
      if (world != null && !world.isClientSide() && BlockProperties.toBlock(BlockProperties.getCover(TE, 6)).defaultBlockState().getMapColor(null, null) != MapColor.WOOL && playSound && this.getState(TE) != state) {
         world.playSound((Player)null, TE.getBlockPos(), SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON, SoundSource.BLOCKS, 0.3F, this.getState(TE) == 1 ? 0.5F : 0.6F);
      }

      TE.setData(temp);
   }

   public int getPolarity(TEBase TE) {
      return (TE.getData() & 16) >> 4;
   }

   public void setPolarity(TEBase TE, int polarity) {
      int temp = TE.getData() & -17 | polarity << 4;
      TE.setData(temp);
   }

   public int getTriggerEntity(TEBase TE) {
      return (TE.getData() & 96) >> 5;
   }

   public void setTriggerEntity(TEBase TE, int trigger) {
      int temp = TE.getData() & -97 | trigger << 5;
      TE.setData(temp);
   }
}

