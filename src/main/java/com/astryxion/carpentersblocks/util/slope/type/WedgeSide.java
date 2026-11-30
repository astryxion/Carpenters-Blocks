package com.astryxion.carpentersblocks.util.slope.type;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.slope.SlopeType;

public class WedgeSide implements SlopeType {
   public Slope getNextSlopeType(Slope slope) {
      int slopeID = slope.slopeID;
      slopeID += 8;
      return Slope.getSlopeById(slopeID);
   }
}

