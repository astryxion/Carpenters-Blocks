package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.DaylightSensor;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersDaylightSensor;
import com.astryxion.carpentersblocks.util.handler.ChatHandler;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersDaylightSensor extends BlockCoverable {
   private static final DaylightSensor data = new DaylightSensor();
   private static final AABB AABB_UP = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.25F, (double)1.0F);
   private static final AABB AABB_DOWN = new AABB((double)0.0F, (double)0.75F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
   private static final AABB AABB_NORTH = new AABB((double)0.0F, (double)0.0F, (double)0.75F, (double)1.0F, (double)1.0F, (double)1.0F);
   private static final AABB AABB_SOUTH = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.25F);
   private static final AABB AABB_WEST = new AABB((double)0.75F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
   private static final AABB AABB_EAST = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)0.25F, (double)1.0F, (double)1.0F);
   private final ThreadLocal<Direction> placementFacing = new ThreadLocal();

   public BlockCarpentersDaylightSensor(MapColor material) {
      super(material);
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new TECarpentersDaylightSensor(pos, state);
   }

   public boolean isSignalSource(BlockState state) {
      return true;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int polarity = data.getPolarity(te) == 0 ? 1 : 0;
      data.setPolarity(te, polarity);
      te.getLevel().updateNeighborsAt(te.getBlockPos(), this);
      te.markBlockForUpdate();
      if (polarity == 0) {
         ChatHandler.sendMessageToPlayer("message.polarity_pos.name", player);
      } else {
         ChatHandler.sendMessageToPlayer("message.polarity_neg.name", player);
      }

      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      int sensitivity = data.setNextSensitivity(te);
      te.getLevel().updateNeighborsAt(te.getBlockPos(), this);
      te.markBlockForUpdate();
      switch (sensitivity) {
         case 0:
            ChatHandler.sendMessageToPlayer("message.sensitivity_sleep.name", player);
            break;
         case 1:
            ChatHandler.sendMessageToPlayer("message.sensitivity_monsters.name", player);
            break;
         case 2:
            ChatHandler.sendMessageToPlayer("message.sensitivity_dynamic.name", player);
      }

      return true;
   }

   public boolean rotateBlock(Level world, BlockPos pos, Direction axis) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         Direction dir = data.getDirection(te);
         Direction[] dirs = Direction.values();
         int next = (dir.ordinal() + 1) % dirs.length;
         data.setDirection(te, dirs[next]);
         te.markBlockForUpdate();
         world.updateNeighborsAt(pos, this);
         return true;
      } else {
         return false;
      }
   }

   public int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
      TEBase te = this.getBlockEntity(blockAccess, pos);
      if (te != null && blockAccess instanceof Level) {
         Level world = (Level)blockAccess;
         int light = world.getBrightness(LightLayer.SKY, pos) - world.getSkyDarken();
         float sunAngle = world.getSunAngle(1.0F);
         if (sunAngle < (float)Math.PI) {
            sunAngle += (0.0F - sunAngle) * 0.2F;
         } else {
            sunAngle += (((float)Math.PI * 2F) - sunAngle) * 0.2F;
         }

         light = Math.round((float)light * Mth.cos(sunAngle));
         light = Mth.clamp(light, 0, 15);
         if (data.getPolarity(te) == 1) {
            light = 15 - light;
         }

         return light;
      } else {
         return 0;
      }
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase te = this.getBlockEntity(source, pos);
      if (te != null) {
         Direction dir = data.getDirection(te);
         switch (dir) {
            case DOWN:
               return AABB_DOWN;
            case UP:
               return AABB_UP;
            case NORTH:
               return AABB_NORTH;
            case SOUTH:
               return AABB_SOUTH;
            case WEST:
               return AABB_WEST;
            case EAST:
               return AABB_EAST;
         }
      }

      return AABB_UP;
   }

   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      return this.getShape(blockState, worldIn, pos);
   }

   public BlockState getStateForPlacement(Level worldIn, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer) {
      this.placementFacing.set(facing);
      return this.defaultBlockState();
   }

   public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(worldIn, pos, state, placer, stack);
      TEBase te = this.getBlockEntity(worldIn, pos);
      if (te != null) {
         Direction f = (Direction)this.placementFacing.get();
         if (f == null) {
            f = Direction.UP;
         }

         data.setDirection(te, f);
         te.markBlockForUpdate();
         this.placementFacing.remove();
      }

   }
}

