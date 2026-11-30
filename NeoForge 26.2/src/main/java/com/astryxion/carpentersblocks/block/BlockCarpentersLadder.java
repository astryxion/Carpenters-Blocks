package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Ladder;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersLadder extends BlockCoverable {
   public static final String[] TYPES = new String[]{"default", "rail", "pole"};
   private static final Ladder data = new Ladder();
   protected static final AABB LADDER_EAST_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)0.1875F, (double)1.0F, (double)1.0F);
   protected static final AABB LADDER_WEST_AABB = new AABB((double)0.8125F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
   protected static final AABB LADDER_SOUTH_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.1875F);
   protected static final AABB LADDER_NORTH_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F);
   protected static final AABB LADDER_ON_X_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.375F, (double)1.0F, (double)1.0F, (double)0.625F);
   protected static final AABB LADDER_ON_Z_AABB = new AABB((double)0.375F, (double)0.0F, (double)0.0F, (double)0.625F, (double)1.0F, (double)1.0F);

   public BlockCarpentersLadder(MapColor material) {
      super(material, 0.2F, SoundType.LADDER, 0);
   }

   public boolean canFloat() {
      return FeatureRegistry.enableFreeStandingLadders;
   }

   private boolean canAttachTo(Level worldIn, BlockPos pos, Direction facing) {
      BlockPos offset = pos.relative(facing.getOpposite());
      return worldIn.getBlockState(offset).isFaceSturdy(worldIn, offset, facing);
   }

   public boolean canSurvive(Level worldIn, BlockPos pos) {
      if (this.canFloat()) {
         return true;
      } else {
         for(Direction facing : Direction.Plane.HORIZONTAL) {
            if (this.canAttachTo(worldIn, pos, facing)) {
               return true;
            }
         }

         BlockPos down = pos.below();
         if (!worldIn.getBlockState(down).isFaceSturdy(worldIn, down, Direction.UP) && !(worldIn.getBlockState(down).getBlock() instanceof BlockCarpentersLadder)) {
            BlockPos up = pos.above();
            if (!worldIn.getBlockState(up).isFaceSturdy(worldIn, up, Direction.DOWN) && !(worldIn.getBlockState(up).getBlock() instanceof BlockCarpentersLadder)) {
               return false;
            } else {
               return true;
            }
         } else {
            return true;
         }
      }
   }

   public boolean canSurvive(Level worldIn, BlockPos pos, Direction side) {
      if (this.canFloat()) {
         return true;
      } else {
         BlockPos clickedPos = pos.relative(side.getOpposite());
         if (worldIn.getBlockState(clickedPos).isFaceSturdy(worldIn, clickedPos, side)) {
            return true;
         } else {
            return side.getAxis() == Axis.Y && worldIn.getBlockState(clickedPos).getBlock() instanceof BlockCarpentersLadder ? true : this.canSurvive(worldIn, pos);
         }
      }
   }

   public BlockState getStateForPlacement(Level worldIn, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer) {
      EventHandler.eventFace = facing != null ? facing.get3DDataValue() : 1;
      EventHandler.hitX = hitX;
      EventHandler.hitY = hitY;
      EventHandler.hitZ = hitZ;
      return this.defaultBlockState();
   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Direction eventFace = Direction.from3DDataValue(EventHandler.eventFace);
         Direction initialDir;
         if (eventFace.getAxis() != Axis.Y && this.canAttachTo(world, pos, eventFace)) {
            initialDir = eventFace;
         } else if (placer.getDirection().getAxis() == Axis.X) {
            initialDir = Direction.UP;
         } else {
            initialDir = Direction.DOWN;
         }

         data.setDirection(te, initialDir);
         if (!placer.isShiftKeyDown()) {
            if (eventFace == Direction.DOWN) {
               if (!this.copyFromAdjacentLadder(world, pos.above(), te)) {
                  this.copyFromAdjacentLadder(world, pos.below(), te);
               }
            } else if (!this.copyFromAdjacentLadder(world, pos.below(), te)) {
               this.copyFromAdjacentLadder(world, pos.above(), te);
            }
         }
      }

   }

   private boolean copyFromAdjacentLadder(Level world, BlockPos adjPos, TEBase te) {
      if (world.getBlockState(adjPos).getBlock() == this) {
         TEBase adjTe = this.getBlockEntity(world, adjPos);
         if (adjTe != null) {
            data.setType(te, data.getType(adjTe));
            data.setDirection(te, data.getDirection(adjTe));
            return true;
         }
      }

      return false;
   }

   public void neighborChanged(BlockState state, Level worldIn, BlockPos pos, Block blockIn, BlockPos fromPos) {
      if (!worldIn.isClientSide()) {
         TEBase te = this.getBlockEntity(worldIn, pos);
         if (te != null && !data.isFreestanding(te) && !this.canFloat()) {
            Direction facing = data.getDirection(te);
            if (facing.getAxis().isHorizontal() && !this.canAttachTo(worldIn, pos, facing)) {
               this.destroyBlock(worldIn, pos, true);
            }
         }
      }

   }

   public AABB getShape(BlockState state, BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Direction facing = data.getDirection(te);
         switch (facing) {
            case DOWN:
               return LADDER_ON_X_AABB;
            case UP:
               return LADDER_ON_Z_AABB;
            case NORTH:
               return LADDER_NORTH_AABB;
            case SOUTH:
               return LADDER_SOUTH_AABB;
            case WEST:
               return LADDER_WEST_AABB;
            case EAST:
               return LADDER_EAST_AABB;
            default:
               return LADDER_ON_X_AABB;
         }
      } else {
         return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      }
   }

   @Nullable
   public AABB getCollisionShape(BlockState blockState, BlockGetter world, BlockPos pos) {
      return null;
   }

   public boolean isLadder(BlockState state, net.minecraft.world.level.LevelReader world, BlockPos pos, LivingEntity entity) {
      return true;
   }

   public Direction[] getValidRotations(Level world, BlockPos pos) {
      return new Direction[]{Direction.UP, Direction.DOWN};
   }

   public boolean rotateBlock(Level world, BlockPos pos, Direction axis) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         if (data.isFreestanding(te)) {
            Direction current = data.getDirection(te);
            Direction next = current == Direction.DOWN ? Direction.UP : Direction.DOWN;
            return data.setDirection(te, next);
         }

         Direction current = data.getDirection(te);
         if (current.getAxis().isHorizontal()) {
            return data.setDirection(te, current.getClockWise());
         }
      }

      return false;
   }

   public boolean onHammerRightClick(TEBase te, Player player, Direction side) {
      return player.isShiftKeyDown() ? this.rotateBlock(te.getLevel(), te.getBlockPos(), Direction.UP) : this.onHammerRightClick(te, player);
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int t = data.getType(te);
      data.setType(te, (t + 1) % 3);
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int t = data.getType(te);
      data.setType(te, (t + 2) % 3);
      return true;
   }
}
