package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.PressurePlate;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.ChatHandler;
import java.util.List;
import java.util.Random;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class BlockCarpentersPressurePlate extends BlockCoverable {
   private static final PressurePlate data = new PressurePlate();
   protected static final AABB PRESSURE_PLATE_AABB = new AABB((double)0.0625F, (double)0.0F, (double)0.0625F, (double)0.9375F, (double)0.0625F, (double)0.9375F);
   protected static final AABB TOUCH_AABB = new AABB(0.125, 0.0, 0.125, 0.875, 0.25, 0.875);

   public BlockCarpentersPressurePlate(MapColor material) {
      super(material);
   }

   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
      return (lvl, pos, st, be) -> {
         this.checkPressed(lvl, pos, st);
      };
   }

   public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
      this.checkPressed(world, pos, state);
   }

   public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
      this.checkPressed(world, pos, state);
   }

   public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
      this.checkPressed(world, pos, state);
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
      te.getLevel().updateNeighborsAt(te.getBlockPos().below(), this);
      if (polarity == 0) {
         ChatHandler.sendMessageToPlayer("message.polarity_pos.name", player);
      } else {
         ChatHandler.sendMessageToPlayer("message.polarity_neg.name", player);
      }

      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int trigger = data.getTriggerEntity(te);
      ++trigger;
      if (trigger > 3) {
         trigger = 0;
      }

      data.setTriggerEntity(te, trigger);
      te.getLevel().updateNeighborsAt(te.getBlockPos(), this);
      te.getLevel().updateNeighborsAt(te.getBlockPos().below(), this);
      if (trigger == 0) {
         ChatHandler.sendMessageToPlayer("message.trigger_player.name", player);
      } else if (trigger == 1) {
         ChatHandler.sendMessageToPlayer("message.trigger_monster.name", player);
      } else if (trigger == 2) {
         ChatHandler.sendMessageToPlayer("message.trigger_animal.name", player);
      } else {
         ChatHandler.sendMessageToPlayer("message.trigger_all.name", player);
      }

      return true;
   }

   public void checkPressed(Level worldIn, BlockPos pos, BlockState state) {
      if (!worldIn.isClientSide()) {
         TEBase te = this.getBlockEntity(worldIn, pos);
         if (te != null) {
            boolean shouldBeOn = this.hasTriggerInBounds(te);
            boolean isOn = this.isPressed(te);
            if (shouldBeOn && !isOn) {
               data.setState(te, 1, true);
               worldIn.updateNeighborsAt(pos, this);
               worldIn.updateNeighborsAt(pos.below(), this);
               worldIn.playSound((Player)null, pos, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON, SoundSource.BLOCKS, 0.3F, 0.8F);
            } else if (!shouldBeOn && isOn) {
               data.setState(te, 0, true);
               worldIn.updateNeighborsAt(pos, this);
               worldIn.updateNeighborsAt(pos.below(), this);
               worldIn.playSound((Player)null, pos, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundSource.BLOCKS, 0.3F, 0.7F);
            }

            if (shouldBeOn) {
               worldIn.scheduleTick(pos, this, this.tickRate(worldIn));
            }
         }
      }

   }

   public void entityInside(Level worldIn, BlockPos pos, BlockState state, Entity entityIn) {
      this.checkPressed(worldIn, pos, state);
   }

   public void tick(Level worldIn, BlockPos pos, BlockState state, Random rand) {
      this.checkPressed(worldIn, pos, state);
   }

   private boolean hasTriggerInBounds(TEBase te) {
      Level world = te.getLevel();
      if (world == null) {
         return false;
      } else {
         AABB aabb = TOUCH_AABB.move(te.getBlockPos());
         List<Entity> entityList = world.getEntities((Entity)null, aabb);

         for(int idx = 0; idx < entityList.size(); ++idx) {
            if (this.canEntityTrigger(te, (Entity)entityList.get(idx))) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean canEntityTrigger(TEBase te, Entity entity) {
      if (entity == null) {
         return false;
      } else {
         int trigger = data.getTriggerEntity(te);
         switch (trigger) {
            case 0:
               return entity instanceof Player;
            case 1:
               return entity instanceof Enemy;
            case 2:
               return entity instanceof Animal && !(entity instanceof Enemy);
            case 3:
            default:
               return true;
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
      return side == Direction.UP ? this.getSignal(blockState, blockAccess, pos, side) : 0;
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      return PRESSURE_PLATE_AABB;
   }

   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      return PRESSURE_PLATE_AABB;
   }

   public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(worldIn, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         data.setDirection(te, Direction.UP);
      }

   }
}

