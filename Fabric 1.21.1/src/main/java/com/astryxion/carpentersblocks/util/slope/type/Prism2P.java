package com.astryxion.carpentersblocks.util.slope.type;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.slope.SlopeType;

public class Prism2P implements SlopeType {
   public Slope getNextSlopeType(Slope slope) {
      int slopeID = slope.slopeID;
      if (!slope.equals(Slope.PRISM_2P_POS_NS) && !slope.equals(Slope.PRISM_2P_POS_WE)) {
         slopeID = 56;
      } else {
         slopeID = 52;
      }

      return Slope.getSlopeById(slopeID);
   }
}

