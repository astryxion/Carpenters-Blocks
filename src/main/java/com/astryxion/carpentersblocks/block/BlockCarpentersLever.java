package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Lever;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import javax.annotation.Nullable;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersLever extends BlockCoverable {
   private static final Lever data = new Lever();
   protected static final AABB LEVER_NORTH_AABB = new AABB((double)0.3125F, 0.2, (double)0.625F, (double)0.6875F, 0.8, (double)1.0F);
   protected static final AABB LEVER_SOUTH_AABB = new AABB((double)0.3125F, 0.2, (double)0.0F, (double)0.6875F, 0.8, (double)0.375F);
   protected static final AABB LEVER_WEST_AABB = new AABB((double)0.625F, 0.2, (double)0.3125F, (double)1.0F, 0.8, (double)0.6875F);
   protected static final AABB LEVER_EAST_AABB = new AABB((double)0.0F, 0.2, (double)0.3125F, (double)0.375F, 0.8, (double)0.6875F);
   protected static final AABB LEVER_UP_AABB_Z = new AABB((double)0.25F, (double)0.0F, 0.2, (double)0.75F, 0.6, 0.8);
   protected static final AABB LEVER_UP_AABB_X = new AABB(0.2, (double)0.0F, (double)0.25F, 0.8, 0.6, (double)0.75F);
   protected static final AABB LEVER_DOWN_AABB_Z = new AABB((double)0.25F, 0.4, 0.2, (double)0.75F, (double)1.0F, 0.8);
   protected static final AABB LEVER_DOWN_AABB_X = new AABB(0.2, 0.4, (double)0.25F, 0.8, (double)1.0F, (double)0.75F);

   public BlockCarpentersLever(MapColor material) {
      super(material);
   }

   public float getShadeBrightness(BlockState state) {
      return 1.0F;
   }

   public boolean isSignalSource(BlockState state) {
      return true;
   }

   public boolean isActive(TEBase te) {
      return data.getState(te) == 1;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int polarity = data.getPolarity(te) == 0 ? 1 : 0;
      data.setPolarity(te, polarity);
      te.getLevel().updateNeighborsAt(te.getBlockPos(), this);
      return true;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      Level world = te.getLevel();
      BlockPos pos = te.getBlockPos();
      int nextState = this.isActive(te) ? 0 : 1;
      data.setState(te, nextState, true);
      float pitch = nextState == 1 ? 0.6F : 0.5F;
      world.playSound((Player)null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.3F, pitch);
      world.updateNeighborsAt(pos, this);
      Direction attached = data.getDirection(te);
      world.updateNeighborsAt(pos.relative(attached.getOpposite()), this);
      return true;
   }

   public int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(blockAccess, pos);
      if (te == null) {
         return 0;
      } else {
         boolean active = this.isActive(te) && data.getPolarity(te) == 0 || !this.isActive(te) && data.getPolarity(te) == 1;
         return active ? 15 : 0;
      }
   }

   public int getDirectSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(blockAccess, pos);
      return te != null && data.getDirection(te) == side ? this.getSignal(blockState, blockAccess, pos, side) : 0;
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase te = this.getBlockEntity(source, pos);
      if (te != null) {
         Direction dir = data.getDirection(te);
         switch (dir) {
            case EAST:
               return LEVER_EAST_AABB;
            case WEST:
               return LEVER_WEST_AABB;
            case SOUTH:
               return LEVER_SOUTH_AABB;
            case NORTH:
               return LEVER_NORTH_AABB;
            case UP:
               return data.getAxis(te) == Lever.Axis.X ? LEVER_UP_AABB_X : LEVER_UP_AABB_Z;
            case DOWN:
               return data.getAxis(te) == Lever.Axis.X ? LEVER_DOWN_AABB_X : LEVER_DOWN_AABB_Z;
         }
      }

      return LEVER_UP_AABB_Z;
   }

   @Nullable
   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      return null;
   }

   public BlockState getStateForPlacement(Level world, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer, InteractionHand hand) {
      EventHandler.eventFace = facing.get3DDataValue();
      EventHandler.hitX = hitX;
      EventHandler.hitY = hitY;
      EventHandler.hitZ = hitZ;
      return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand);
   }

   public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(worldIn, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         Direction facing = Direction.from3DDataValue(EventHandler.eventFace);
         data.setDirection(te, facing);
         if (facing.getAxis().isVertical()) {
            data.setAxis(te, placer.getDirection().getAxis() == Axis.X ? Lever.Axis.X : Lever.Axis.Z);
         }
      }

   }
}
