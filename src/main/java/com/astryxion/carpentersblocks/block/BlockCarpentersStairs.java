package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Stairs;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import com.astryxion.carpentersblocks.util.stairs.StairsTransform;
import com.astryxion.carpentersblocks.util.stairs.StairsUtil;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersStairs extends BlockCoverable {
   private final StairsUtil stairsUtil = new StairsUtil();

   public BlockCarpentersStairs(MapColor material) {
      super(material);
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int stairsID = te.getData();
      if (stairsID < 0 || stairsID >= Stairs.stairsList.length) {
         stairsID = 0;
      }

      Stairs stairs = Stairs.stairsList[stairsID];
      switch (stairs.stairsType) {
         case NORMAL_SIDE:
            ++stairsID;
            if (stairsID > 3) {
               stairsID = 0;
            }
            break;
         case NORMAL:
            if (stairs.isPositive) {
               ++stairsID;
               if (stairsID > 11) {
                  stairsID = 8;
               }
            } else {
               ++stairsID;
               if (stairsID > 7) {
                  stairsID = 4;
               }
            }
            break;
         case NORMAL_INT:
            if (stairs.isPositive) {
               ++stairsID;
               if (stairsID > 19) {
                  stairsID = 16;
               }
            } else {
               ++stairsID;
               if (stairsID > 15) {
                  stairsID = 12;
               }
            }
            break;
         case NORMAL_EXT:
            if (stairs.isPositive) {
               ++stairsID;
               if (stairsID > 27) {
                  stairsID = 24;
               }
            } else {
               ++stairsID;
               if (stairsID > 23) {
                  stairsID = 20;
               }
            }
      }

      te.setData(stairsID);
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int stairsID = te.getData();
      if (stairsID < 0 || stairsID >= Stairs.stairsList.length) {
         stairsID = 0;
      }

      Stairs stairs = Stairs.stairsList[stairsID];
      switch (stairs.stairsType) {
         case NORMAL_SIDE:
            stairsID += 8;
            break;
         case NORMAL:
            if (stairs.isPositive) {
               stairsID -= 4;
            } else {
               stairsID += 12;
            }
            break;
         case NORMAL_INT:
            if (stairs.isPositive) {
               stairsID -= 4;
            } else {
               stairsID += 12;
            }
            break;
         case NORMAL_EXT:
            if (stairs.isPositive) {
               stairsID -= 4;
            } else {
               stairsID = 0;
            }
      }

      te.setData(stairsID);
      return true;
   }

   public BlockState getStateForPlacement(Level worldIn, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer, InteractionHand hand) {
      EventHandler.eventFace = facing.get3DDataValue();
      EventHandler.hitX = hitX;
      EventHandler.hitY = hitY;
      EventHandler.hitZ = hitZ;
      return super.getStateForPlacement(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase te = BlockProperties.getBlockEntity(this, world, pos);
      if (te != null) {
         int facing = Mth.floor((double)(placer.getYRot() * 4.0F / 360.0F) + (double)0.5F) & 3;
         boolean isUpsideDown = EventHandler.eventFace == 0 || EventHandler.eventFace > 1 && EventHandler.hitY > 0.5F;
         int stairsID;
         switch (facing) {
            case 0:
               stairsID = isUpsideDown ? 4 : 8;
               break;
            case 1:
               stairsID = isUpsideDown ? 7 : 11;
               break;
            case 2:
               stairsID = isUpsideDown ? 5 : 9;
               break;
            case 3:
            default:
               stairsID = isUpsideDown ? 6 : 10;
         }

         te.setData(stairsID);
         if (!placer.isShiftKeyDown()) {
            stairsID = StairsTransform.transformStairs(te, stairsID, pos);
            te.setData(stairsID);
            StairsTransform.transformAdjacentStairs(world, stairsID, pos);
         }
      }

   }

   public void addCollisionBoxToList(BlockState state, Level world, BlockPos pos, AABB entityBox, List<AABB> collidingBoxes, @Nullable Entity entity, boolean isActualState) {
      TEBase te = BlockProperties.getBlockEntity(this, world, pos);
      if (te != null) {
         int data = te.getData();
         if (data >= 0 && data < Stairs.stairsList.length) {
            Stairs stairs = Stairs.stairsList[data];

            for(int box = 0; box < 3; ++box) {
               float[] bounds = this.stairsUtil.genBounds(box, stairs);
               if (bounds != null) {
                  AABB aabb = new AABB((double)((float)pos.getX() + bounds[0]), (double)((float)pos.getY() + bounds[1]), (double)((float)pos.getZ() + bounds[2]), (double)((float)pos.getX() + bounds[3]), (double)((float)pos.getY() + bounds[4]), (double)((float)pos.getZ() + bounds[5]));
                  if (entityBox.intersects(aabb)) {
                     collidingBoxes.add(aabb);
                  }
               }
            }

            return;
         }
      }

      super.addCollisionBoxToList(state, world, pos, entityBox, collidingBoxes, entity, isActualState);
   }

   public HitResult clip(BlockState blockState, Level world, BlockPos pos, Vec3 start, Vec3 end) {
      TEBase te = BlockProperties.getBlockEntity(this, world, pos);
      if (te != null) {
         int data = te.getData();
         if (data >= 0 && data < Stairs.stairsList.length) {
            Stairs stairs = Stairs.stairsList[data];
            HitResult minResult = null;
            double minDistance = Double.MAX_VALUE;

            for(int box = 0; box < 3; ++box) {
               float[] bounds = this.stairsUtil.genBounds(box, stairs);
               if (bounds != null) {
                  AABB aabb = new AABB((double)bounds[0], (double)bounds[1], (double)bounds[2], (double)bounds[3], (double)bounds[4], (double)bounds[5]);
                  HitResult result = this.rayTrace(pos, start, end, aabb);
                  if (result != null) {
                     double dist = result.getLocation().distanceToSqr(start);
                     if (dist < minDistance) {
                        minDistance = dist;
                        minResult = result;
                     }
                  }
               }
            }

            return minResult;
         }
      }

      return super.clip(blockState, world, pos, start, end);
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
   }

   private VoxelShape stairsVoxel(BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         int data = te.getData();
         if (data >= 0 && data < Stairs.stairsList.length) {
            Stairs stairs = Stairs.stairsList[data];
            VoxelShape shape = Shapes.empty();

            for(int box = 0; box < 3; ++box) {
               float[] bounds = this.stairsUtil.genBounds(box, stairs);
               if (bounds != null) {
                  double x0 = (double)Math.round((double)bounds[0] * 16.0D);
                  double y0 = (double)Math.round((double)bounds[1] * 16.0D);
                  double z0 = (double)Math.round((double)bounds[2] * 16.0D);
                  double x1 = (double)Math.round((double)bounds[3] * 16.0D);
                  double y1 = (double)Math.round((double)bounds[4] * 16.0D);
                  double z1 = (double)Math.round((double)bounds[5] * 16.0D);
                  if (x0 != x1 && y0 != y1 && z0 != z1) {
                     VoxelShape part = Block.box(Math.min(x0, x1), Math.min(y0, y1), Math.min(z0, z1), Math.max(x0, x1), Math.max(y0, y1), Math.max(z0, z1));
                     shape = shape.isEmpty() ? part : Shapes.joinUnoptimized(shape, part, BooleanOp.OR);
                  }
               }
            }

            return shape.isEmpty() ? Shapes.block() : shape;
         }
      }

      return Shapes.block();
   }

   public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
      return this.stairsVoxel(world, pos);
   }

   public boolean canCoverSide(TEBase te, Level world, BlockPos pos, int side) {
      return side == 6 || FeatureRegistry.enableSideCovers;
   }
}
