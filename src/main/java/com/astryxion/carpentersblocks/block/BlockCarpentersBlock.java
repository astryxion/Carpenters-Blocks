package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Slab;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersBlock extends BlockCoverable {
   private static final Slab data = new Slab();
   public static final AABB[] BOUNDS = new AABB[]{new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F), new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)1.0F, (double)1.0F), new AABB((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F), new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)1.0F), new AABB((double)0.0F, (double)0.5F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F), new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.5F), new AABB((double)0.0F, (double)0.0F, (double)0.5F, (double)1.0F, (double)1.0F, (double)1.0F)};

   public BlockCarpentersBlock(MapColor material) {
      super(material);
   }

   public int getLightBlock(BlockState state, BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null && data.isCollisionShapeFullBlock(te)) {
         if (te.hasAttribute(TEBase.ATTR_COVER[6])) {
            ItemStack cover = BlockProperties.getCover(te, 6);
            Block b = BlockProperties.toBlock(cover);
            if (b != Blocks.AIR && !(b instanceof BlockCoverable)) {
               BlockState coverState = b.defaultBlockState();
               return coverState.getLightBlock(world, pos);
            }
         }

         return 255;
      } else {
         return super.getLightBlock(state, world, pos);
      }
   }

   public boolean onHammerRightClick(TEBase te, Player player, Direction side) {
      if (data.isCollisionShapeFullBlock(te)) {
         data.setDirection(te, side.getOpposite());
      } else {
         data.setFullCube(te);
      }

      te.markBlockForUpdate();
      return true;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      return this.onHammerRightClick(te, player, Direction.UP);
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase te = this.getBlockEntity(source, pos);
      if (te != null) {
         int d = te.getData();
         if (d >= 0 && d < BOUNDS.length) {
            return BOUNDS[d];
         }
      }

      return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
   }

   public boolean canCoverSide(TEBase te, Level world, BlockPos pos, int side) {
      return side == 6 || FeatureRegistry.enableSideCovers;
   }

   public boolean isSideSolid(BlockState base_state, BlockGetter world, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null && this.isBlockSolid(world, pos)) {
         int data = te.getData();
         if (data == Slab.BLOCK_FULL) {
            return true;
         } else if (data == Slab.SLAB_Y_NEG && side == Direction.DOWN) {
            return true;
         } else if (data == Slab.SLAB_Y_POS && side == Direction.UP) {
            return true;
         } else if (data == Slab.SLAB_Z_NEG && side == Direction.NORTH) {
            return true;
         } else if (data == Slab.SLAB_Z_POS && side == Direction.SOUTH) {
            return true;
         } else if (data == Slab.SLAB_X_NEG && side == Direction.WEST) {
            return true;
         } else {
            return data == Slab.SLAB_X_POS && side == Direction.EAST;
         }
      } else {
         return false;
      }
   }
}

