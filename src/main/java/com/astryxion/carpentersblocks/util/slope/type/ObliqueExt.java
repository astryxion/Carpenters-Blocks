package com.astryxion.carpentersblocks.util.slope.type;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.slope.SlopeType;

public class ObliqueExt implements SlopeType {
   public Slope getNextSlopeType(Slope slope) {
      int slopeID = slope.slopeID;
      if (slope.isPositive) {
         slopeID -= 4;
      } else {
         slopeID = 45;
      }

      return Slope.getSlopeById(slopeID);
   }
}

