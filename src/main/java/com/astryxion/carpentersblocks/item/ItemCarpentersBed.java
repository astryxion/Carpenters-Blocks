package com.astryxion.carpentersblocks.item;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.data.Bed;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.EntityLivingUtil;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class ItemCarpentersBed extends ItemCarpenters {
   public ItemCarpentersBed() {
      super(new net.minecraft.world.item.Item.Properties().stacksTo(64));
   }

   protected boolean placeBlock(Level world, Block block, Player player, ItemStack itemStack, BlockPos pos, Direction facing) {
      BlockState state = block.defaultBlockState();
      if (state.hasProperty(com.astryxion.carpentersblocks.block.BlockCarpentersBed.FACING)) {
         state = (BlockState)state.setValue(com.astryxion.carpentersblocks.block.BlockCarpentersBed.FACING, facing);
      }

      if (world.setBlock(pos, state, 2)) {
         block.setPlacedBy(world, pos, state, player, itemStack);
         return true;
      } else {
         return false;
      }
   }

   public InteractionResult useOn(Player player, Level world, BlockPos pos, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (facing != Direction.UP) {
         return InteractionResult.FAIL;
      } else {
         BlockPos footPos = pos.above();
         int rot = EntityLivingUtil.getRotationValue(player);
         Direction dir = EntityLivingUtil.getRotationFacing(rot).getOpposite();
         BlockPos headPos = footPos.relative(dir.getOpposite());
         ItemStack heldItem = player.getItemInHand(hand);
         if (footPos.getY() < 255 && player.mayUseItemAt(footPos, facing, heldItem) && player.mayUseItemAt(headPos, facing, heldItem) && world.isEmptyBlock(footPos) && world.isEmptyBlock(headPos) && world.getBlockState(pos).isFaceSturdy(world, pos, Direction.UP) && world.getBlockState(headPos.below()).isFaceSturdy(world, headPos.below(), Direction.UP)) {
            if (world.isClientSide()) {
               return InteractionResult.SUCCESS;
            }

            Direction vanillaFacing = EntityLivingUtil.getRotationFacing(rot);
            if (this.placeBlock(world, BlockRegistry.blockCarpentersBed, player, heldItem, footPos, vanillaFacing) && this.placeBlock(world, BlockRegistry.blockCarpentersBed, player, heldItem, headPos, vanillaFacing)) {
               TEBase teFoot = (TEBase)world.getBlockEntity(footPos);
               if (teFoot != null) {
                  Bed.setDirection(teFoot, rot);
                  teFoot.markBlockForUpdate();
               }

               TEBase teHead = (TEBase)world.getBlockEntity(headPos);
               if (teHead != null) {
                  Bed.setHeadOfBed(teHead);
                  Bed.setDirection(teHead, rot);
                  teHead.markBlockForUpdate();
               }

               world.updateNeighborsAt(footPos, BlockRegistry.blockCarpentersBed);
               world.updateNeighborsAt(headPos, BlockRegistry.blockCarpentersBed);
               BlockProperties.playBlockSound(world, new ItemStack(BlockRegistry.blockCarpentersBed), footPos, false);
               if (!player.getAbilities().instabuild) {
                  heldItem.shrink(1);
               }

               return InteractionResult.SUCCESS;
            }
         }

         return InteractionResult.PASS;
      }
   }
}

