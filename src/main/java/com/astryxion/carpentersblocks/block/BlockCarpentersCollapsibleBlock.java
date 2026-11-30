package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Collapsible;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.collapsible.CollapsibleUtil;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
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
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersCollapsibleBlock extends BlockCoverable {
   public BlockCarpentersCollapsibleBlock(MapColor material) {
      super(material);
   }

   public boolean useShapeForLightOcclusion(BlockState state) {
      return false;
   }

   public boolean isCollisionShapeFullBlock(BlockState state) {
      return false;
   }

   public boolean isSideSolid(BlockState base_state, BlockGetter world, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(world, pos);
      return te != null ? Collapsible.isSideSolid(te, side) : false;
   }

   public boolean onHammerRightClick(TEBase te, Player player, Direction side) {
      int stepOffset = Collapsible.INSTANCE.isPositive(te) ? 1 : -1;
      int quad = Collapsible.getQuad((double)EventHandler.hitX, (double)EventHandler.hitZ);
      int depth = Collapsible.getQuadDepth(te, quad);
      Collapsible.setQuadDepth(te, quad, depth + stepOffset, false);
      this.smoothAdjacentCollapsibles(te, quad);
      te.markBlockForUpdate();
      return true;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int stepOffset = Collapsible.INSTANCE.isPositive(te) ? -1 : 1;
      int quad = Collapsible.getQuad((double)EventHandler.hitX, (double)EventHandler.hitZ);
      int depth = Collapsible.getQuadDepth(te, quad);
      Collapsible.setQuadDepth(te, quad, depth + stepOffset, false);
      this.smoothAdjacentCollapsibles(te, quad);
      te.markBlockForUpdate();
      return true;
   }

   private void smoothAdjacentCollapsibles(TEBase te, int src_quadrant) {
      Collapsible data = Collapsible.INSTANCE;
      Level world = te.getLevel();
      BlockPos pos = te.getBlockPos();
      TEBase te_XN = BlockProperties.getBlockEntity(this, world, pos.west());
      TEBase te_XP = BlockProperties.getBlockEntity(this, world, pos.east());
      TEBase te_ZN = BlockProperties.getBlockEntity(this, world, pos.north());
      TEBase te_ZP = BlockProperties.getBlockEntity(this, world, pos.south());
      TEBase te_XZNN = BlockProperties.getBlockEntity(this, world, pos.north().west());
      TEBase te_XZNP = BlockProperties.getBlockEntity(this, world, pos.south().west());
      TEBase te_XZPN = BlockProperties.getBlockEntity(this, world, pos.north().east());
      TEBase te_XZPP = BlockProperties.getBlockEntity(this, world, pos.south().east());
      int depth = Collapsible.getQuadDepth(te, src_quadrant);
      switch (src_quadrant) {
         case 0:
            if (te_ZN != null && data.match(te, te_ZN)) {
               Collapsible.setQuadDepth(te_ZN, 1, depth, true);
            }

            if (te_XZNN != null && data.match(te, te_XZNN)) {
               Collapsible.setQuadDepth(te_XZNN, 3, depth, true);
            }

            if (te_XN != null && data.match(te, te_XN)) {
               Collapsible.setQuadDepth(te_XN, 2, depth, true);
            }
            break;
         case 1:
            if (te_XN != null && data.match(te, te_XN)) {
               Collapsible.setQuadDepth(te_XN, 3, depth, true);
            }

            if (te_XZNP != null && data.match(te, te_XZNP)) {
               Collapsible.setQuadDepth(te_XZNP, 2, depth, true);
            }

            if (te_ZP != null && data.match(te, te_ZP)) {
               Collapsible.setQuadDepth(te_ZP, 0, depth, true);
            }
            break;
         case 2:
            if (te_XP != null && data.match(te, te_XP)) {
               Collapsible.setQuadDepth(te_XP, 0, depth, true);
            }

            if (te_XZPN != null && data.match(te, te_XZPN)) {
               Collapsible.setQuadDepth(te_XZPN, 1, depth, true);
            }

            if (te_ZN != null && data.match(te, te_ZN)) {
               Collapsible.setQuadDepth(te_ZN, 3, depth, true);
            }
            break;
         case 3:
            if (te_ZP != null && data.match(te, te_ZP)) {
               Collapsible.setQuadDepth(te_ZP, 2, depth, true);
            }

            if (te_XZPP != null && data.match(te, te_XZPP)) {
               Collapsible.setQuadDepth(te_XZPP, 0, depth, true);
            }

            if (te_XP != null && data.match(te, te_XP)) {
               Collapsible.setQuadDepth(te_XP, 1, depth, true);
            }
      }

   }

   public BlockState getStateForPlacement(Level world, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer, InteractionHand hand) {
      EventHandler.hitX = hitX;
      EventHandler.hitY = hitY;
      EventHandler.hitZ = hitZ;
      EventHandler.eventFace = facing != null ? facing.get3DDataValue() : 1;
      return this.defaultBlockState();
   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Direction facing = Direction.UP;
         if (EventHandler.eventFace == 0 || EventHandler.eventFace > 1 && EventHandler.hitY > 0.5F) {
            facing = Direction.DOWN;
         }

         Collapsible.INSTANCE.setDirection(te, facing);
         if (!placer.isShiftKeyDown()) {
            int MIN_HEIGHT = 0;
            int MAX_HEIGHT = 16;
            int x = pos.getX();
            int y = pos.getY();
            int z = pos.getZ();
            int xn = this.scanX(world, x, y, z, -1, 16);
            int xp = this.scanX(world, x, y, z, 1, 16);
            int zn = this.scanZ(world, x, y, z, -1, 16);
            int zp = this.scanZ(world, x, y, z, 1, 16);
            TEBase te_XN = BlockProperties.getBlockEntity(this, world, new BlockPos(xn, y, z));
            TEBase te_XP = BlockProperties.getBlockEntity(this, world, new BlockPos(xp, y, z));
            TEBase te_ZN = BlockProperties.getBlockEntity(this, world, new BlockPos(x, y, zn));
            TEBase te_ZP = BlockProperties.getBlockEntity(this, world, new BlockPos(x, y, zp));
            int height_XZNN = 0;
            int height_XZPN = 0;
            int height_XZPP = 0;
            int height_XZNP = 0;
            Collapsible data = Collapsible.INSTANCE;
            int hxn1;
            int hxn2;
            if (te_XN != null && data.match(te, te_XN)) {
               hxn1 = Collapsible.getQuadDepth(te_XN, 2);
               hxn2 = Collapsible.getQuadDepth(te_XN, 3);
            } else {
               hxn1 = hxn2 = getBlockHeight(world, new BlockPos(xn, y, z));
            }

            int hxp1;
            int hxp2;
            if (te_XP != null && data.match(te, te_XP)) {
               hxp1 = Collapsible.getQuadDepth(te_XP, 0);
               hxp2 = Collapsible.getQuadDepth(te_XP, 1);
            } else {
               hxp1 = hxp2 = getBlockHeight(world, new BlockPos(xp, y, z));
            }

            int hzn1;
            int hzn2;
            if (te_ZN != null && data.match(te, te_ZN)) {
               hzn1 = Collapsible.getQuadDepth(te_ZN, 1);
               hzn2 = Collapsible.getQuadDepth(te_ZN, 3);
            } else {
               hzn1 = hzn2 = getBlockHeight(world, new BlockPos(x, y, zn));
            }

            int hzp1;
            int hzp2;
            if (te_ZP != null && data.match(te, te_ZP)) {
               hzp1 = Collapsible.getQuadDepth(te_ZP, 0);
               hzp2 = Collapsible.getQuadDepth(te_ZP, 2);
            } else {
               hzp1 = hzp2 = getBlockHeight(world, new BlockPos(x, y, zp));
            }

            int xdist = x - xn;
            double dx1 = (double)(hxp1 - hxn1) / (double)(xp - xn - 1);
            double dx2 = (double)(hxp2 - hxn2) / (double)(xp - xn - 1);
            height_XZNN = Math.max(height_XZNN, (int)((double)hxn1 + dx1 * (double)(xdist - 1)));
            height_XZNP = Math.max(height_XZNP, (int)((double)hxn2 + dx2 * (double)(xdist - 1)));
            height_XZPN = Math.max(height_XZPN, (int)((double)hxn1 + dx1 * (double)xdist));
            height_XZPP = Math.max(height_XZPP, (int)((double)hxn2 + dx2 * (double)xdist));
            int zdist = z - zn;
            double dz1 = (double)(hzp1 - hzn1) / (double)(zp - zn - 1);
            double dz2 = (double)(hzp2 - hzn2) / (double)(zp - zn - 1);
            height_XZNN = Math.max(height_XZNN, (int)((double)hzn1 + dz1 * (double)(zdist - 1)));
            height_XZNP = Math.max(height_XZNP, (int)((double)hzn1 + dz1 * (double)zdist));
            height_XZPN = Math.max(height_XZPN, (int)((double)hzn2 + dz2 * (double)(zdist - 1)));
            height_XZPP = Math.max(height_XZPP, (int)((double)hzn2 + dz2 * (double)zdist));
            Collapsible.setQuadDepth(te, 0, height_XZNN, false);
            Collapsible.setQuadDepth(te, 1, height_XZNP, false);
            Collapsible.setQuadDepth(te, 3, height_XZPP, false);
            Collapsible.setQuadDepth(te, 2, height_XZPN, false);

            for(int quad = 0; quad < 4; ++quad) {
               this.smoothAdjacentCollapsibles(te, quad);
            }
         } else {
            Collapsible.setQuadDepth(te, 0, 16, false);
            Collapsible.setQuadDepth(te, 1, 16, false);
            Collapsible.setQuadDepth(te, 3, 16, false);
            Collapsible.setQuadDepth(te, 2, 16, false);
         }

         te.markBlockForUpdate();
      }
   }

   private boolean isSlopeBoundary(Level world, int x, int y, int z) {
      BlockPos targetPos = new BlockPos(x, y, z);
      TEBase te = BlockProperties.getBlockEntity(this, world, targetPos);
      if (te != null) {
         return true;
      } else {
         return world.getBlockState(targetPos).is(net.minecraft.tags.BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP) || !world.getBlockState(targetPos.below()).is(net.minecraft.tags.BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP);
      }
   }

   private int scanX(Level world, int x, int y, int z, int dir, int maxDist) {
      for(int nx = x + dir; nx != x + maxDist * dir; nx += dir) {
         if (this.isSlopeBoundary(world, nx, y, z)) {
            return nx;
         }
      }

      return x + dir;
   }

   private int scanZ(Level world, int x, int y, int z, int dir, int maxDist) {
      for(int nz = z + dir; nz != z + maxDist * dir; nz += dir) {
         if (this.isSlopeBoundary(world, x, y, nz)) {
            return nz;
         }
      }

      return z + dir;
   }

   private static int getBlockHeight(Level world, BlockPos pos) {
      BlockState state = world.getBlockState(pos);
      if (!state.is(net.minecraft.tags.BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP)) {
         return 0;
      } else {
         net.minecraft.world.phys.shapes.VoxelShape shape = state.getCollisionShape(world, pos);
         if (shape.isEmpty()) {
            shape = state.getShape(world, pos);
         }
         AABB bb = shape.isEmpty() ? null : shape.bounds();
         return bb == null ? 0 : (int)(bb.maxY * (double)16.0F);
      }
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase te = this.getBlockEntity(source, pos);
      if (te != null) {
         float maxDepth = Math.max(0.0625F, CollapsibleUtil.getBoundsMaxDepth(te));
         return Collapsible.INSTANCE.isPositive(te) ? new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)maxDepth, (double)1.0F) : new AABB((double)0.0F, (double)1.0F - (double)maxDepth, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
      } else {
         return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      }
   }

   public void addCollisionBoxToList(BlockState state, Level worldIn, BlockPos pos, AABB entityBox, List<AABB> collidingBoxes, @Nullable Entity entityIn, boolean isActualState) {
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         for(int quad = 0; quad < 4; ++quad) {
            float[] bounds = CollapsibleUtil.genBounds(te, quad);
            AABB colBox = new AABB((double)((float)pos.getX() + bounds[0]), (double)((float)pos.getY() + bounds[1]), (double)((float)pos.getZ() + bounds[2]), (double)((float)pos.getX() + bounds[3]), (double)((float)pos.getY() + bounds[4]), (double)((float)pos.getZ() + bounds[5]));
            if (entityBox.intersects(colBox)) {
               collidingBoxes.add(colBox);
            }
         }
      } else {
         super.addCollisionBoxToList(state, worldIn, pos, entityBox, collidingBoxes, entityIn, isActualState);
      }

   }

   public HitResult clip(BlockState blockState, Level worldIn, BlockPos pos, Vec3 start, Vec3 end) {
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         HitResult finalTrace = null;
         double maxDist = (double)0.0F;

         for(int quad = 0; quad < 4; ++quad) {
            float[] bounds = CollapsibleUtil.genBounds(te, quad);
            AABB aabb = new AABB((double)bounds[0], (double)bounds[1], (double)bounds[2], (double)bounds[3], (double)bounds[4], (double)bounds[5]);
            HitResult traceResult = this.rayTrace(pos, start, end, aabb);
            if (traceResult != null) {
               double currDist = traceResult.getLocation().distanceToSqr(end);
               if (currDist > maxDist) {
                  finalTrace = traceResult;
                  maxDist = currDist;
               }
            }
         }

         if (finalTrace != null) {
            return finalTrace;
         }
      }

      return super.clip(blockState, worldIn, pos, start, end);
   }
}
