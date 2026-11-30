package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Torch;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersTorch;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class BlockCarpentersTorch extends BlockCoverable {
   private static final Torch data = new Torch();
   public static final EnumProperty<Direction> FACING = EnumProperty.create("facing", Direction.class, (facing) -> facing != Direction.DOWN);
   protected static final AABB STANDING_AABB = new AABB(0.4, (double)0.0F, 0.4, 0.6, 0.6, 0.6);
   protected static final AABB TORCH_NORTH_AABB = new AABB(0.35, 0.2, 0.7, 0.65, 0.8, (double)1.0F);
   protected static final AABB TORCH_SOUTH_AABB = new AABB(0.35, 0.2, (double)0.0F, 0.65, 0.8, 0.3);
   protected static final AABB TORCH_WEST_AABB = new AABB(0.7, 0.2, 0.35, (double)1.0F, 0.8, 0.65);
   protected static final AABB TORCH_EAST_AABB = new AABB((double)0.0F, 0.2, 0.35, 0.3, 0.8, 0.65);
   protected static final AABB LANTERN_UP_AABB = new AABB((double)0.1875F, (double)0.0F, (double)0.1875F, (double)0.8125F, (double)0.9375F, (double)0.8125F);
   protected static final AABB LANTERN_NORTH_AABB = new AABB((double)0.1875F, (double)0.25F, (double)0.1875F, (double)0.8125F, (double)0.9375F, (double)1.0F);
   protected static final AABB LANTERN_SOUTH_AABB = new AABB((double)0.1875F, (double)0.25F, (double)0.0F, (double)0.8125F, (double)0.9375F, (double)0.8125F);
   protected static final AABB LANTERN_WEST_AABB = new AABB((double)0.1875F, (double)0.25F, (double)0.1875F, (double)1.0F, (double)0.9375F, (double)0.8125F);
   protected static final AABB LANTERN_EAST_AABB = new AABB((double)0.0F, (double)0.25F, (double)0.1875F, (double)0.8125F, (double)0.9375F, (double)0.8125F);

   public BlockCarpentersTorch(MapColor material) {
      super(material, 0.2F, net.minecraft.world.level.block.SoundType.WOOD, 14);
      this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.UP));
   }

   protected void createBlockStateDefinition(net.minecraft.world.level.block.state.StateDefinition.Builder<Block, BlockState> builder) {
      builder.add(FACING);
   }

   public BlockState getStateFromMeta(int meta) {
      Direction facing = Direction.from3DDataValue(meta);
      if (facing == Direction.DOWN) {
         facing = Direction.UP;
      }

      return this.defaultBlockState().setValue(FACING, facing);
   }

   public int getMetaFromState(BlockState state) {
      return ((Direction)state.getValue(FACING)).get3DDataValue();
   }

   public float getShadeBrightness(BlockState state) {
      return 1.0F;
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new TECarpentersTorch(pos, state);
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int t = data.getType(te);
      ++t;
      if (t > 1) {
         t = 0;
      }

      data.setType(te, t);
      te.markBlockForUpdate();
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int t = data.getType(te);
      --t;
      if (t < 0) {
         t = 1;
      }

      data.setType(te, t);
      te.markBlockForUpdate();
      return true;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      ItemStack held = player.getItemInHand(hand);
      if (!held.isEmpty() && (held.getItem() == Items.FLINT_AND_STEEL || BlockProperties.toBlock(held) == this || BlockProperties.toBlock(held) == Blocks.TORCH) && data.getState(te) != Torch.State.LIT) {
         data.setState(te, Torch.State.LIT);
         te.markBlockForUpdate();
         return true;
      } else {
         return super.postOnBlockActivated(te, player, hand, facing, hitX, hitY, hitZ);
      }
   }

   public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext ctx) {
      Level worldIn = ctx.getLevel();
      BlockPos pos = ctx.getClickedPos();
      if (ctx.getClickedFace() == Direction.UP && this.canPlaceAt(worldIn, pos, Direction.UP)) {
         return this.defaultBlockState().setValue(FACING, Direction.UP);
      } else {
         for(Direction look : ctx.getNearestLookingDirections()) {
            if (look == Direction.UP) {
               if (this.canPlaceAt(worldIn, pos, Direction.UP)) {
                  return this.defaultBlockState().setValue(FACING, Direction.UP);
               }
            } else if (look != Direction.DOWN) {
               Direction attach = look.getOpposite();
               if (this.canPlaceAt(worldIn, pos, attach)) {
                  return this.defaultBlockState().setValue(FACING, attach);
               }
            }
         }

         return this.canPlaceAt(worldIn, pos, Direction.UP) ? this.defaultBlockState().setValue(FACING, Direction.UP) : null;
      }
   }

   public BlockState getStateForPlacement(Level worldIn, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer) {
      if (facing == Direction.UP && this.canPlaceAt(worldIn, pos, Direction.UP)) {
         return this.defaultBlockState().setValue(FACING, Direction.UP);
      } else if (facing != Direction.DOWN && this.canPlaceAt(worldIn, pos, facing)) {
         return this.defaultBlockState().setValue(FACING, facing);
      } else {
         if (this.canPlaceAt(worldIn, pos, Direction.UP)) {
            return this.defaultBlockState().setValue(FACING, Direction.UP);
         }

         for(Direction f : Direction.values()) {
            if (f != Direction.DOWN && this.canPlaceAt(worldIn, pos, f)) {
               return this.defaultBlockState().setValue(FACING, f);
            }
         }

         return this.defaultBlockState().setValue(FACING, Direction.UP);
      }
   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Direction facing = (Direction)state.getValue(FACING);
         data.setDirection(te, facing);
      }

   }

   public AABB getShape(BlockState state, BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Direction facing = data.getDirection(te);
         if (data.getType(te) == 1) {
            switch (facing) {
               case NORTH:
                  return LANTERN_NORTH_AABB;
               case SOUTH:
                  return LANTERN_SOUTH_AABB;
               case WEST:
                  return LANTERN_WEST_AABB;
               case EAST:
                  return LANTERN_EAST_AABB;
               default:
                  return LANTERN_UP_AABB;
            }
         } else {
            switch (facing) {
               case NORTH:
                  return TORCH_NORTH_AABB;
               case SOUTH:
                  return TORCH_SOUTH_AABB;
               case WEST:
                  return TORCH_WEST_AABB;
               case EAST:
                  return TORCH_EAST_AABB;
               default:
                  return STANDING_AABB;
            }
         }
      } else {
         return STANDING_AABB;
      }
   }

   @Nullable
   public AABB getCollisionShape(BlockState blockState, BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      return te != null && data.getType(te) == 1 ? this.getShape(blockState, world, pos) : null;
   }

   public boolean canSurvive(Level worldIn, BlockPos pos) {
      for(Direction facing : Direction.values()) {
         if (facing != Direction.DOWN && this.canPlaceAt(worldIn, pos, facing)) {
            return true;
         }
      }

      return false;
   }

   private boolean canPlaceAt(Level worldIn, BlockPos pos, Direction facing) {
      BlockPos offset = pos.relative(facing.getOpposite());
      BlockState state = worldIn.getBlockState(offset);
      if (facing == Direction.UP) {
         return state.isFaceSturdy(worldIn, offset, Direction.UP) || state.is(net.minecraft.tags.BlockTags.FENCES) || state.is(net.minecraft.tags.BlockTags.WALLS) || state.getBlock() instanceof BlockCarpentersBarrier;
      } else {
         return state.isFaceSturdy(worldIn, offset, facing) && !(state.getBlock() instanceof BlockCarpentersGate) && !(state.getBlock() instanceof BlockCarpentersBarrier);
      }
   }

   public void neighborChanged(BlockState state, Level worldIn, BlockPos pos, Block blockIn, BlockPos fromPos) {
      if (!worldIn.isClientSide()) {
         TEBase te = this.getBlockEntity(worldIn, pos);
         if (te != null) {
            Direction facing = data.getDirection(te);
            if (!this.canPlaceAt(worldIn, pos, facing)) {
               this.destroyBlock(worldIn, pos, true);
            }
         }
      }

   }

   public boolean isRandomlyTicking(BlockState state) {
      return true;
   }

   public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
      if (!world.isClientSide()) {
         TEBase te = this.getBlockEntity(world, pos);
         if (te != null && data.getType(te) == Torch.TYPE_VANILLA) {
            boolean isWet = world.isRainingAt(pos);
            boolean canDropState = FeatureRegistry.enableTorchWeatherEffects;
            switch (data.getState(te)) {
               case LIT:
                  if (canDropState && isWet) {
                     data.setState(te, Torch.State.SMOLDERING);
                  }
                  break;
               case SMOLDERING:
                  if (canDropState && isWet) {
                     data.setState(te, Torch.State.UNLIT);
                  } else {
                     data.setState(te, Torch.State.LIT);
                  }
                  break;
               case UNLIT:
                  if (!canDropState || !isWet) {
                     data.setState(te, Torch.State.SMOLDERING);
                  }
                  break;
               default:
            }
         }
      }
   }

   @OnlyIn(Dist.CLIENT)
   public void animateTick(BlockState stateIn, Level worldIn, BlockPos pos, RandomSource rand) {
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         Torch.State torchState = data.getState(te);
         if (torchState != Torch.State.UNLIT) {
            double[] head = data.getHeadCoordinates(te);
            worldIn.addParticle(ParticleTypes.SMOKE, head[0], head[1], head[2], (double)0.0F, (double)0.0F, (double)0.0F);
            if (torchState == Torch.State.LIT) {
               worldIn.addParticle(ParticleTypes.FLAME, head[0], head[1], head[2], (double)0.0F, (double)0.0F, (double)0.0F);
            }
         }
      }

      super.animateTick(stateIn, worldIn, pos, rand);
   }
}
