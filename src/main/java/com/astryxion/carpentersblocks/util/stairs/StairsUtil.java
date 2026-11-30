package com.astryxion.carpentersblocks.util.stairs;

import com.astryxion.carpentersblocks.data.Stairs;

public class StairsUtil {
   public float[] genBounds(int box, Stairs stairs) {
      ++box;
      switch (stairs.stairsID) {
         case 0:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 1:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 2:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 3:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 4:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 5:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.0F, 0.5F, 0.5F, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 6:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.5F, 0.0F, 0.5F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 7:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 8:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 0.5F};
               default:
                  return null;
            }
         case 9:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 0.5F, 1.0F};
               default:
                  return null;
            }
         case 10:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 0.5F, 1.0F};
               default:
                  return null;
            }
         case 11:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F};
               default:
                  return null;
            }
         case 12:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.5F, 0.5F, 0.5F, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 13:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 3:
                  return new float[]{0.0F, 0.5F, 0.0F, 0.5F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 14:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 0.5F};
               case 3:
                  return new float[]{0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 15:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.5F, 0.5F, 0.5F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 16:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 0.5F, 1.0F};
               default:
                  return null;
            }
         case 17:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 0.5F, 0.5F};
               default:
                  return null;
            }
         case 18:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 0.5F};
               case 3:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 0.5F, 0.5F};
               default:
                  return null;
            }
         case 19:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 0.5F, 1.0F};
               default:
                  return null;
            }
         case 20:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 3:
                  return new float[]{0.0F, 0.5F, 0.5F, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 21:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.5F, 0.5F, 0.5F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 22:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.5F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 0.5F};
               default:
                  return null;
            }
         case 23:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.0F, 0.5F, 0.0F, 0.5F, 1.0F, 0.5F};
               case 3:
                  return new float[]{0.0F, 0.5F, 0.5F, 1.0F, 1.0F, 1.0F};
               default:
                  return null;
            }
         case 24:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 0.5F, 0.5F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 0.5F, 1.0F};
               default:
                  return null;
            }
         case 25:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 0.5F, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 0.5F};
               default:
                  return null;
            }
         case 26:
            switch (box) {
               case 1:
                  return new float[]{0.0F, 0.0F, 0.5F, 0.5F, 1.0F, 1.0F};
               case 2:
                  return new float[]{0.5F, 0.0F, 0.5F, 1.0F, 0.5F, 1.0F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 0.5F};
               default:
                  return null;
            }
         case 27:
            switch (box) {
               case 1:
                  return new float[]{0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F};
               case 2:
                  return new float[]{0.0F, 0.0F, 0.0F, 0.5F, 0.5F, 0.5F};
               case 3:
                  return new float[]{0.0F, 0.0F, 0.5F, 1.0F, 0.5F, 1.0F};
            }
      }

      return null;
   }

   public boolean clipSideCoverBounds(double[] bounds, int data, int box, int side) {
      ++box;
      switch (data) {
         case 0:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[2] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 1:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[5] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 2:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[5] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 3:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[2] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 4:
            switch (box) {
               case 1:
                  if (side == 2) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 3) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 5:
            switch (box) {
               case 1:
                  if (side == 3) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 2) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 6:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 7:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 8:
            switch (box) {
               case 1:
                  if (side == 2) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 3) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 9:
            switch (box) {
               case 1:
                  if (side == 3) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 2) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 10:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 11:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 12:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[2] += (double)0.5F;
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 3) {
                     bounds[4] -= (double)0.5F;
                  } else if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 13:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[5] -= (double)0.5F;
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 2) {
                     bounds[4] -= (double)0.5F;
                  } else if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 14:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[5] -= (double)0.5F;
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 2) {
                     bounds[4] -= (double)0.5F;
                  } else if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 15:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[2] += (double)0.5F;
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 3) {
                     bounds[4] -= (double)0.5F;
                  } else if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 16:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[2] += (double)0.5F;
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 3) {
                     bounds[1] += (double)0.5F;
                  } else if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 17:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[5] -= (double)0.5F;
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 2) {
                     bounds[1] += (double)0.5F;
                  } else if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 18:
            switch (box) {
               case 1:
                  if (side == 5) {
                     bounds[5] -= (double)0.5F;
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 2) {
                     bounds[1] += (double)0.5F;
                  } else if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 19:
            switch (box) {
               case 1:
                  if (side == 4) {
                     bounds[2] += (double)0.5F;
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 3) {
                     bounds[1] += (double)0.5F;
                  } else if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 20:
            switch (box) {
               case 1:
                  if (side == 3 || side == 5) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 21:
            switch (box) {
               case 1:
                  if (side == 2 || side == 4) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 22:
            switch (box) {
               case 1:
                  if (side == 2 || side == 5) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 23:
            switch (box) {
               case 1:
                  if (side == 3 || side == 4) {
                     bounds[4] -= (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 24:
            switch (box) {
               case 1:
                  if (side == 3 || side == 5) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 2 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 25:
            switch (box) {
               case 1:
                  if (side == 2 || side == 4) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 5) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 4) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 26:
            switch (box) {
               case 1:
                  if (side == 2 || side == 5) {
                     bounds[1] += (double)0.5F;
                  }

                  return true;
               case 2:
                  if (side == 4) {
                     return false;
                  }

                  return true;
               case 3:
                  if (side == 3 || side == 5) {
                     return false;
                  }

                  return true;
               default:
                  return true;
            }
         case 27:
            switch (box) {
               case 1:
                  if (side == 3 || side == 4) {
                     bounds[1] += (double)0.5F;
                  }
                  break;
               case 2:
                  if (side == 5) {
                     return false;
                  }
                  break;
               case 3:
                  if (side == 2 || side == 4) {
                     return false;
                  }
            }
      }

      return true;
   }
}

