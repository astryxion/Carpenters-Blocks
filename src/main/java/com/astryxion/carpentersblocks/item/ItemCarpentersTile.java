package com.astryxion.carpentersblocks.item;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class ItemCarpentersTile extends ItemCarpenters {
   public ItemCarpentersTile() {
      super(new net.minecraft.world.item.Item.Properties());
   }

   public InteractionResult useOn(Player player, Level world, BlockPos pos, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      ItemStack itemStack = player.getItemInHand(hand);
      if (world.isClientSide()) {
         return InteractionResult.SUCCESS;
      } else {
         BlockPos offsetPos = pos.relative(facing);
         if (!player.mayUseItemAt(offsetPos, facing, itemStack)) {
            return InteractionResult.FAIL;
         } else {
            Direction offset_side = this.getOffsetSide(facing, hitX, hitY, hitZ);
            EntityCarpentersTile entity = new EntityCarpentersTile(player, world, offsetPos.getX(), offsetPos.getY(), offsetPos.getZ(), facing, offset_side, player.isShiftKeyDown());
            if (entity.onValidSurface()) {
               for(EntityCarpentersTile other : world.getEntitiesOfClass(EntityCarpentersTile.class, entity.getBoundingBox())) {
                  if (other.getDirection() == facing) {
                     return InteractionResult.FAIL;
                  }
               }

               world.addFreshEntity(entity);
               entity.playTileSound();
               if (!player.getAbilities().instabuild) {
                  itemStack.shrink(1);
               }

               return InteractionResult.SUCCESS;
            } else {
               return InteractionResult.PASS;
            }
         }
      }
   }

   private Direction getOffsetSide(Direction side, float hitX, float hitY, float hitZ) {
      Direction offset_side = null;
      float ratio = 0.2F;
      float invert_ratio = 1.0F - ratio;
      boolean center_clicked = hitX > ratio && hitX < invert_ratio && hitZ > ratio && hitZ < invert_ratio || hitX > ratio && hitX < invert_ratio && hitY > ratio && hitY < invert_ratio || hitZ > ratio && hitZ < invert_ratio && hitY > ratio && hitY < invert_ratio;
      if (!center_clicked) {
         switch (side) {
            case DOWN:
            case UP:
               if (hitZ < 1.0F - hitX && hitZ < hitX) {
                  offset_side = Direction.NORTH;
               } else if (hitZ > 1.0F - hitX && hitZ > hitX) {
                  offset_side = Direction.SOUTH;
               } else if (hitX < 1.0F - hitZ && hitX < hitZ) {
                  offset_side = Direction.WEST;
               } else {
                  offset_side = Direction.EAST;
               }
               break;
            case NORTH:
            case SOUTH:
               if (hitX < 1.0F - hitY && hitX < hitY) {
                  offset_side = Direction.WEST;
               } else if (hitX > 1.0F - hitY && hitX > hitY) {
                  offset_side = Direction.EAST;
               } else if (hitY < 1.0F - hitX && hitY < hitX) {
                  offset_side = Direction.DOWN;
               } else {
                  offset_side = Direction.UP;
               }
               break;
            case WEST:
            case EAST:
               if (hitZ < 1.0F - hitY && hitZ < hitY) {
                  offset_side = Direction.NORTH;
               } else if (hitZ > 1.0F - hitY && hitZ > hitY) {
                  offset_side = Direction.SOUTH;
               } else if (hitY < 1.0F - hitZ && hitY < hitZ) {
                  offset_side = Direction.DOWN;
               } else {
                  offset_side = Direction.UP;
               }
         }
      }

      return offset_side;
   }
}

