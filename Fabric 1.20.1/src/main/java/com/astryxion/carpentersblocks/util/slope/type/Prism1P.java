package com.astryxion.carpentersblocks.util.slope.type;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.slope.SlopeType;

public class Prism1P implements SlopeType {
   public Slope getNextSlopeType(Slope slope) {
      int slopeID = 50;
      return Slope.getSlopeById(slopeID);
   }
}

