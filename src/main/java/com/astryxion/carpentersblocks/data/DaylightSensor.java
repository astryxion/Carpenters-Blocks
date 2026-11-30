package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.core.Direction;

public class DaylightSensor implements ISided {
   public static final byte POLARITY_POSITIVE = 0;
   public static final byte POLARITY_NEGATIVE = 1;
   public static final byte SENSITIVITY_SLEEP = 0;
   public static final byte SENSITIVITY_MONSTERS = 1;
   public static final byte SENSITIVITY_DYNAMIC = 2;

   public Direction getDirection(TEBase TE) {
      int side = (TE.getData() & 896) >> 7;
      return Direction.from3DDataValue(side);
   }

   public boolean setDirection(TEBase TE, Direction dir) {
      int temp = TE.getData() & -897 | dir.get3DDataValue() << 7;
      return TE.setData(temp);
   }

   public int getLightLevel(TEBase TE) {
      return TE.getData() & 15;
   }

   public void setLightLevel(TEBase TE, int lightLevel) {
      int temp = TE.getData() & -16 | lightLevel;
      TE.setData(temp);
   }

   public int getPolarity(TEBase TE) {
      return (TE.getData() & 16) >> 4;
   }

   public void setPolarity(TEBase TE, int state) {
      int temp = TE.getData() & -17 | state << 4;
      TE.setData(temp);
   }

   public int getSensitivity(TEBase TE) {
      return (TE.getData() & 96) >> 5;
   }

   private void setSensitivity(TEBase TE, int sensitivity) {
      int temp = TE.getData() & -97 | sensitivity << 5;
      TE.setData(temp);
   }

   public int setNextSensitivity(TEBase TE) {
      int sensitivity = this.getSensitivity(TE);
      ++sensitivity;
      if (sensitivity > 2) {
         sensitivity = 0;
      }

      this.setSensitivity(TE, sensitivity);
      return sensitivity;
   }

   public boolean isActive(TEBase TE) {
      return this.getRedstoneOutput(TE) > 0;
   }

   public int getRedstoneOutput(TEBase TE) {
      boolean posPolarity = this.getPolarity(TE) == 0;
      int output = 0;
      int lightLevel = this.getLightLevel(TE);
      int sensitivity = this.getSensitivity(TE);
      if (sensitivity == 0) {
         boolean active = posPolarity ? lightLevel > 11 : lightLevel <= 11;
         if (active) {
            output = 15;
         }
      } else if (sensitivity == 1) {
         boolean active = posPolarity ? lightLevel > 7 : lightLevel <= 7;
         if (active) {
            output = 15;
         }
      } else {
         output = posPolarity ? lightLevel : 15 - lightLevel;
      }

      return output;
   }
}

