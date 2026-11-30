package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Button;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersButton extends BlockCoverable {
   public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
   public static final EnumProperty<AttachFace> FACE = BlockStateProperties.ATTACH_FACE;
   private static final Button data = new Button();
   protected static final AABB AABB_CEILING_X = new AABB((double)0.375F, (double)0.875F, (double)0.3125F, (double)0.625F, (double)1.0F, (double)0.6875F);
   protected static final AABB AABB_CEILING_Z = new AABB((double)0.3125F, (double)0.875F, (double)0.375F, (double)0.6875F, (double)1.0F, (double)0.625F);
   protected static final AABB AABB_FLOOR_X = new AABB((double)0.375F, (double)0.0F, (double)0.3125F, (double)0.625F, (double)0.125F, (double)0.6875F);
   protected static final AABB AABB_FLOOR_Z = new AABB((double)0.3125F, (double)0.0F, (double)0.375F, (double)0.6875F, (double)0.125F, (double)0.625F);
   protected static final AABB AABB_NORTH_OFF = new AABB((double)0.3125F, (double)0.375F, (double)0.875F, (double)0.6875F, (double)0.625F, (double)1.0F);
   protected static final AABB AABB_SOUTH_OFF = new AABB((double)0.3125F, (double)0.375F, (double)0.0F, (double)0.6875F, (double)0.625F, (double)0.125F);
   protected static final AABB AABB_WEST_OFF = new AABB((double)0.875F, (double)0.375F, (double)0.3125F, (double)1.0F, (double)0.625F, (double)0.6875F);
   protected static final AABB AABB_EAST_OFF = new AABB((double)0.0F, (double)0.375F, (double)0.3125F, (double)0.125F, (double)0.625F, (double)0.6875F);

   public BlockCarpentersButton(MapColor material) {
      super(material);
      this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FACE, AttachFace.WALL));
   }

   protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
      builder.add(FACING, FACE);
   }

   public float getShadeBrightness(BlockState state) {
      return 1.0F;
   }

   public boolean isSignalSource(BlockState state) {
      return true;
   }

   public int tickRate(Level worldIn) {
      return 20;
   }

   public boolean isPressed(TEBase te) {
      return data.getState(te) == 1;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int polarity = data.getPolarity(te) == 0 ? 1 : 0;
      data.setPolarity(te, polarity);
      te.getLevel().updateNeighborsAt(te.getBlockPos(), this);
      return true;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (!this.isPressed(te)) {
         Level world = te.getLevel();
         BlockPos pos = te.getBlockPos();
         data.setState(te, 1, true);
         world.updateNeighborsAt(pos, this);
         Direction attached = data.getDirection(te);
         world.updateNeighborsAt(pos.relative(attached.getOpposite()), this);
         world.playSound((Player)null, pos, SoundEvents.STONE_BUTTON_CLICK_ON, SoundSource.BLOCKS, 0.3F, 0.6F);
         world.scheduleTick(pos, this, this.tickRate(world));
         return true;
      } else {
         return false;
      }
   }

   public void tick(Level worldIn, BlockPos pos, BlockState state, Random rand) {
      if (!worldIn.isClientSide) {
         TEBase te = this.getBlockEntity(worldIn, pos);
         if (te != null && this.isPressed(te)) {
            data.setState(te, 0, true);
            worldIn.updateNeighborsAt(pos, this);
            Direction attached = data.getDirection(te);
            worldIn.updateNeighborsAt(pos.relative(attached.getOpposite()), this);
            worldIn.playSound((Player)null, pos, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundSource.BLOCKS, 0.3F, 0.5F);
         }
      }

   }

   public int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(blockAccess, pos);
      if (te == null) {
         return 0;
      } else {
         boolean active = this.isPressed(te) && data.getPolarity(te) == 0 || !this.isPressed(te) && data.getPolarity(te) == 1;
         return active ? 15 : 0;
      }
   }

   public int getDirectSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(blockAccess, pos);
      return te != null && data.getDirection(te) == side ? this.getSignal(blockState, blockAccess, pos, side) : 0;
   }

   public static Direction carpenterAttach(BlockState state) {
      AttachFace face = (AttachFace)state.getValue(FACE);
      Direction facing = (Direction)state.getValue(FACING);
      if (face == AttachFace.FLOOR) {
         return Direction.UP;
      } else if (face == AttachFace.CEILING) {
         return Direction.DOWN;
      } else {
         return facing.getOpposite();
      }
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      AttachFace face = state.hasProperty(FACE) ? (AttachFace)state.getValue(FACE) : AttachFace.FLOOR;
      Direction facing = state.hasProperty(FACING) ? (Direction)state.getValue(FACING) : Direction.NORTH;
      switch (face) {
         case FLOOR:
            return facing.getAxis() == Direction.Axis.X ? AABB_FLOOR_X : AABB_FLOOR_Z;
         case CEILING:
            return facing.getAxis() == Direction.Axis.X ? AABB_CEILING_X : AABB_CEILING_Z;
         case WALL:
         default:
            switch (facing) {
               case NORTH:
                  return AABB_NORTH_OFF;
               case SOUTH:
                  return AABB_SOUTH_OFF;
               case WEST:
                  return AABB_WEST_OFF;
               case EAST:
               default:
                  return AABB_EAST_OFF;
            }
      }
   }

   public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
      return Shapes.create(this.getShape(state, world, pos));
   }

   @Nullable
   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      return null;
   }

   private final ThreadLocal<Direction> placementFacing = new ThreadLocal();

   public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext ctx) {
      for(Direction direction : ctx.getNearestLookingDirections()) {
         BlockState placed;
         if (direction.getAxis() == Direction.Axis.Y) {
            placed = this.defaultBlockState().setValue(FACE, direction == Direction.UP ? AttachFace.CEILING : AttachFace.FLOOR).setValue(FACING, ctx.getHorizontalDirection());
         } else {
            placed = this.defaultBlockState().setValue(FACE, AttachFace.WALL).setValue(FACING, direction.getOpposite());
         }

         EventHandler.eventFace = carpenterAttach(placed).get3DDataValue();
         EventHandler.hitX = (float)(ctx.getClickLocation().x - (double)ctx.getClickedPos().getX());
         EventHandler.hitY = (float)(ctx.getClickLocation().y - (double)ctx.getClickedPos().getY());
         EventHandler.hitZ = (float)(ctx.getClickLocation().z - (double)ctx.getClickedPos().getZ());
         this.placementFacing.set(carpenterAttach(placed));
         return placed;
      }

      return this.defaultBlockState();
   }

   public BlockState getStateForPlacement(Level world, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer, InteractionHand hand) {
      EventHandler.eventFace = facing.get3DDataValue();
      EventHandler.hitX = hitX;
      EventHandler.hitY = hitY;
      EventHandler.hitZ = hitZ;
      this.placementFacing.set(facing);
      if (facing.getAxis() == Direction.Axis.Y) {
         Direction horizontal = placer != null ? placer.getDirection() : Direction.NORTH;
         return this.defaultBlockState().setValue(FACE, facing == Direction.DOWN ? AttachFace.CEILING : AttachFace.FLOOR).setValue(FACING, horizontal);
      } else {
         return this.defaultBlockState().setValue(FACE, AttachFace.WALL).setValue(FACING, facing);
      }
   }

   public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(worldIn, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         Direction attach = state.hasProperty(FACE) && state.hasProperty(FACING) ? carpenterAttach(state) : (Direction)this.placementFacing.get();
         if (attach == null) {
            attach = Direction.from3DDataValue(EventHandler.eventFace);
         }

         data.setDirection(te, attach);
         this.placementFacing.remove();
      }

   }
}
