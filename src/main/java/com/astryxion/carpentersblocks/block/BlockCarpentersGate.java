package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Barrier;
import com.astryxion.carpentersblocks.data.Gate;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersGate extends BlockCoverable {
   public BlockCarpentersGate(MapColor material) {
      super(material);
   }

   public boolean isFaceSturdy(BlockState state, BlockGetter world, BlockPos pos, Direction face, net.minecraft.world.level.block.SupportType type) {
      return false;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int type = Gate.getType(te);
      if (player.isShiftKeyDown()) {
         if (type <= 3) {
            ++type;
            if (type > 3) {
               type = 0;
            }
         }
      } else if (type <= 3) {
         type = 4;
      } else {
         ++type;
         if (type > 6) {
            type = 0;
         }
      }

      Gate.setType(te, type);
      return true;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      Level world = te.getLevel();
      BlockPos pos = te.getBlockPos();
      if (Gate.getState(te) == 1) {
         Gate.setState(te, 0, true);
         world.playSound((Player)null, pos, SoundEvents.FENCE_GATE_CLOSE, SoundSource.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
      } else {
         int look = (Mth.floor((double)(player.getYRot() * 4.0F / 360.0F) + (double)0.5F) & 3) % 4;
         Gate.setState(te, 1, true);
         if (Gate.getFacing(te) == 0) {
            Gate.setDirOpen(te, look == 0 ? 0 : 1);
         } else {
            Gate.setDirOpen(te, look == 3 ? 0 : 1);
         }

         world.playSound((Player)null, pos, SoundEvents.FENCE_GATE_OPEN, SoundSource.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
      }

      this.cycleNeighborGate(te, world, pos);
      return true;
   }

   private void cycleNeighborGate(TEBase te, Level world, BlockPos pos) {
      BlockPos down = pos.below();
      BlockPos up = pos.above();
      if (world.getBlockState(down).getBlock() == this) {
         TEBase neighbor = BlockProperties.getBlockEntity(this, world, down);
         if (neighbor != null && Gate.getFacing(neighbor) == Gate.getFacing(te)) {
            Gate.setDirOpen(neighbor, Gate.getDirOpen(te));
            Gate.setState(neighbor, Gate.getState(te), false);
            neighbor.markBlockForUpdate();
         }
      } else if (world.getBlockState(up).getBlock() == this) {
         TEBase neighbor = BlockProperties.getBlockEntity(this, world, up);
         if (neighbor != null && Gate.getFacing(neighbor) == Gate.getFacing(te)) {
            Gate.setDirOpen(neighbor, Gate.getDirOpen(te));
            Gate.setState(neighbor, Gate.getState(te), false);
            neighbor.markBlockForUpdate();
         }
      }

   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase te = BlockProperties.getBlockEntity(this, world, pos);
      if (te != null) {
         int facing = (Mth.floor((double)(placer.getYRot() * 4.0F / 360.0F) + (double)0.5F) & 3) % 4;
         Gate.setFacing(te, facing != 3 && facing != 1 ? 0 : 1);

         for(Direction f : Direction.Plane.HORIZONTAL) {
            BlockPos offset = pos.relative(f);
            Block block = world.getBlockState(offset).getBlock();
            if (block == this) {
               TEBase neighbor = BlockProperties.getBlockEntity(this, world, offset);
               if (neighbor != null) {
                  Gate.setType(te, Gate.getType(neighbor));
                  break;
               }
            } else if (block == BlockRegistry.blockCarpentersBarrier) {
               TEBase neighbor = BlockProperties.getBlockEntity(block, world, offset);
               if (neighbor != null) {
                  Gate.setType(te, Barrier.getType(neighbor));
                  break;
               }
            }
         }
      }

   }

   @Nullable
   public net.minecraft.world.phys.shapes.VoxelShape getCollisionShape(BlockState blockState, BlockGetter world, BlockPos pos, net.minecraft.world.phys.shapes.CollisionContext ctx) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         if (Gate.getState(te) == 1) {
            return net.minecraft.world.phys.shapes.Shapes.empty();
         } else {
            AABB aabb = Gate.getFacing(te) == 1 ? new AABB((double)0.375F, (double)0.0F, (double)0.0F, (double)0.625F, (double)1.5F, (double)1.0F) : new AABB((double)0.0F, (double)0.0F, (double)0.375F, (double)1.0F, (double)1.5F, (double)0.625F);
            return net.minecraft.world.phys.shapes.Shapes.create(aabb);
         }
      } else {
         return super.getCollisionShape(blockState, world, pos, ctx);
      }
   }

   public AABB getShape(BlockState state, BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         return Gate.getFacing(te) == 1 ? new AABB((double)0.375F, (double)0.0F, (double)0.0F, (double)0.625F, (double)1.0F, (double)1.0F) : new AABB((double)0.0F, (double)0.0F, (double)0.375F, (double)1.0F, (double)1.0F, (double)0.625F);
      } else {
         return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      }
   }

   public void neighborChanged(BlockState state, Level world, BlockPos pos, Block blockIn, BlockPos fromPos) {
      if (!world.isClientSide) {
         TEBase te = BlockProperties.getBlockEntity(this, world, pos);
         if (te != null) {
            boolean hasPower = world.hasNeighborSignal(pos);
            if (hasPower || blockIn != null && blockIn.isSignalSource(blockIn.defaultBlockState())) {
               boolean isOpen = Gate.getState(te) == 1;
               if (hasPower && !isOpen) {
                  Gate.setState(te, 1, true);
                  world.playSound((Player)null, pos, SoundEvents.FENCE_GATE_OPEN, SoundSource.BLOCKS, 1.0F, 1.0F);
                  this.cycleNeighborGate(te, world, pos);
                  te.markBlockForUpdate();
               } else if (!hasPower && isOpen) {
                  Gate.setState(te, 0, true);
                  world.playSound((Player)null, pos, SoundEvents.FENCE_GATE_CLOSE, SoundSource.BLOCKS, 1.0F, 1.0F);
                  this.cycleNeighborGate(te, world, pos);
                  te.markBlockForUpdate();
               }
            }
         }
      }

   }
}
