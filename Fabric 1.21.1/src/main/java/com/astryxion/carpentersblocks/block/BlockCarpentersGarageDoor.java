package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.GarageDoor;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersGarageDoor;
import com.astryxion.carpentersblocks.util.handler.ChatHandler;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.NonNullList;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersGarageDoor extends BlockCoverable {
   private static final GarageDoor data;

   public BlockCarpentersGarageDoor(MapColor material) {
      super(material);
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new TECarpentersGarageDoor(pos, state);
   }

   protected TEBase getTileEntityForBlockActivation(TEBase te) {
      return te != null && data.isOpen(te) ? data.getBottommost(te.getLevel(), te.getBlockPos()) : te;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int temp = data.getType(te);
      ++temp;
      if (temp > 4) {
         temp = 0;
      }

      for(TEBase piece : data.getBlocks(te, this)) {
         data.setType(piece, temp);
         piece.markBlockForUpdate();
      }

      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int temp = data.getType(te);
      --temp;
      if (temp < 0) {
         temp = 4;
      }

      if (player.isShiftKeyDown()) {
         int rigidity = data.isRigid(te) ? 0 : 1;
         switch (rigidity) {
            case 0:
               ChatHandler.sendMessageToPlayer("message.activation_wood.name", player);
               break;
            case 1:
               ChatHandler.sendMessageToPlayer("message.activation_iron.name", player);
         }

         for(TEBase piece : data.getBlocks(te, this)) {
            data.setRigidity(piece, rigidity);
            piece.markBlockForUpdate();
         }
      } else {
         for(TEBase piece : data.getBlocks(te, this)) {
            data.setType(piece, temp);
            piece.markBlockForUpdate();
         }
      }

      return true;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (!data.isRigid(te)) {
         this.toggleDoor(te);
         return true;
      } else {
         return false;
      }
   }

   public void toggleDoor(TEBase te) {
      int targetState = data.getState(te) == 1 ? 0 : 1;
      Set<TEBase> pieces = data.getBlocks(te, this);
      Level world = te.getLevel();

      for(TEBase piece : pieces) {
         data.setState(piece, targetState);
         piece.markBlockForUpdate();
         world.updateNeighborsAt(piece.getBlockPos(), this);
      }

      world.playSound((Player)null, te.getBlockPos(), targetState == 1 ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE, SoundSource.BLOCKS, 1.0F, 0.8F);
   }

   public boolean canSurvive(Level worldIn, BlockPos pos, Direction side) {
      BlockState above = worldIn.getBlockState(pos.above());
      return above.getBlock() == this || above.isFaceSturdy(worldIn, pos.above(), Direction.DOWN);
   }

   public boolean canSurvive(BlockState state, net.minecraft.world.level.LevelReader world, BlockPos pos) {
      BlockState above = world.getBlockState(pos.above());
      return above.getBlock() == this || above.isFaceSturdy(world, pos.above(), Direction.DOWN);
   }

   public boolean canSurvive(Level worldIn, BlockPos pos) {
      BlockState state = worldIn.getBlockState(pos);
      boolean replaceable = state.isAir() || state.canBeReplaced() || state.getBlock() == this;
      return !replaceable && state.getBlock() != this ? false : this.canSurvive(worldIn, pos, Direction.DOWN);
   }

   private void create(TEBase te, Level world, BlockPos startPos) {
      for(BlockPos current = startPos; current.getY() >= 0 && this.canSurvive(world, current); current = current.below()) {
         if (world.getBlockState(current).getBlock() != this) {
            world.setBlock(current, this.defaultBlockState(), 2);
         }

         TEBase piece = this.getBlockEntity(world, current);
         if (piece != null) {
            data.replicate(te, piece);
            piece.markBlockForUpdate();
         }
      }

   }

   private void destroyInDirection(Level world, BlockPos pos, boolean doDrop, Direction dir) {
      if (pos.getY() >= 0 && pos.getY() < world.getMaxBuildHeight()) {
         BlockState state = world.getBlockState(pos);
         if (state.getBlock() == this) {
            boolean dropBlock = false;
            if (doDrop) {
               TEBase temp = this.getBlockEntity(world, pos);
               if (temp != null && data.isHost(temp)) {
                  dropBlock = true;
               }
            }

            this.destroyBlock(world, pos, dropBlock);
         } else if (state.getBlock() != Blocks.AIR) {
            return;
         }

         this.destroyInDirection(world, pos.relative(dir), doDrop, dir);
      }
   }

   private void destroy(Level world, BlockPos pos, boolean doDrop) {
      if (!world.isClientSide) {
         this.destroyInDirection(world, pos, doDrop, Direction.UP);
         this.destroyInDirection(world, pos.below(), false, Direction.DOWN);
      }

   }

   public boolean removedByPlayer(BlockState state, Level world, BlockPos pos, Player player, boolean willHarvest) {
      if (!this.suppressDestroyBlock(player)) {
         this.destroy(world, pos, !player.getAbilities().instabuild);
         return false;
      } else {
         super.playerWillDestroy(world, pos, state, player);
         return world.setBlock(pos, world.getFluidState(pos).createLegacyBlock(), world.isClientSide ? 11 : 3);
      }
   }

   public BlockState playerWillDestroy(Level world, BlockPos pos, BlockState state, Player player) {
      if (!this.suppressDestroyBlock(player)) {
         this.destroy(world, pos, !player.getAbilities().instabuild);
      } else {
         super.playerWillDestroy(world, pos, state, player);
      }
      return state;
   }

   public void wasExploded(Level worldIn, BlockPos pos, Explosion explosionIn) {
      this.destroy(worldIn, pos, true);
   }

   public void getDrops(NonNullList<ItemStack> drops, BlockGetter world, BlockPos pos, BlockState state, int fortune) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null && data.isHost(te)) {
         drops.add(new ItemStack(this));
      }

      if (te != null) {
         for(int idx = 0; idx < 7; ++idx) {
            if (te.hasAttribute(TEBase.ATTR_COVER[idx])) {
               drops.add(te.getAttributeForDrop(TEBase.ATTR_COVER[idx]));
            }

            if (te.hasAttribute(TEBase.ATTR_OVERLAY[idx])) {
               drops.add(te.getAttributeForDrop(TEBase.ATTR_OVERLAY[idx]));
            }

            if (te.hasAttribute(TEBase.ATTR_DYE[idx])) {
               drops.add(te.getAttributeForDrop(TEBase.ATTR_DYE[idx]));
            }
         }

         if (te.hasAttribute((byte)21)) {
            drops.add(te.getAttributeForDrop((byte)21));
         }
      }

   }

   public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(worldIn, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         Direction facing = placer.getDirection();
         data.setDirection(te, facing);
         if (worldIn.getBlockState(pos.above()).getBlock() != this) {
            data.setHost(te);
         }

         TEBase ref = data.findReferencePiece(worldIn, pos, facing);
         if (ref != null) {
            data.replicate(ref, te);
         }

         if (!worldIn.isClientSide) {
            this.create(te, worldIn, pos.below());
         }

         te.markBlockForUpdate();
      }

   }

   public void neighborChanged(BlockState state, Level worldIn, BlockPos pos, Block blockIn, BlockPos fromPos) {
      if (!worldIn.isClientSide) {
         TEBase te = this.getBlockEntity(worldIn, pos);
         if (te != null) {
            if (data.isHost(te) && !this.canSurvive(worldIn, pos, Direction.DOWN) && worldIn.getBlockState(pos.above()).getBlock() != this) {
               this.destroy(worldIn, pos, true);
               return;
            }

            int powerState = worldIn.hasNeighborSignal(pos) ? 1 : 0;
            if (blockIn != null && blockIn.defaultBlockState().isSignalSource() && powerState != data.getState(te)) {
               int oldState = data.getState(te);
               int newState = oldState;
               if (data.isOpen(te)) {
                  boolean garageHasPower = false;

                  for(TEBase piece : data.getBlocks(te, this)) {
                     if (worldIn.hasNeighborSignal(piece.getBlockPos())) {
                        garageHasPower = true;
                        break;
                     }
                  }

                  if (!garageHasPower) {
                     newState = 0;
                  }
               } else {
                  newState = 1;
               }

               if (newState != oldState) {
                  for(TEBase piece : data.getBlocks(te, this)) {
                     data.setState(piece, newState);
                     piece.markBlockForUpdate();
                     worldIn.updateNeighborsAt(piece.getBlockPos(), this);
                  }

                  worldIn.playSound((Player)null, pos, newState == 1 ? SoundEvents.IRON_DOOR_OPEN : SoundEvents.IRON_DOOR_CLOSE, SoundSource.BLOCKS, 1.0F, 0.8F);
               }
            }

            if (FeatureRegistry.enableGarageDoorVoidFill && blockIn != this && worldIn.getBlockState(pos.below()).getBlock() == Blocks.AIR) {
               this.create(te, worldIn, pos.below());
            }
         }
      }

   }

   public float getExplosionResistance(Level world, BlockPos pos, Entity exploder, Explosion explosion) {
      TEBase te = this.getBlockEntity(world, pos);
      return te != null && data.isOpen(te) && !data.isHost(te) ? Blocks.BEDROCK.getExplosionResistance() : super.getExplosionResistance();
   }

   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      TEBase te = this.getBlockEntity(worldIn, pos);
      return te != null && !data.isVisible(te) ? null : this.getShape(blockState, worldIn, pos);
   }

   public HitResult clip(BlockState blockState, Level worldIn, BlockPos pos, Vec3 start, Vec3 end) {
      TEBase te = this.getBlockEntity(worldIn, pos);
      return te != null && !data.isVisible(te) ? null : super.clip(blockState, worldIn, pos, start, end);
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase te = this.getBlockEntity(source, pos);
      if (te != null) {
         if (!data.isVisible(te)) {
            return new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)0.0F, (double)0.0F, (double)0.0F);
         } else {
            double yMin = data.isHost(te) && data.isOpen(te) ? (double)0.5F : (double)0.0F;
            double zMin = data.getType(te) == 4 ? (double)0.0F : (double)0.125F;
            double zMax = data.getType(te) == 4 ? (double)0.125F : (double)0.25F;
            Direction dir = data.getDirection(te);
            return this.getRotatedAABB((double)0.0F, yMin, zMin, (double)1.0F, (double)1.0F, zMax, dir);
         }
      } else {
         return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      }
   }

   private AABB getRotatedAABB(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Direction dir) {
      double rMinX = minX;
      double rMinZ = minZ;
      double rMaxX = maxX;
      double rMaxZ = maxZ;
      switch (dir) {
         case NORTH:
            rMinX = (double)1.0F - maxX;
            rMinZ = (double)1.0F - maxZ;
            rMaxX = (double)1.0F - minX;
            rMaxZ = (double)1.0F - minZ;
            break;
         case EAST:
            rMinX = minZ;
            rMinZ = (double)1.0F - maxX;
            rMaxX = maxZ;
            rMaxZ = (double)1.0F - minX;
            break;
         case WEST:
            rMinX = (double)1.0F - maxZ;
            rMinZ = minX;
            rMaxX = (double)1.0F - minZ;
            rMaxZ = maxX;
      }

      return new AABB(Math.min(rMinX, rMaxX), Math.min(minY, maxY), Math.min(rMinZ, rMaxZ), Math.max(rMinX, rMaxX), Math.max(minY, maxY), Math.max(rMinZ, rMaxZ));
   }

   static {
      data = GarageDoor.INSTANCE;
   }
}

