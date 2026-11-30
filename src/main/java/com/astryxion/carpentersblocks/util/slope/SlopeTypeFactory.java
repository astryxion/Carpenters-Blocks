package com.astryxion.carpentersblocks.util.slope;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.slope.type.ObliqueExt;
import com.astryxion.carpentersblocks.util.slope.type.ObliqueInt;
import com.astryxion.carpentersblocks.util.slope.type.Prism;
import com.astryxion.carpentersblocks.util.slope.type.Prism1P;
import com.astryxion.carpentersblocks.util.slope.type.Prism2P;
import com.astryxion.carpentersblocks.util.slope.type.Prism3P;
import com.astryxion.carpentersblocks.util.slope.type.Prism4P;
import com.astryxion.carpentersblocks.util.slope.type.PrismWedge;
import com.astryxion.carpentersblocks.util.slope.type.Wedge;
import com.astryxion.carpentersblocks.util.slope.type.WedgeExt;
import com.astryxion.carpentersblocks.util.slope.type.WedgeInt;
import com.astryxion.carpentersblocks.util.slope.type.WedgeSide;

public class SlopeTypeFactory {
   private static SlopeTypeFactory instance = null;

   public static SlopeTypeFactory getInstance() {
      if (instance == null) {
         instance = new SlopeTypeFactory();
      }

      return instance;
   }

   public SlopeType getSlope(Slope.Type type) {
      switch (type) {
         case WEDGE_SIDE:
            return new WedgeSide();
         case WEDGE:
            return new Wedge();
         case WEDGE_INT:
            return new WedgeInt();
         case WEDGE_EXT:
            return new WedgeExt();
         case OBLIQUE_INT:
            return new ObliqueInt();
         case OBLIQUE_EXT:
            return new ObliqueExt();
         case PRISM:
            return new Prism();
         case PRISM_1P:
            return new Prism1P();
         case PRISM_2P:
            return new Prism2P();
         case PRISM_3P:
            return new Prism3P();
         case PRISM_4P:
            return new Prism4P();
         case PRISM_WEDGE:
            return new PrismWedge();
         default:
            return null;
      }
   }
}

