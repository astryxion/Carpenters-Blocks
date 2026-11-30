package com.astryxion.carpentersblocks.util.slope;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import net.minecraft.core.Direction;

public class SlopeUtil {
   public int getNumBoxesPerPass(Slope slope) {
      switch (slope.type) {
         case PRISM:
         case PRISM_1P:
         case PRISM_2P:
         case PRISM_3P:
         case PRISM_4P:
            return FeatureRegistry.slopeSmoothness / 2;
         default:
            return FeatureRegistry.slopeSmoothness;
      }
   }

   public int getNumPasses(Slope slope) {
      switch (slope.type) {
         case PRISM:
         case PRISM_1P:
         case PRISM_2P:
         case PRISM_3P:
         case PRISM_4P:
            return 5;
         case OBLIQUE_EXT:
            return this.getNumBoxesPerPass(slope);
         case OBLIQUE_INT:
            return 3;
         case WEDGE_INT:
            return 2;
         case PRISM_WEDGE:
            return 2;
         default:
            return 1;
      }
   }

   public float[] genBounds(Slope slope, int slice, int precision, int pass) {
      ++pass;
      float zeroPassOffset = (float)(pass - 1) / (float)this.getNumPasses(slope);
      float onePassOffset = (float)pass / (float)this.getNumPasses(slope);
      float zeroOffset = (float)slice / (float)precision;
      float oneOffset = (float)(slice + 1) / (float)precision;
      switch (slope.slopeID) {
         case 0:
            return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F, 1.0F - zeroOffset};
         case 1:
            return new float[]{zeroOffset, 0.0F, 1.0F - oneOffset, 1.0F, 1.0F, 1.0F};
         case 2:
            return new float[]{0.0F, 0.0F, zeroOffset, oneOffset, 1.0F, 1.0F};
         case 3:
            return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, 1.0F, oneOffset};
         case 4:
            return new float[]{0.0F, 1.0F - oneOffset, zeroOffset, 1.0F, 1.0F, 1.0F};
         case 5:
            return new float[]{0.0F, zeroOffset, 0.0F, 1.0F, 1.0F, oneOffset};
         case 6:
            return new float[]{zeroOffset, 1.0F - oneOffset, 0.0F, 1.0F, 1.0F, 1.0F};
         case 7:
            return new float[]{0.0F, zeroOffset, 0.0F, oneOffset, 1.0F, 1.0F};
         case 8:
            return new float[]{0.0F, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
         case 9:
            return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F - zeroOffset, oneOffset};
         case 10:
            return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F};
         case 11:
            return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F - zeroOffset, 1.0F};
         case 17:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
            }
         case 19:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F - zeroOffset, oneOffset};
            }
         case 18:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F - zeroOffset, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
            }
         case 16:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F - zeroOffset, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F - zeroOffset, oneOffset};
            }
         case 13:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 1.0F - oneOffset, 0.0F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 1.0F - oneOffset, zeroOffset, 1.0F, 1.0F, 1.0F};
            }
         case 15:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 1.0F - oneOffset, 0.0F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, zeroOffset, 0.0F, 1.0F, 1.0F, oneOffset};
            }
         case 14:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, zeroOffset, 0.0F, oneOffset, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 1.0F - oneOffset, zeroOffset, 1.0F, 1.0F, 1.0F};
            }
         case 12:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, zeroOffset, 0.0F, oneOffset, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, zeroOffset, 0.0F, 1.0F, 1.0F, oneOffset};
            }
         case 25:
            return new float[]{zeroOffset, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
         case 20:
            return new float[]{0.0F, 1.0F - oneOffset, 0.0F, 1.0F - zeroOffset, 1.0F, 1.0F - zeroOffset};
         case 21:
            return new float[]{zeroOffset, 1.0F - oneOffset, zeroOffset, 1.0F, 1.0F, 1.0F};
         case 22:
            return new float[]{0.0F, 1.0F - oneOffset, zeroOffset, 1.0F - zeroOffset, 1.0F, 1.0F};
         case 23:
            return new float[]{zeroOffset, 1.0F - oneOffset, 0.0F, 1.0F, 1.0F, 1.0F - zeroOffset};
         case 24:
            return new float[]{0.0F, 0.0F, 0.0F, 1.0F - zeroOffset, oneOffset, 1.0F - zeroOffset};
         case 26:
            return new float[]{0.0F, 0.0F, zeroOffset, 1.0F - zeroOffset, oneOffset, 1.0F};
         case 27:
            return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F - zeroOffset};
         case 28:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F, 1.0F - zeroOffset};
               case 2:
                  return new float[]{0.0F, zeroOffset, 0.0F, oneOffset, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, zeroOffset, 0.0F, 1.0F, 1.0F, oneOffset};
               default:
                  return null;
            }
         case 29:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 0.0F, 1.0F - oneOffset, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{zeroOffset, 1.0F - oneOffset, 0.0F, 1.0F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, 1.0F - oneOffset, zeroOffset, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 30:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, 0.0F, zeroOffset, oneOffset, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, zeroOffset, 0.0F, oneOffset, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, 1.0F - oneOffset, zeroOffset, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 31:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, 1.0F, oneOffset};
               case 2:
                  return new float[]{zeroOffset, 1.0F - oneOffset, 0.0F, 1.0F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, zeroOffset, 0.0F, 1.0F, 1.0F, oneOffset};
               default:
                  return null;
            }
         case 32:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F, 1.0F - zeroOffset};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F - zeroOffset, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F - zeroOffset, oneOffset};
               default:
                  return null;
            }
         case 33:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 0.0F, 1.0F - oneOffset, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
               default:
                  return null;
            }
         case 34:
            switch (pass) {
               case 1:
                  return new float[]{0.0F, 0.0F, zeroOffset, oneOffset, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F - zeroOffset, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
               default:
                  return null;
            }
         case 35:
            switch (pass) {
               case 1:
                  return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, 1.0F, oneOffset};
               case 2:
                  return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F - zeroOffset, oneOffset};
               default:
                  return null;
            }
         case 36:
            return new float[]{0.0F, 1.0F - onePassOffset, 0.0F, oneOffset * (1.0F - zeroPassOffset), 1.0F, 1.0F - zeroPassOffset - zeroOffset * (1.0F - zeroPassOffset)};
         case 37:
            return new float[]{zeroPassOffset + zeroOffset * (1.0F - zeroPassOffset), 1.0F - onePassOffset, 1.0F - oneOffset * (1.0F - zeroPassOffset), 1.0F, 1.0F, 1.0F};
         case 38:
            return new float[]{0.0F, 1.0F - onePassOffset, zeroPassOffset + zeroOffset * (1.0F - zeroPassOffset), oneOffset * (1.0F - zeroPassOffset), 1.0F, 1.0F};
         case 39:
            return new float[]{zeroPassOffset + zeroOffset * (1.0F - zeroPassOffset), 1.0F - onePassOffset, 0.0F, 1.0F, 1.0F, oneOffset * (1.0F - zeroPassOffset)};
         case 40:
            return new float[]{0.0F, 0.0F, 0.0F, oneOffset * (1.0F - zeroPassOffset), onePassOffset, 1.0F - zeroPassOffset - zeroOffset * (1.0F - zeroPassOffset)};
         case 41:
            return new float[]{zeroPassOffset + zeroOffset * (1.0F - zeroPassOffset), 0.0F, 1.0F - oneOffset * (1.0F - zeroPassOffset), 1.0F, onePassOffset, 1.0F};
         case 42:
            return new float[]{0.0F, 0.0F, zeroPassOffset + zeroOffset * (1.0F - zeroPassOffset), oneOffset * (1.0F - zeroPassOffset), onePassOffset, 1.0F};
         case 43:
            return new float[]{zeroPassOffset + zeroOffset * (1.0F - zeroPassOffset), 0.0F, 0.0F, 1.0F, onePassOffset, oneOffset * (1.0F - zeroPassOffset)};
         case 44:
            return new float[]{zeroOffset * 0.5F, 1.0F - oneOffset * 0.5F, zeroOffset * 0.5F, 1.0F - zeroOffset * 0.5F, 1.0F, 1.0F - zeroOffset * 0.5F};
         case 45:
            return new float[]{zeroOffset * 0.5F, 0.0F, zeroOffset * 0.5F, 1.0F - zeroOffset * 0.5F, oneOffset * 0.5F, 1.0F - zeroOffset * 0.5F};
         default:
            boolean renderPrism = (float)(this.getNumPasses(slope) / precision) < 2.0F;
            switch (slope.slopeID) {
               case 61:
                  switch (pass) {
                     case 1:
                        return new float[]{0.0F, 0.0F, zeroOffset, 1.0F, oneOffset, 1.0F};
                     case 2:
                        if (renderPrism) {
                           return new float[]{zeroOffset * 0.5F, 0.0F, 0.0F, 1.0F - zeroOffset * 0.5F, oneOffset * 0.5F, 0.5F};
                        }

                        return null;
                     default:
                        return null;
                  }
               case 62:
                  switch (pass) {
                     case 1:
                        return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F - zeroOffset, oneOffset};
                     case 2:
                        if (renderPrism) {
                           return new float[]{zeroOffset * 0.5F, 0.0F, 0.5F, 1.0F - zeroOffset * 0.5F, oneOffset * 0.5F, 1.0F};
                        }

                        return null;
                     default:
                        return null;
                  }
               case 63:
                  switch (pass) {
                     case 1:
                        return new float[]{zeroOffset, 0.0F, 0.0F, 1.0F, oneOffset, 1.0F};
                     case 2:
                        if (renderPrism) {
                           return new float[]{0.0F, 0.0F, zeroOffset * 0.5F, 0.5F, oneOffset * 0.5F, 1.0F - zeroOffset * 0.5F};
                        }

                        return null;
                     default:
                        return null;
                  }
               case 64:
                  switch (pass) {
                     case 1:
                        return new float[]{0.0F, 0.0F, 0.0F, oneOffset, 1.0F - zeroOffset, 1.0F};
                     case 2:
                        if (renderPrism) {
                           return new float[]{0.5F, 0.0F, zeroOffset * 0.5F, 1.0F, oneOffset * 0.5F, 1.0F - zeroOffset * 0.5F};
                        }

                        return null;
                     default:
                        return null;
                  }
               default:
                  switch (pass) {
                     case 1:
                        if (!slope.equals(Slope.PRISM_4P_POS)) {
                           return this.genBounds(Slope.PRISM_POS, slice, precision, pass);
                        }

                        return null;
                     case 2:
                        if (slope.facings.contains(Direction.NORTH)) {
                           return new float[]{zeroOffset * 0.5F, 0.0F, 0.0F, 1.0F - zeroOffset * 0.5F, oneOffset * 0.5F, 0.5F};
                        }
                        break;
                     case 3:
                        if (slope.facings.contains(Direction.SOUTH)) {
                           return new float[]{zeroOffset * 0.5F, 0.0F, 0.5F, 1.0F - zeroOffset * 0.5F, oneOffset * 0.5F, 1.0F};
                        }
                        break;
                     case 4:
                        if (slope.facings.contains(Direction.WEST)) {
                           return new float[]{0.0F, 0.0F, zeroOffset * 0.5F, 0.5F, oneOffset * 0.5F, 1.0F - zeroOffset * 0.5F};
                        }
                        break;
                     case 5:
                        if (slope.facings.contains(Direction.EAST)) {
                           return new float[]{0.5F, 0.0F, zeroOffset * 0.5F, 1.0F, oneOffset * 0.5F, 1.0F - zeroOffset * 0.5F};
                        }
                  }
            }
      }

      return null;
   }
}

