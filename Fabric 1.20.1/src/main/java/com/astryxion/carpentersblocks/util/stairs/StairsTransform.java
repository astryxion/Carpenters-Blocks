package com.astryxion.carpentersblocks.util.stairs;

import com.astryxion.carpentersblocks.block.BlockCarpentersStairs;
import com.astryxion.carpentersblocks.data.Stairs;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class StairsTransform {
   private static Stairs getStairsAt(Level world, BlockPos pos) {
      if (world.getBlockState(pos).getBlock() instanceof BlockCarpentersStairs) {
         BlockEntity te = world.getBlockEntity(pos);
         if (te instanceof TEBase) {
            int data = ((TEBase)te).getData();
            if (data >= 0 && data < Stairs.stairsList.length) {
               return Stairs.stairsList[data];
            }
         }
      }

      return null;
   }

   public static int transformStairs(TEBase te, int stairsID, BlockPos pos) {
      Level world = te.getLevel();
      Stairs stairs_XN = getStairsAt(world, pos.west());
      Stairs stairs_XP = getStairsAt(world, pos.east());
      Stairs stairs_YN = getStairsAt(world, pos.below());
      Stairs stairs_YP = getStairsAt(world, pos.above());
      Stairs stairs_ZN = getStairsAt(world, pos.north());
      Stairs stairs_ZP = getStairsAt(world, pos.south());
      if (stairs_YN != null && stairs_YN.stairsType.equals(Stairs.Type.NORMAL_SIDE)) {
         return stairs_YN.stairsID;
      } else if (stairs_YP != null && stairs_YP.stairsType.equals(Stairs.Type.NORMAL_SIDE)) {
         return stairs_YP.stairsID;
      } else {
         Stairs stairs = Stairs.stairsList[stairsID];
         if (stairs_ZN != null) {
            if (stairs_XN != null) {
               if (stairs_ZN.facings.contains(Direction.WEST) && stairs_XN.facings.contains(Direction.NORTH)) {
                  return stairs_XN.isPositive && stairs_ZN.isPositive ? 17 : 13;
               }

               if (stairs_ZN.facings.contains(Direction.EAST) && stairs_XN.facings.contains(Direction.SOUTH)) {
                  return stairs_XN.isPositive && stairs_ZN.isPositive ? 24 : 20;
               }
            }

            if (stairs_XP != null) {
               if (stairs_ZN.facings.contains(Direction.EAST) && stairs_XP.facings.contains(Direction.NORTH)) {
                  return stairs_XP.isPositive && stairs_ZN.isPositive ? 18 : 14;
               }

               if (stairs_ZN.facings.contains(Direction.WEST) && stairs_XP.facings.contains(Direction.SOUTH)) {
                  return stairs_XP.isPositive && stairs_ZN.isPositive ? 27 : 23;
               }
            }
         }

         if (stairs_ZP != null) {
            if (stairs_XN != null) {
               if (stairs_ZP.facings.contains(Direction.WEST) && stairs_XN.facings.contains(Direction.SOUTH)) {
                  return stairs_XN.isPositive && stairs_ZP.isPositive ? 19 : 15;
               }

               if (stairs_ZP.facings.contains(Direction.EAST) && stairs_XN.facings.contains(Direction.NORTH)) {
                  return stairs_XN.isPositive && stairs_ZP.isPositive ? 26 : 22;
               }
            }

            if (stairs_XP != null) {
               if (stairs_ZP.facings.contains(Direction.EAST) && stairs_XP.facings.contains(Direction.SOUTH)) {
                  return stairs_XP.isPositive && stairs_ZP.isPositive ? 16 : 12;
               }

               if (stairs_ZP.facings.contains(Direction.WEST) && stairs_XP.facings.contains(Direction.NORTH)) {
                  return stairs_XP.isPositive && stairs_ZP.isPositive ? 25 : 21;
               }
            }
         }

         if (stairs_XN != null) {
            if (stairs.facings.contains(Direction.WEST)) {
               if (stairs_XN.facings.contains(Direction.SOUTH) && !stairs_XN.facings.contains(Direction.EAST)) {
                  return stairs_XN.isPositive ? 19 : 15;
               }

               if (stairs_XN.facings.contains(Direction.NORTH) && !stairs_XN.facings.contains(Direction.EAST)) {
                  return stairs_XN.isPositive ? 17 : 13;
               }
            }

            if (stairs.facings.contains(Direction.EAST)) {
               if (stairs_XN.facings.contains(Direction.SOUTH) && !stairs_XN.facings.contains(Direction.EAST)) {
                  return stairs_XN.isPositive ? 24 : 20;
               }

               if (stairs_XN.facings.contains(Direction.NORTH) && !stairs_XN.facings.contains(Direction.EAST)) {
                  return stairs_XN.isPositive ? 26 : 22;
               }
            }
         }

         if (stairs_XP != null) {
            if (stairs.facings.contains(Direction.WEST)) {
               if (stairs_XP.facings.contains(Direction.SOUTH) && !stairs_XP.facings.contains(Direction.WEST)) {
                  return stairs_XP.isPositive ? 27 : 23;
               }

               if (stairs_XP.facings.contains(Direction.NORTH) && !stairs_XP.facings.contains(Direction.WEST)) {
                  return stairs_XP.isPositive ? 25 : 21;
               }
            }

            if (stairs.facings.contains(Direction.EAST)) {
               if (stairs_XP.facings.contains(Direction.SOUTH) && !stairs_XP.facings.contains(Direction.WEST)) {
                  return stairs_XP.isPositive ? 16 : 12;
               }

               if (stairs_XP.facings.contains(Direction.NORTH) && !stairs_XP.facings.contains(Direction.WEST)) {
                  return stairs_XP.isPositive ? 18 : 14;
               }
            }
         }

         if (stairs_ZN != null) {
            if (stairs.facings.contains(Direction.NORTH)) {
               if (stairs_ZN.facings.contains(Direction.EAST) && !stairs_ZN.facings.contains(Direction.SOUTH)) {
                  return stairs_ZN.isPositive ? 18 : 14;
               }

               if (stairs_ZN.facings.contains(Direction.WEST) && !stairs_ZN.facings.contains(Direction.SOUTH)) {
                  return stairs_ZN.isPositive ? 17 : 13;
               }
            }

            if (stairs.facings.contains(Direction.SOUTH)) {
               if (stairs_ZN.facings.contains(Direction.EAST) && !stairs_ZN.facings.contains(Direction.SOUTH)) {
                  return stairs_ZN.isPositive ? 24 : 20;
               }

               if (stairs_ZN.facings.contains(Direction.WEST) && !stairs_ZN.facings.contains(Direction.SOUTH)) {
                  return stairs_ZN.isPositive ? 27 : 23;
               }
            }
         }

         if (stairs_ZP != null) {
            if (stairs.facings.contains(Direction.NORTH)) {
               if (stairs_ZP.facings.contains(Direction.EAST) && !stairs_ZP.facings.contains(Direction.NORTH)) {
                  return stairs_ZP.isPositive ? 26 : 22;
               }

               if (stairs_ZP.facings.contains(Direction.WEST) && !stairs_ZP.facings.contains(Direction.NORTH)) {
                  return stairs_ZP.isPositive ? 25 : 21;
               }
            }

            if (stairs.facings.contains(Direction.SOUTH)) {
               if (stairs_ZP.facings.contains(Direction.EAST) && !stairs_ZP.facings.contains(Direction.NORTH)) {
                  return stairs_ZP.isPositive ? 16 : 12;
               }

               if (stairs_ZP.facings.contains(Direction.WEST) && !stairs_ZP.facings.contains(Direction.NORTH)) {
                  return stairs_ZP.isPositive ? 19 : 15;
               }
            }
         }

         return stairsID;
      }
   }

   public static void transformAdjacentStairs(Level world, int stairsID, BlockPos pos) {
      Stairs stairs = Stairs.stairsList[stairsID];
      BlockPos pos_XN = pos.west();
      BlockPos pos_XP = pos.east();
      BlockPos pos_ZN = pos.north();
      BlockPos pos_ZP = pos.south();
      Stairs stairs_XN = getStairsAt(world, pos_XN);
      Stairs stairs_XP = getStairsAt(world, pos_XP);
      Stairs stairs_ZN = getStairsAt(world, pos_ZN);
      Stairs stairs_ZP = getStairsAt(world, pos_ZP);
      TEBase te_XN = stairs_XN != null ? (TEBase)world.getBlockEntity(pos_XN) : null;
      TEBase te_XP = stairs_XP != null ? (TEBase)world.getBlockEntity(pos_XP) : null;
      TEBase te_ZN = stairs_ZN != null ? (TEBase)world.getBlockEntity(pos_ZN) : null;
      TEBase te_ZP = stairs_ZP != null ? (TEBase)world.getBlockEntity(pos_ZP) : null;
      if (stairs.facings.contains(Direction.WEST)) {
         if (stairs_ZN != null && stairs.isPositive == stairs_ZN.isPositive && te_ZN != null) {
            if (stairs_ZN.facings.contains(Direction.NORTH)) {
               te_ZN.setData(stairs.isPositive ? 25 : 21);
            } else if (stairs_ZN.facings.contains(Direction.SOUTH)) {
               te_ZN.setData(stairs.isPositive ? 19 : 15);
            }
         }

         if (stairs_ZP != null && stairs.isPositive == stairs_ZP.isPositive && te_ZP != null) {
            if (stairs_ZP.facings.contains(Direction.SOUTH)) {
               te_ZP.setData(stairs.isPositive ? 27 : 23);
            } else if (stairs_ZP.facings.contains(Direction.NORTH)) {
               te_ZP.setData(stairs.isPositive ? 17 : 13);
            }
         }
      }

      if (stairs.facings.contains(Direction.EAST)) {
         if (stairs_ZN != null && stairs.isPositive == stairs_ZN.isPositive && te_ZN != null) {
            if (stairs_ZN.facings.contains(Direction.NORTH)) {
               te_ZN.setData(stairs.isPositive ? 26 : 22);
            } else if (stairs_ZN.facings.contains(Direction.SOUTH)) {
               te_ZN.setData(stairs.isPositive ? 16 : 12);
            }
         }

         if (stairs_ZP != null && stairs.isPositive == stairs_ZP.isPositive && te_ZP != null) {
            if (stairs_ZP.facings.contains(Direction.SOUTH)) {
               te_ZP.setData(stairs.isPositive ? 24 : 20);
            } else if (stairs_ZP.facings.contains(Direction.NORTH)) {
               te_ZP.setData(stairs.isPositive ? 18 : 14);
            }
         }
      }

      if (stairs.facings.contains(Direction.NORTH)) {
         if (stairs_XN != null && stairs.isPositive == stairs_XN.isPositive && te_XN != null) {
            if (stairs_XN.facings.contains(Direction.WEST)) {
               te_XN.setData(stairs.isPositive ? 25 : 21);
            } else if (stairs_XN.facings.contains(Direction.EAST)) {
               te_XN.setData(stairs.isPositive ? 18 : 14);
            }
         }

         if (stairs_XP != null && stairs.isPositive == stairs_XP.isPositive && te_XP != null) {
            if (stairs_XP.facings.contains(Direction.EAST)) {
               te_XP.setData(stairs.isPositive ? 26 : 22);
            } else if (stairs_XP.facings.contains(Direction.WEST)) {
               te_XP.setData(stairs.isPositive ? 17 : 13);
            }
         }
      }

      if (stairs.facings.contains(Direction.SOUTH)) {
         if (stairs_XN != null && stairs.isPositive == stairs_XN.isPositive && te_XN != null) {
            if (stairs_XN.facings.contains(Direction.WEST)) {
               te_XN.setData(stairs.isPositive ? 27 : 23);
            } else if (stairs_XN.facings.contains(Direction.EAST)) {
               te_XN.setData(stairs.isPositive ? 16 : 12);
            }
         }

         if (stairs_XP != null && stairs.isPositive == stairs_XP.isPositive && te_XP != null) {
            if (stairs_XP.facings.contains(Direction.EAST)) {
               te_XP.setData(stairs.isPositive ? 24 : 20);
            } else if (stairs_XP.facings.contains(Direction.WEST)) {
               te_XP.setData(stairs.isPositive ? 19 : 15);
            }
         }
      }

   }
}

