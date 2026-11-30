package com.astryxion.carpentersblocks.util.slope;

import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class SlopeTransform {
   private static Slope getSlopeAt(Level world, BlockPos pos) {
      if (world.getBlockState(pos).getBlock() instanceof BlockCarpentersSlope) {
         BlockEntity te = world.getBlockEntity(pos);
         if (te instanceof TEBase) {
            return Slope.getSlope((TEBase)te);
         }
      }

      return null;
   }

   private static TEBase getTEAt(Level world, BlockPos pos) {
      if (world.getBlockState(pos).getBlock() instanceof BlockCarpentersSlope) {
         BlockEntity te = world.getBlockEntity(pos);
         if (te instanceof TEBase) {
            return (TEBase)te;
         }
      }

      return null;
   }

   public static int transformWedge(Level world, int slopeID, BlockPos pos) {
      Slope slope_XN = getSlopeAt(world, pos.west());
      Slope slope_XP = getSlopeAt(world, pos.east());
      Slope slope_YN = getSlopeAt(world, pos.below());
      Slope slope_YP = getSlopeAt(world, pos.above());
      Slope slope_ZN = getSlopeAt(world, pos.north());
      Slope slope_ZP = getSlopeAt(world, pos.south());
      int face_bias = slope_YP != null && slope_YP.getFace(Direction.DOWN).equals(Slope.Face.WEDGE) ? slope_YP.getFaceBias(Direction.DOWN) : (slope_YN != null && slope_YN.getFace(Direction.UP).equals(Slope.Face.WEDGE) ? slope_YN.getFaceBias(Direction.UP) : 0);
      switch (face_bias) {
         case 1:
            return 0;
         case 2:
            return 2;
         case 3:
            return 3;
         case 4:
            return 1;
         default:
            Slope slope = Slope.getSlopeById(slopeID);
            Slope.Type primary_type = slope.getPrimaryType();
            if (primary_type.equals(Slope.Type.WEDGE)) {
               if (slope_ZN != null) {
                  if (slope_XN != null) {
                     if (slope_ZN.facings.contains(Direction.WEST) && slope_XN.facings.contains(Direction.NORTH)) {
                        return slope_XN.isPositive && slope_ZN.isPositive ? 17 : 13;
                     }

                     if (slope_ZN.facings.contains(Direction.EAST) && slope_XN.facings.contains(Direction.SOUTH)) {
                        return slope_XN.isPositive && slope_ZN.isPositive ? 24 : 20;
                     }
                  }

                  if (slope_XP != null) {
                     if (slope_ZN.facings.contains(Direction.EAST) && slope_XP.facings.contains(Direction.NORTH)) {
                        return slope_XP.isPositive && slope_ZN.isPositive ? 18 : 14;
                     }

                     if (slope_ZN.facings.contains(Direction.WEST) && slope_XP.facings.contains(Direction.SOUTH)) {
                        return slope_XP.isPositive && slope_ZN.isPositive ? 27 : 23;
                     }
                  }
               }

               if (slope_ZP != null) {
                  if (slope_XN != null) {
                     if (slope_ZP.facings.contains(Direction.WEST) && slope_XN.facings.contains(Direction.SOUTH)) {
                        return slope_XN.isPositive && slope_ZP.isPositive ? 19 : 15;
                     }

                     if (slope_ZP.facings.contains(Direction.EAST) && slope_XN.facings.contains(Direction.NORTH)) {
                        return slope_XN.isPositive && slope_ZP.isPositive ? 26 : 22;
                     }
                  }

                  if (slope_XP != null) {
                     if (slope_ZP.facings.contains(Direction.EAST) && slope_XP.facings.contains(Direction.SOUTH)) {
                        return slope_XP.isPositive && slope_ZP.isPositive ? 16 : 12;
                     }

                     if (slope_ZP.facings.contains(Direction.WEST) && slope_XP.facings.contains(Direction.NORTH)) {
                        return slope_XP.isPositive && slope_ZP.isPositive ? 25 : 21;
                     }
                  }
               }

               if (slope_XN != null) {
                  if (slope.facings.contains(Direction.WEST)) {
                     if (slope_XN.facings.contains(Direction.SOUTH) && !slope_XN.facings.contains(Direction.EAST)) {
                        return slope_XN.isPositive ? 19 : 15;
                     }

                     if (slope_XN.facings.contains(Direction.NORTH) && !slope_XN.facings.contains(Direction.EAST)) {
                        return slope_XN.isPositive ? 17 : 13;
                     }
                  }

                  if (slope.facings.contains(Direction.EAST)) {
                     if (slope_XN.facings.contains(Direction.SOUTH) && !slope_XN.facings.contains(Direction.EAST)) {
                        return slope_XN.isPositive ? 24 : 20;
                     }

                     if (slope_XN.facings.contains(Direction.NORTH) && !slope_XN.facings.contains(Direction.EAST)) {
                        return slope_XN.isPositive ? 26 : 22;
                     }
                  }
               }

               if (slope_XP != null) {
                  if (slope.facings.contains(Direction.WEST)) {
                     if (slope_XP.facings.contains(Direction.SOUTH) && !slope_XP.facings.contains(Direction.WEST)) {
                        return slope_XP.isPositive ? 27 : 23;
                     }

                     if (slope_XP.facings.contains(Direction.NORTH) && !slope_XP.facings.contains(Direction.WEST)) {
                        return slope_XP.isPositive ? 25 : 21;
                     }
                  }

                  if (slope.facings.contains(Direction.EAST)) {
                     if (slope_XP.facings.contains(Direction.SOUTH) && !slope_XP.facings.contains(Direction.WEST)) {
                        return slope_XP.isPositive ? 16 : 12;
                     }

                     if (slope_XP.facings.contains(Direction.NORTH) && !slope_XP.facings.contains(Direction.WEST)) {
                        return slope_XP.isPositive ? 18 : 14;
                     }
                  }
               }

               if (slope_ZN != null) {
                  if (slope.facings.contains(Direction.NORTH)) {
                     if (slope_ZN.facings.contains(Direction.EAST) && !slope_ZN.facings.contains(Direction.SOUTH)) {
                        return slope_ZN.isPositive ? 18 : 14;
                     }

                     if (slope_ZN.facings.contains(Direction.WEST) && !slope_ZN.facings.contains(Direction.SOUTH)) {
                        return slope_ZN.isPositive ? 17 : 13;
                     }
                  }

                  if (slope.facings.contains(Direction.SOUTH)) {
                     if (slope_ZN.facings.contains(Direction.EAST) && !slope_ZN.facings.contains(Direction.SOUTH)) {
                        return slope_ZN.isPositive ? 24 : 20;
                     }

                     if (slope_ZN.facings.contains(Direction.WEST) && !slope_ZN.facings.contains(Direction.SOUTH)) {
                        return slope_ZN.isPositive ? 27 : 23;
                     }
                  }
               }

               if (slope_ZP != null) {
                  if (slope.facings.contains(Direction.NORTH)) {
                     if (slope_ZP.facings.contains(Direction.EAST) && !slope_ZP.facings.contains(Direction.NORTH)) {
                        return slope_ZP.isPositive ? 26 : 22;
                     }

                     if (slope_ZP.facings.contains(Direction.WEST) && !slope_ZP.facings.contains(Direction.NORTH)) {
                        return slope_ZP.isPositive ? 25 : 21;
                     }
                  }

                  if (slope.facings.contains(Direction.SOUTH)) {
                     if (slope_ZP.facings.contains(Direction.EAST) && !slope_ZP.facings.contains(Direction.NORTH)) {
                        return slope_ZP.isPositive ? 16 : 12;
                     }

                     if (slope_ZP.facings.contains(Direction.WEST) && !slope_ZP.facings.contains(Direction.NORTH)) {
                        return slope_ZP.isPositive ? 19 : 15;
                     }
                  }
               }
            }

            return slopeID;
      }
   }

   public static int transformWedge(Level world, int slopeID, int x, int y, int z) {
      return transformWedge(world, slopeID, new BlockPos(x, y, z));
   }

   public static void transformAdjacentWedges(Level world, int slopeID, BlockPos pos) {
      Slope slope_XN = getSlopeAt(world, pos.west());
      Slope slope_XP = getSlopeAt(world, pos.east());
      Slope slope_ZN = getSlopeAt(world, pos.north());
      Slope slope_ZP = getSlopeAt(world, pos.south());
      Slope slope = Slope.getSlopeById(slopeID);
      Slope.Type primary_type = slope.getPrimaryType();
      if (primary_type.equals(Slope.Type.WEDGE)) {
         TEBase TE_XN = getTEAt(world, pos.west());
         TEBase TE_XP = getTEAt(world, pos.east());
         TEBase TE_ZN = getTEAt(world, pos.north());
         TEBase TE_ZP = getTEAt(world, pos.south());
         if (slope.facings.contains(Direction.WEST)) {
            if (slope_ZN != null && primary_type.equals(slope_ZN.getPrimaryType()) && slope.isPositive == slope_ZN.isPositive && TE_ZN != null) {
               if (slope_ZN.facings.contains(Direction.NORTH)) {
                  TE_ZN.setData(slope.isPositive ? 25 : 21);
               }

               if (slope_ZN.facings.contains(Direction.SOUTH)) {
                  TE_ZN.setData(slope.isPositive ? 19 : 15);
               }
            }

            if (slope_ZP != null && primary_type.equals(slope_ZP.getPrimaryType()) && slope.isPositive == slope_ZP.isPositive && TE_ZP != null) {
               if (slope_ZP.facings.contains(Direction.SOUTH)) {
                  TE_ZP.setData(slope.isPositive ? 27 : 23);
               }

               if (slope_ZP.facings.contains(Direction.NORTH)) {
                  TE_ZP.setData(slope.isPositive ? 17 : 13);
               }
            }
         }

         if (slope.facings.contains(Direction.EAST)) {
            if (slope_ZN != null && primary_type.equals(slope_ZN.getPrimaryType()) && slope.isPositive == slope_ZN.isPositive && TE_ZN != null) {
               if (slope_ZN.facings.contains(Direction.NORTH)) {
                  TE_ZN.setData(slope.isPositive ? 26 : 22);
               }

               if (slope_ZN.facings.contains(Direction.SOUTH)) {
                  TE_ZN.setData(slope.isPositive ? 16 : 12);
               }
            }

            if (slope_ZP != null && primary_type.equals(slope_ZP.getPrimaryType()) && slope.isPositive == slope_ZP.isPositive && TE_ZP != null) {
               if (slope_ZP.facings.contains(Direction.SOUTH)) {
                  TE_ZP.setData(slope.isPositive ? 24 : 20);
               }

               if (slope_ZP.facings.contains(Direction.NORTH)) {
                  TE_ZP.setData(slope.isPositive ? 18 : 14);
               }
            }
         }

         if (slope.facings.contains(Direction.NORTH)) {
            if (slope_XN != null && primary_type.equals(slope_XN.getPrimaryType()) && slope.isPositive == slope_XN.isPositive && TE_XN != null) {
               if (slope_XN.facings.contains(Direction.WEST)) {
                  TE_XN.setData(slope.isPositive ? 25 : 21);
               }

               if (slope_XN.facings.contains(Direction.EAST)) {
                  TE_XN.setData(slope.isPositive ? 18 : 14);
               }
            }

            if (slope_XP != null && primary_type.equals(slope_XP.getPrimaryType()) && slope.isPositive == slope_XP.isPositive && TE_XP != null) {
               if (slope_XP.facings.contains(Direction.EAST)) {
                  TE_XP.setData(slope.isPositive ? 26 : 22);
               }

               if (slope_XP.facings.contains(Direction.WEST)) {
                  TE_XP.setData(slope.isPositive ? 17 : 13);
               }
            }
         }

         if (slope.facings.contains(Direction.SOUTH)) {
            if (slope_XN != null && primary_type.equals(slope_XN.getPrimaryType()) && slope.isPositive == slope_XN.isPositive && TE_XN != null) {
               if (slope_XN.facings.contains(Direction.WEST)) {
                  TE_XN.setData(slope.isPositive ? 27 : 23);
               }

               if (slope_XN.facings.contains(Direction.EAST)) {
                  TE_XN.setData(slope.isPositive ? 16 : 12);
               }
            }

            if (slope_XP != null && primary_type.equals(slope_XP.getPrimaryType()) && slope.isPositive == slope_XP.isPositive && TE_XP != null) {
               if (slope_XP.facings.contains(Direction.EAST)) {
                  TE_XP.setData(slope.isPositive ? 24 : 20);
               }

               if (slope_XP.facings.contains(Direction.WEST)) {
                  TE_XP.setData(slope.isPositive ? 19 : 15);
               }
            }
         }
      }

   }

   public static void transformAdjacentWedges(Level world, int slopeID, int x, int y, int z) {
      transformAdjacentWedges(world, slopeID, new BlockPos(x, y, z));
   }

   public static void transformAdjacentPrisms(Level world, BlockPos pos) {
      Slope slope_XN = getSlopeAt(world, pos.west());
      Slope slope_XP = getSlopeAt(world, pos.east());
      Slope slope_ZN = getSlopeAt(world, pos.north());
      Slope slope_ZP = getSlopeAt(world, pos.south());
      if (slope_XN != null && slope_XN.getPrimaryType().equals(Slope.Type.PRISM)) {
         TEBase te = getTEAt(world, pos.west());
         if (te != null) {
            te.setData(transformPrism(world, slope_XN.slopeID, pos.west()));
         }
      }

      if (slope_XP != null && slope_XP.getPrimaryType().equals(Slope.Type.PRISM)) {
         TEBase te = getTEAt(world, pos.east());
         if (te != null) {
            te.setData(transformPrism(world, slope_XP.slopeID, pos.east()));
         }
      }

      if (slope_ZN != null && slope_ZN.getPrimaryType().equals(Slope.Type.PRISM)) {
         TEBase te = getTEAt(world, pos.north());
         if (te != null) {
            te.setData(transformPrism(world, slope_ZN.slopeID, pos.north()));
         }
      }

      if (slope_ZP != null && slope_ZP.getPrimaryType().equals(Slope.Type.PRISM)) {
         TEBase te = getTEAt(world, pos.south());
         if (te != null) {
            te.setData(transformPrism(world, slope_ZP.slopeID, pos.south()));
         }
      }

   }

   public static void transformAdjacentPrisms(Level world, int x, int y, int z) {
      transformAdjacentPrisms(world, new BlockPos(x, y, z));
   }

   public static int transformPrism(Level world, int slopeID, BlockPos pos) {
      Slope slope_XN = getSlopeAt(world, pos.west());
      Slope slope_XP = getSlopeAt(world, pos.east());
      Slope slope_ZN = getSlopeAt(world, pos.north());
      Slope slope_ZP = getSlopeAt(world, pos.south());
      boolean prism_XN = slope_XN != null && (slope_XN.getPrimaryType().equals(Slope.Type.PRISM) || slope_XN.getPrimaryType().equals(Slope.Type.PRISM_WEDGE) && slope_XN.facings.contains(Direction.EAST));
      boolean prism_XP = slope_XP != null && (slope_XP.getPrimaryType().equals(Slope.Type.PRISM) || slope_XP.getPrimaryType().equals(Slope.Type.PRISM_WEDGE) && slope_XP.facings.contains(Direction.WEST));
      boolean prism_ZN = slope_ZN != null && (slope_ZN.getPrimaryType().equals(Slope.Type.PRISM) || slope_ZN.getPrimaryType().equals(Slope.Type.PRISM_WEDGE) && slope_ZN.facings.contains(Direction.SOUTH));
      boolean prism_ZP = slope_ZP != null && (slope_ZP.getPrimaryType().equals(Slope.Type.PRISM) || slope_ZP.getPrimaryType().equals(Slope.Type.PRISM_WEDGE) && slope_ZP.facings.contains(Direction.NORTH));
      int prism_set = 0;
      if (prism_XN) {
         prism_set |= 256;
      }

      if (prism_XP) {
         prism_set |= 4096;
      }

      if (prism_ZN) {
         prism_set |= 1;
      }

      if (prism_ZP) {
         prism_set |= 16;
      }

      switch (prism_set) {
         case 1:
            return 46;
         case 16:
            return 47;
         case 17:
            return 50;
         case 256:
            return 48;
         case 257:
            return 53;
         case 272:
            return 55;
         case 273:
            return 58;
         case 4096:
            return 49;
         case 4097:
            return 54;
         case 4112:
            return 52;
         case 4113:
            return 59;
         case 4352:
            return 51;
         case 4353:
            return 56;
         case 4368:
            return 57;
         case 4369:
            return 60;
         default:
            return slopeID;
      }
   }

   public static int transformPrism(Level world, int slopeID, int x, int y, int z) {
      return transformPrism(world, slopeID, new BlockPos(x, y, z));
   }
}

