package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import com.astryxion.carpentersblocks.util.slope.SlopeTransform;
import com.astryxion.carpentersblocks.util.slope.SlopeUtil;
import java.util.List;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.NonNullList;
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

public class BlockCarpentersSlope extends BlockCoverable {
   public static final String[] slopeType = new String[]{"wedge", "obliqueInterior", "obliqueExterior", "prism", "prismWedge"};
   public static final int META_WEDGE = 0;
   public static final int META_OBLIQUE_INT = 1;
   public static final int META_OBLIQUE_EXT = 2;
   public static final int META_PRISM = 3;
   public static final int META_PRISM_SLOPE = 4;
   private final int CORNER_SE = 0;
   private final int CORNER_NE = 1;
   private final int CORNER_NW = 2;
   private final int CORNER_SW = 3;

   public BlockCarpentersSlope(MapColor material) {
      super(material);
   }

   public ItemStack getPickBlock(BlockState state, HitResult target, Level world, BlockPos pos, Player player) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Slope slope = Slope.getSlope(te);
         if (slope != null && slope.type != null) {
            switch (slope.type) {
               case WEDGE:
               case WEDGE_SIDE:
               case WEDGE_INT:
               case WEDGE_EXT:
                  return slopeItem(1, 0);
               case OBLIQUE_INT:
                  return slopeItem(1, 1);
               case OBLIQUE_EXT:
                  return slopeItem(1, 2);
               case PRISM:
               case PRISM_1P:
               case PRISM_2P:
               case PRISM_3P:
               case PRISM_4P:
                  return slopeItem(1, 3);
               case PRISM_WEDGE:
                  return slopeItem(1, 4);
            }
         }
      }

      return slopeItem(1, 0);
   }

   private ItemStack slopeItem(int count, int meta) {
      ItemStack stack = new ItemStack(this, count);
      stack.setDamageValue(meta);
      CustomData.update(DataComponents.CUSTOM_DATA, stack, (tag) -> tag.putInt("cbSlope", meta));
      return stack;
   }

   public boolean useShapeForLightOcclusion(BlockState state) {
      return false;
   }

   public boolean isCollisionShapeFullBlock(BlockState state) {
      return false;
   }

   public boolean onHammerLeftClick(TEBase TE, Player entityPlayer) {
      return this.rotateBlock(TE.getLevel(), TE.getBlockPos(), Direction.UP);
   }

   public boolean onHammerRightClick(TEBase TE, Player entityPlayer) {
      Slope slope = Slope.getSlope(TE);
      Slope newSlope = slope.slopeType.getNextSlopeType(slope);
      TE.setData(newSlope.slopeID);
      return true;
   }

   public void fillItemCategory(CreativeModeTab tab, NonNullList<ItemStack> list) {
      list.add(slopeItem(1, 0));
      list.add(slopeItem(1, 1));
      list.add(slopeItem(1, 2));
      list.add(slopeItem(1, 3));
      list.add(slopeItem(1, 4));
   }

   public AABB getShape(BlockState state, BlockGetter world, BlockPos pos) {
      TEBase TE = this.getBlockEntity(world, pos);
      if (TE != null) {
         Slope slope = Slope.getSlope(TE);
         switch (slope.getPrimaryType()) {
            case PRISM:
            case PRISM_1P:
            case PRISM_2P:
            case PRISM_3P:
            case PRISM_4P:
               if (slope.isPositive) {
                  return new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)1.0F);
               }

               return new AABB((double)0.0F, (double)0.5F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            default:
               return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
         }
      } else {
         return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      }
   }

   private static VoxelShape orUnoptimized(VoxelShape first, VoxelShape second) {
      if (second.isEmpty()) {
         return first;
      } else {
         return first.isEmpty() ? second : Shapes.joinUnoptimized(first, second, BooleanOp.OR);
      }
   }

   private VoxelShape slopeVoxel(BlockGetter world, BlockPos pos) {
      TEBase TE = this.getBlockEntity(world, pos);
      if (TE == null) {
         return Shapes.block();
      } else {
         Slope slope = Slope.getSlope(TE);
         SlopeUtil slopeUtil = new SlopeUtil();
         int precision = slopeUtil.getNumBoxesPerPass(slope);
         int numPasses = slopeUtil.getNumPasses(slope);
         VoxelShape shape = Shapes.empty();

         for(int pass = 0; pass < numPasses; ++pass) {
            for(int slice = 0; slice < precision; ++slice) {
               float[] dim = slopeUtil.genBounds(slope, slice, precision, pass);
               if (dim != null) {
                  VoxelShape part = Shapes.box((double)dim[0], (double)dim[1], (double)dim[2], (double)dim[3], (double)dim[4], (double)dim[5]);
                  shape = orUnoptimized(shape, part);
               }
            }

            if (slope.type.equals(Slope.Type.OBLIQUE_EXT)) {
               --precision;
            }
         }

         return shape.isEmpty() ? Shapes.block() : shape;
      }
   }

   public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
      return this.slopeVoxel(world, pos);
   }

   public void addCollisionBoxToList(BlockState state, Level world, BlockPos pos, AABB entityBox, List<AABB> collidingBoxes, Entity entity, boolean isActualState) {
      TEBase TE = this.getBlockEntity(world, pos);
      if (TE != null) {
         Slope slope = Slope.getSlope(TE);
         SlopeUtil slopeUtil = new SlopeUtil();
         int precision = slopeUtil.getNumBoxesPerPass(slope);
         int numPasses = slopeUtil.getNumPasses(slope);

         for(int pass = 0; pass < numPasses; ++pass) {
            for(int slice = 0; slice < precision; ++slice) {
               float[] dim = slopeUtil.genBounds(slope, slice, precision, pass);
               if (dim != null) {
                  AABB box = new AABB((double)((float)pos.getX() + dim[0]), (double)((float)pos.getY() + dim[1]), (double)((float)pos.getZ() + dim[2]), (double)((float)pos.getX() + dim[3]), (double)((float)pos.getY() + dim[4]), (double)((float)pos.getZ() + dim[5]));
                  if (entityBox.intersects(box)) {
                     collidingBoxes.add(box);
                  }
               }
            }

            if (slope.type.equals(Slope.Type.OBLIQUE_EXT)) {
               --precision;
            }
         }
      } else {
         super.addCollisionBoxToList(state, world, pos, entityBox, collidingBoxes, entity, isActualState);
      }

   }

   public HitResult clip(BlockState blockState, Level world, BlockPos pos, Vec3 startVec, Vec3 endVec) {
      TEBase TE = this.getBlockEntity(world, pos);
      HitResult finalTrace = null;
      if (TE != null) {
         Slope slope = Slope.getSlope(TE);
         SlopeUtil slopeUtil = new SlopeUtil();
         int numPasses = slopeUtil.getNumPasses(slope);
         int precision = slopeUtil.getNumBoxesPerPass(slope);

         for(int pass = 0; pass < numPasses; ++pass) {
            for(int slice = 0; slice < precision && finalTrace == null; ++slice) {
               float[] box = slopeUtil.genBounds(slope, slice, precision, pass);
               if (box != null) {
                  finalTrace = this.rayTrace(pos, startVec, endVec, new AABB((double)box[0], (double)box[1], (double)box[2], (double)box[3], (double)box[4], (double)box[5]));
               }
            }

            if (slope.type.equals(Slope.Type.OBLIQUE_EXT)) {
               --precision;
            }
         }

         if (finalTrace != null) {
            finalTrace = this.rayTrace(pos, startVec, endVec, new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D));
         }
      } else {
         finalTrace = super.clip(blockState, world, pos, startVec, endVec);
      }

      return finalTrace;
   }

   public boolean isSideSolid(BlockState base_state, BlockGetter world, BlockPos pos, Direction side) {
      TEBase TE = this.getBlockEntity(world, pos);
      return TE != null ? Slope.getSlope(TE).isFaceFull(side) : false;
   }

   public boolean canCoverSide(TEBase TE, Level world, BlockPos pos, int side) {
      return super.canCoverSide(TE, world, pos, side) || side < 6 && this.isSideSolid(world.getBlockState(pos), world, pos, Direction.from3DDataValue(side));
   }

   public BlockState getStateForPlacement(Level world, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer, InteractionHand hand) {
      EventHandler.eventFace = facing.get3DDataValue();
      EventHandler.hitX = hitX;
      EventHandler.hitY = hitY;
      EventHandler.hitZ = hitZ;
      return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
   }

   private int getCorner(float rotationYaw) {
      switch ((Mth.floor(rotationYaw * 4.0F / 360.0F) & 3) % 4) {
         case 0:
            return this.CORNER_NE;
         case 1:
            return this.CORNER_SE;
         case 2:
            return this.CORNER_SW;
         default:
            return this.CORNER_NW;
      }
   }

   private int getWedgeOrientation(Direction playerFacing, int side, double hitX, double hitY, double hitZ) {
      switch (side) {
         case 2:
            hitX = (double)1.0F - hitX;
         case 3:
         default:
            break;
         case 4:
            hitX = hitZ;
            break;
         case 5:
            hitX = (double)1.0F - hitZ;
      }

      int slopeID;
      if (side > 1) {
         if (hitY > (double)0.5F && hitX > (double)1.0F - hitY && hitX < hitY) {
            slopeID = side + 2;
         } else if (hitY < (double)0.5F && hitX < (double)1.0F - hitY && hitX > hitY) {
            slopeID = side + 6;
         } else if (hitX < (double)0.2F) {
            slopeID = side == 2 ? 1 : (side == 3 ? 0 : (side == 4 ? 3 : 2));
         } else if (hitX > (double)0.8F) {
            slopeID = side == 2 ? 2 : (side == 3 ? 3 : (side == 4 ? 1 : 0));
         } else if (hitY > (double)0.5F) {
            slopeID = side + 2;
         } else {
            slopeID = side + 6;
         }
      } else {
         slopeID = side + 12;
      }

      if (slopeID > 11) {
         switch (playerFacing) {
            case NORTH:
               return slopeID == 12 ? 5 : 9;
            case SOUTH:
               return slopeID == 12 ? 4 : 8;
            case WEST:
               return slopeID == 12 ? 7 : 11;
            case EAST:
               return slopeID == 12 ? 6 : 10;
            default:
               return 0;
         }
      } else {
         return slopeID;
      }
   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase TE = this.getBlockEntity(world, pos);
      if (TE != null) {
         int slopeID;
         slopeID = 0;
         int metadata = stack.getDamageValue();
         CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
         if (customData != null && customData.copyTag().contains("cbSlope")) {
            metadata = customData.copyTag().getIntOr("cbSlope", 0);
         } else if (customData != null && customData.copyTag().contains("Damage")) {
            metadata = customData.copyTag().getIntOr("Damage", 0);
         }
         boolean isPositive = EventHandler.eventFace > 1 && EventHandler.hitY < 0.5F || EventHandler.eventFace == 1;
         int corner = this.getCorner(placer.getYRot());
         Direction playerFacing = placer.getDirection();
         label88:
         switch (metadata) {
            case 0:
               slopeID = this.getWedgeOrientation(playerFacing, EventHandler.eventFace, (double)EventHandler.hitX, (double)EventHandler.hitY, (double)EventHandler.hitZ);
               if (!placer.isShiftKeyDown()) {
                  slopeID = SlopeTransform.transformWedge(world, slopeID, pos);
                  TE.setData(slopeID);
                  SlopeTransform.transformAdjacentWedges(world, slopeID, pos);
               }
               break;
            case 1:
               switch (corner) {
                  case 0:
                     slopeID = isPositive ? 32 : 28;
                     break label88;
                  case 1:
                     slopeID = isPositive ? 34 : 30;
                     break label88;
                  case 2:
                     slopeID = isPositive ? 33 : 29;
                     break label88;
                  case 3:
                     slopeID = isPositive ? 35 : 31;
                  default:
                     break label88;
               }
            case 2:
               switch (corner) {
                  case 0:
                     slopeID = isPositive ? 40 : 36;
                     break label88;
                  case 1:
                     slopeID = isPositive ? 42 : 38;
                     break label88;
                  case 2:
                     slopeID = isPositive ? 41 : 37;
                     break label88;
                  case 3:
                     slopeID = isPositive ? 43 : 39;
                  default:
                     break label88;
               }
            case 3:
               if (isPositive) {
                  slopeID = 45;
                  if (!placer.isShiftKeyDown()) {
                     slopeID = SlopeTransform.transformPrism(world, slopeID, pos);
                     TE.setData(slopeID);
                     SlopeTransform.transformAdjacentPrisms(world, pos);
                  }
               } else {
                  slopeID = 44;
               }
               break;
            case 4:
               switch (playerFacing) {
                  case NORTH:
                     slopeID = 62;
                     break;
                  case SOUTH:
                     slopeID = 61;
                     break;
                  case WEST:
                     slopeID = 64;
                     break;
                  case EAST:
                     slopeID = 63;
               }
         }

         TE.setData(slopeID);
      }

   }

   public Direction[] getValidRotations(Level world, BlockPos pos) {
      return new Direction[]{Direction.UP, Direction.DOWN};
   }

   public boolean rotateBlock(Level world, BlockPos pos, Direction axis) {
      return Slope.rotate(world, pos, axis);
   }
}

