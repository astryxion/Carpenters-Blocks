package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Bed;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.ItemRegistry;
import java.util.Random;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import com.mojang.datafixers.util.Either;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersBed extends BlockCoverable {
   public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
   private static final AABB BED_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.625F, (double)1.0F);

   public BlockCarpentersBed(MapColor material) {
      super(material, 0.4F, net.minecraft.world.level.block.SoundType.WOOD, 0);
      this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
   }

   protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
      builder.add(FACING);
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      return BED_AABB;
   }

   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      return BED_AABB;
   }

   public boolean useShapeForLightOcclusion(BlockState state) {
      return false;
   }

   public boolean isCollisionShapeFullBlock(BlockState state) {
      return false;
   }

   public boolean isBed(BlockState state, BlockGetter world, BlockPos pos, Entity player) {
      return true;
   }

   public boolean isBed(BlockState state, BlockGetter world, BlockPos pos, @Nullable LivingEntity sleeper) {
      return true;
   }

   public boolean onHammerLeftClick(TEBase TE, Player entityPlayer) {
      TE.setPrevDesign();
      TEBase opp = Bed.getOppositeTE(TE);
      if (opp != null) {
         opp.setDesign(TE.getDesign());
         opp.markBlockForUpdate();
      }

      TE.markBlockForUpdate();
      return true;
   }

   public boolean onHammerRightClick(TEBase TE, Player entityPlayer) {
      TEBase opp = Bed.getOppositeTE(TE);
      if (entityPlayer.isShiftKeyDown()) {
         TE.removeDesign();
         if (opp != null) {
            opp.removeDesign();
            opp.markBlockForUpdate();
         }
      } else {
         TE.setNextDesign();
         if (opp != null) {
            opp.setDesign(TE.getDesign());
            opp.markBlockForUpdate();
         }
      }

      TE.markBlockForUpdate();
      return true;
   }

   protected boolean postOnBlockActivated(TEBase TE, Player entityPlayer, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      ItemStack held = entityPlayer.getItemInHand(hand);
      if (!held.isEmpty() && (BlockProperties.isDye(held, false) || BlockProperties.isCover(held) || BlockProperties.isOverlay(held) || BlockProperties.isIlluminator(held))) {
         return false;
      }

      Level world = TE.getLevel();
      BlockPos pos = TE.getBlockPos();
      if (!Bed.isHeadOfBed(TE)) {
         TEBase teOpp = Bed.getOppositeTE(TE);
         if (teOpp != null) {
            pos = teOpp.getBlockPos();
            TE = teOpp;
         }
      }

      net.minecraft.world.attribute.BedRule bedRule = world.environmentAttributes().getDimensionValue(net.minecraft.world.attribute.EnvironmentAttributes.BED_RULE);
      if (!bedRule.destroyOnUse()) {
         if (Bed.isOccupied(TE)) {
            boolean actuallyOccupied = false;

            for(Player entityPlayer2 : world.players()) {
               if (entityPlayer2.isSleeping() && entityPlayer2.getSleepingPos().orElse(null) != null && entityPlayer2.getSleepingPos().orElse(null).equals(pos)) {
                  actuallyOccupied = true;
                  break;
               }
            }

            if (actuallyOccupied) {
               entityPlayer.sendOverlayMessage(Component.translatable("tile.bed.occupied"));
               return true;
            }

            this.setBedOccupied(world, pos, entityPlayer, false);
         }

         Either<Player.BedSleepingProblem, Unit> result = entityPlayer.startSleepInBed((net.minecraft.world.level.block.AbstractBedBlock)Blocks.BED.pick(net.minecraft.world.item.DyeColor.WHITE), world.getBlockState(pos), bedRule, pos);
         if (result.right().isPresent()) {
            this.setBedOccupied(world, pos, entityPlayer, true);
            return true;
         } else {
            Player.BedSleepingProblem problem = result.left().orElse(null);
            if (problem != null && problem.message() != null) {
               entityPlayer.sendOverlayMessage(problem.message());
            }

            return true;
         }
      } else {
         this.destroyBlock(world, pos, false);
         world.explode((Entity)null, (double)pos.getX() + (double)0.5F, (double)pos.getY() + (double)0.5F, (double)pos.getZ() + (double)0.5F, 5.0F, true, net.minecraft.world.level.Level.ExplosionInteraction.TNT);
         return true;
      }
   }

   public void neighborChanged(BlockState state, Level world, BlockPos pos, Block block, BlockPos fromPos) {
      if (!world.isClientSide()) {
         TEBase te = this.getBlockEntity(world, pos);
         if (te != null && Bed.getOppositeTE(te) == null) {
            this.destroyBlock(world, pos, false);
            return;
         }
      }

      super.neighborChanged(state, world, pos, block, fromPos);
   }

   public Item getCloneItemStack(BlockState state, Random rand, int fortune) {
      return ItemRegistry.itemCarpentersBed;
   }

   public ItemStack getItem(Level worldIn, BlockPos pos, BlockState state) {
      return new ItemStack(ItemRegistry.itemCarpentersBed);
   }

   public void setBedOccupied(BlockGetter world, BlockPos pos, Player player, boolean occupied) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Bed.setOccupied(te, occupied);
         TEBase opp = Bed.getOppositeTE(te);
         if (opp != null) {
            Bed.setOccupied(opp, occupied);
         }
      }

   }

   public Direction getBedDirection(BlockState state, BlockGetter world, BlockPos pos) {
      if (state.hasProperty(FACING)) {
         return (Direction)state.getValue(FACING);
      } else {
         TEBase te = this.getBlockEntity(world, pos);
         return te != null ? Bed.getDirection(te).getOpposite() : Direction.NORTH;
      }
   }

   public Direction getBedDirection(BlockState state, net.minecraft.world.level.LevelReader world, BlockPos pos) {
      return this.getBedDirection(state, (BlockGetter)world, pos);
   }

   public boolean isBedFoot(BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      return te != null && !Bed.isHeadOfBed(te);
   }

   public void setBedOccupied(BlockState state, Level world, BlockPos pos, LivingEntity sleeper, boolean occupied) {
      this.setBedOccupied(world, pos, sleeper instanceof Player ? (Player)sleeper : null, occupied);
   }

   public java.util.Optional<net.minecraft.world.phys.Vec3> getRespawnPosition(BlockState state, net.minecraft.world.entity.EntityType<?> type, net.minecraft.world.level.LevelReader level, BlockPos pos, float orientation, @Nullable LivingEntity entity) {
      return java.util.Optional.of(net.minecraft.world.phys.Vec3.atBottomCenterOf(pos));
   }

   public BlockPos getBedSpawnPosition(BlockState state, BlockGetter world, BlockPos pos, @Nullable Player player) {
      if (world instanceof Level) {
         Level w = (Level)world;

         for(int x = -1; x <= 1; ++x) {
            for(int z = -1; z <= 1; ++z) {
               BlockPos target = pos.offset(x, 0, z);
               if (w.getBlockState(target).getCollisionShape(w, target) == null && w.getBlockState(target.above()).getCollisionShape(w, target.above()) == null && w.getBlockState(target.below()).isFaceSturdy(w, target.below(), Direction.UP)) {
                  return target;
               }
            }
         }
      }

      return pos.above();
   }

   public boolean onChiselClick(TEBase te, int side, boolean leftClick) {
      boolean result = super.onChiselClick(te, side, leftClick);
      if (result) {
         TEBase opp = Bed.getOppositeTE(te);
         if (opp != null) {
            opp.setChiselDesign(side, te.getChiselDesign(side));
            opp.markBlockForUpdate();
         }
      }

      return result;
   }
}
