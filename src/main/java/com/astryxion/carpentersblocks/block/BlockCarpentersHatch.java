package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Hatch;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.ChatHandler;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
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
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersHatch extends BlockCoverable {
   protected static final AABB HATCH_BOTTOM_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.1875F, (double)1.0F);
   protected static final AABB HATCH_TOP_AABB = new AABB((double)0.0F, (double)0.8125F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
   protected static final AABB HATCH_OPEN_NORTH_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F);
   protected static final AABB HATCH_OPEN_SOUTH_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.1875F);
   protected static final AABB HATCH_OPEN_WEST_AABB = new AABB((double)0.8125F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
   protected static final AABB HATCH_OPEN_EAST_AABB = new AABB((double)0.0F, (double)0.0F, (double)0.0F, (double)0.1875F, (double)1.0F, (double)1.0F);

   public BlockCarpentersHatch(MapColor material) {
      super(material);
   }

   public boolean isOpen(TEBase te) {
      return Hatch.getState(te) == 1;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      if (!te.getLevel().isClientSide()) {
         int dir = (Hatch.getDir(te) + 1) % 4;
         Hatch.setDir(te, dir);
         te.markBlockForUpdate();
      }

      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      if (!player.isShiftKeyDown()) {
         int type = (Hatch.getType(te) + 1) % 5;
         Hatch.setType(te, type);
      } else {
         int rigidity = Hatch.getRigidity(te) == 0 ? 1 : 0;
         Hatch.setRigidity(te, rigidity);
         switch (rigidity) {
            case 0:
               ChatHandler.sendMessageToPlayer("message.activation_wood.name", player);
               break;
            case 1:
               ChatHandler.sendMessageToPlayer("message.activation_iron.name", player);
         }
      }

      te.markBlockForUpdate();
      return true;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (Hatch.getRigidity(te) == 0) {
         this.toggleHatch(te);
         return true;
      } else {
         return false;
      }
   }

   public void toggleHatch(TEBase te) {
      boolean open = this.isOpen(te);
      Hatch.setState(te, open ? 0 : 1);
      Level world = te.getLevel();
      boolean isIron = Hatch.getRigidity(te) == 1;
      SoundEvent sound = isIron ? (open ? SoundEvents.IRON_TRAPDOOR_CLOSE : SoundEvents.IRON_TRAPDOOR_OPEN) : (open ? SoundEvents.WOODEN_TRAPDOOR_CLOSE : SoundEvents.WOODEN_TRAPDOOR_OPEN);
      world.playSound((Player)null, te.getBlockPos(), sound, SoundSource.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
      te.markBlockForUpdate();
   }

   public void neighborChanged(BlockState state, Level worldIn, BlockPos pos, Block blockIn, BlockPos fromPos) {
      if (!worldIn.isClientSide()) {
         TEBase te = this.getBlockEntity(worldIn, pos);
         if (te != null) {
            boolean powered = worldIn.hasNeighborSignal(pos);
            boolean open = this.isOpen(te);
            if (powered && !open) {
               this.toggleHatch(te);
            } else if (!powered && open) {
               this.toggleHatch(te);
            }
         }
      }

   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase te = this.getBlockEntity(source, pos);
      if (te != null) {
         if (this.isOpen(te)) {
            int dir = Hatch.getDir(te);
            switch (dir) {
               case 0:
                  return HATCH_OPEN_NORTH_AABB;
               case 1:
                  return HATCH_OPEN_SOUTH_AABB;
               case 2:
                  return HATCH_OPEN_WEST_AABB;
               case 3:
                  return HATCH_OPEN_EAST_AABB;
               default:
                  return HATCH_BOTTOM_AABB;
            }
         } else {
            return Hatch.getBlockPos(te) == 1 ? HATCH_TOP_AABB : HATCH_BOTTOM_AABB;
         }
      } else {
         return HATCH_BOTTOM_AABB;
      }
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
         Direction eventFacing = Direction.from3DDataValue(EventHandler.eventFace);
         Direction hingeFacing;
         int position;
         if (eventFacing.getAxis().isHorizontal()) {
            hingeFacing = eventFacing;
            position = EventHandler.hitY > 0.5F ? 1 : 0;
         } else {
            hingeFacing = placer.getDirection().getOpposite();
            position = eventFacing == Direction.UP ? 0 : 1;
         }

         int dir = 0;
         switch (hingeFacing) {
            case SOUTH:
               dir = 1;
               break;
            case WEST:
               dir = 2;
               break;
            case EAST:
               dir = 3;
               break;
            default:
               dir = 0;
         }

         Hatch.setDir(te, dir);
         Hatch.set(te, position);
      }

   }
}

