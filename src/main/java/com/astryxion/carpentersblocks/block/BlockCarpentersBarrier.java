package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Barrier;
import com.astryxion.carpentersblocks.data.Gate;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersBarrier extends BlockCoverable {
   public BlockCarpentersBarrier(MapColor material) {
      super(material);
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      Barrier.setPost(te, Barrier.getPost(te) == 1 ? 0 : 1);
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int type = Barrier.getType(te);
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

      Barrier.setType(te, type);
      return true;
   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase te = BlockProperties.getBlockEntity(this, world, pos);
      if (te != null) {
         for(Direction facing : Direction.Plane.HORIZONTAL) {
            BlockPos offset = pos.relative(facing);
            Block block = world.getBlockState(offset).getBlock();
            if (block == this) {
               TEBase neighbor = BlockProperties.getBlockEntity(this, world, offset);
               if (neighbor != null) {
                  Barrier.setType(te, Barrier.getType(neighbor));
                  break;
               }
            } else if (block == BlockRegistry.blockCarpentersGate) {
               TEBase neighbor = BlockProperties.getBlockEntity(block, world, offset);
               if (neighbor != null) {
                  Barrier.setType(te, Gate.getType(neighbor));
                  break;
               }
            }
         }
      }

   }

   public boolean canConnectBarrierTo(BlockGetter world, BlockPos pos, Direction facing) {
      BlockState state = world.getBlockState(pos);
      Block block = state.getBlock();
      return block != this && block != BlockRegistry.blockCarpentersGate ? state.isFaceSturdy(world, pos, facing) : true;
   }

   public void addCollisionBoxToList(BlockState state, Level world, BlockPos pos, AABB entityBox, List<AABB> collidingBoxes, @Nullable Entity entity, boolean isActualState) {
      boolean connect_N = this.canConnectBarrierTo(world, pos.north(), Direction.SOUTH);
      boolean connect_S = this.canConnectBarrierTo(world, pos.south(), Direction.NORTH);
      boolean connect_W = this.canConnectBarrierTo(world, pos.west(), Direction.EAST);
      boolean connect_E = this.canConnectBarrierTo(world, pos.east(), Direction.WEST);
      AABB post = new AABB((double)pos.getX() + (double)0.375F, (double)pos.getY(), (double)pos.getZ() + (double)0.375F, (double)pos.getX() + (double)0.625F, (double)pos.getY() + (double)1.5F, (double)pos.getZ() + (double)0.625F);
      if (entityBox.intersects(post)) {
         collidingBoxes.add(post);
      }

      if (connect_N) {
         AABB bb = new AABB((double)pos.getX() + (double)0.375F, (double)pos.getY(), (double)pos.getZ(), (double)pos.getX() + (double)0.625F, (double)pos.getY() + (double)1.5F, (double)pos.getZ() + (double)0.375F);
         if (entityBox.intersects(bb)) {
            collidingBoxes.add(bb);
         }
      }

      if (connect_S) {
         AABB bb = new AABB((double)pos.getX() + (double)0.375F, (double)pos.getY(), (double)pos.getZ() + (double)0.625F, (double)pos.getX() + (double)0.625F, (double)pos.getY() + (double)1.5F, (double)pos.getZ() + (double)1.0F);
         if (entityBox.intersects(bb)) {
            collidingBoxes.add(bb);
         }
      }

      if (connect_W) {
         AABB bb = new AABB((double)pos.getX(), (double)pos.getY(), (double)pos.getZ() + (double)0.375F, (double)pos.getX() + (double)0.375F, (double)pos.getY() + (double)1.5F, (double)pos.getZ() + (double)0.625F);
         if (entityBox.intersects(bb)) {
            collidingBoxes.add(bb);
         }
      }

      if (connect_E) {
         AABB bb = new AABB((double)pos.getX() + (double)0.625F, (double)pos.getY(), (double)pos.getZ() + (double)0.375F, (double)pos.getX() + (double)1.0F, (double)pos.getY() + (double)1.5F, (double)pos.getZ() + (double)0.625F);
         if (entityBox.intersects(bb)) {
            collidingBoxes.add(bb);
         }
      }

   }

   public AABB getShape(BlockState state, BlockGetter world, BlockPos pos) {
      boolean connect_N = this.canConnectBarrierTo(world, pos.north(), Direction.SOUTH);
      boolean connect_S = this.canConnectBarrierTo(world, pos.south(), Direction.NORTH);
      boolean connect_W = this.canConnectBarrierTo(world, pos.west(), Direction.EAST);
      boolean connect_E = this.canConnectBarrierTo(world, pos.east(), Direction.WEST);
      double minX = connect_W ? (double)0.0F : (double)0.375F;
      double maxX = connect_E ? (double)1.0F : (double)0.625F;
      double minZ = connect_N ? (double)0.0F : (double)0.375F;
      double maxZ = connect_S ? (double)1.0F : (double)0.625F;
      return new AABB(minX, (double)0.0F, minZ, maxX, (double)1.0F, maxZ);
   }

   public boolean canPlaceTorchOnTop(BlockState state, BlockGetter world, BlockPos pos) {
      return true;
   }

   public boolean isFaceSturdy(BlockState state, BlockGetter world, BlockPos pos, Direction face, net.minecraft.world.level.block.SupportType type) {
      return face == Direction.UP;
   }
}
