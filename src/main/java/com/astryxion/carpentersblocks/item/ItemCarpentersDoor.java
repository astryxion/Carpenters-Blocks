package com.astryxion.carpentersblocks.item;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.data.Hinge;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

public class ItemCarpentersDoor extends ItemCarpenters {
   public ItemCarpentersDoor() {
      super(new net.minecraft.world.item.Item.Properties().stacksTo(64));
   }

   public ItemCarpentersDoor(Block block) {
      this();
   }

   protected boolean placeBlock(Level world, Block block, Player entityPlayer, ItemStack itemStack, BlockPos pos) {
      BlockState state = block.defaultBlockState();
      if (world.setBlock(pos, state, 11)) {
         block.setPlacedBy(world, pos, state, entityPlayer, itemStack);
         return true;
      } else {
         return false;
      }
   }

   public InteractionResult useOn(Player player, Level world, BlockPos pos, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (facing == Direction.UP) {
         BlockPos bottomPos = pos.above();
         BlockPos topPos = bottomPos.above();
         ItemStack heldItem = player.getItemInHand(hand);
         if (bottomPos.getY() < 255 && player.mayUseItemAt(bottomPos, facing, heldItem) && player.mayUseItemAt(topPos, facing, heldItem) && world.isEmptyBlock(bottomPos) && world.isEmptyBlock(topPos) && world.getBlockState(pos).isFaceSturdy(world, pos, Direction.UP) && this.placeBlock(world, BlockRegistry.blockCarpentersDoor, player, heldItem, bottomPos) && this.placeBlock(world, BlockRegistry.blockCarpentersDoor, player, heldItem, topPos)) {
            int doorFacing = Mth.floor((double)((player.getYRot() + 180.0F) * 4.0F / 360.0F) - (double)0.5F) & 3;
            TEBase teBottom = (TEBase)world.getBlockEntity(bottomPos);
            if (teBottom != null) {
               Hinge.setFacing(teBottom, doorFacing);
               Hinge.setHingeSide(teBottom, this.getHingePoint(teBottom, BlockRegistry.blockCarpentersDoor));
               Hinge.setPiece(teBottom, 0);
               TEBase teXN = world.getBlockState(bottomPos.west()).getBlock() == BlockRegistry.blockCarpentersDoor && world.getBlockEntity(bottomPos.west()) instanceof TEBase ? (TEBase)world.getBlockEntity(bottomPos.west()) : null;
               TEBase teXP = world.getBlockState(bottomPos.east()).getBlock() == BlockRegistry.blockCarpentersDoor && world.getBlockEntity(bottomPos.east()) instanceof TEBase ? (TEBase)world.getBlockEntity(bottomPos.east()) : null;
               TEBase teZN = world.getBlockState(bottomPos.north()).getBlock() == BlockRegistry.blockCarpentersDoor && world.getBlockEntity(bottomPos.north()) instanceof TEBase ? (TEBase)world.getBlockEntity(bottomPos.north()) : null;
               TEBase teZP = world.getBlockState(bottomPos.south()).getBlock() == BlockRegistry.blockCarpentersDoor && world.getBlockEntity(bottomPos.south()) instanceof TEBase ? (TEBase)world.getBlockEntity(bottomPos.south()) : null;
               int type = 0;
               if (teXN != null) {
                  Hinge.setType(teBottom, Hinge.getType(teXN));
                  Hinge.setRigidity(teBottom, Hinge.getRigidity(teXN));
                  type = Hinge.getType(teXN);
               } else if (teXP != null) {
                  Hinge.setType(teBottom, Hinge.getType(teXP));
                  Hinge.setRigidity(teBottom, Hinge.getRigidity(teXP));
                  type = Hinge.getType(teXP);
               } else if (teZN != null) {
                  Hinge.setType(teBottom, Hinge.getType(teZN));
                  Hinge.setRigidity(teBottom, Hinge.getRigidity(teZN));
                  type = Hinge.getType(teZN);
               } else if (teZP != null) {
                  Hinge.setType(teBottom, Hinge.getType(teZP));
                  Hinge.setRigidity(teBottom, Hinge.getRigidity(teZP));
                  type = Hinge.getType(teZP);
               }

               TEBase teTop = (TEBase)world.getBlockEntity(topPos);
               if (teTop != null) {
                  Hinge.setFacing(teTop, doorFacing);
                  Hinge.setType(teTop, type);
                  Hinge.setHingeSide(teTop, Hinge.getHinge(teBottom));
                  Hinge.setPiece(teTop, 1);
                  Hinge.setRigidity(teTop, Hinge.getRigidity(teBottom));
                  teTop.markBlockForUpdate();
               }

               teBottom.markBlockForUpdate();
            }

            BlockProperties.playBlockSound(world, new ItemStack(BlockRegistry.blockCarpentersDoor), bottomPos, false);
            if (!player.getAbilities().instabuild) {
               heldItem.shrink(1);
            }

            return InteractionResult.SUCCESS;
         }
      }

      return InteractionResult.PASS;
   }

   private int getHingePoint(TEBase TE, Block block) {
      int facing = Hinge.getFacing(TE);
      int piece = Hinge.getPiece(TE);
      Level world = TE.getLevel();
      BlockPos pos = TE.getBlockPos();
      TEBase teZN = world.getBlockState(pos.north()).getBlock() == block && world.getBlockEntity(pos.north()) instanceof TEBase ? (TEBase)world.getBlockEntity(pos.north()) : null;
      TEBase teZP = world.getBlockState(pos.south()).getBlock() == block && world.getBlockEntity(pos.south()) instanceof TEBase ? (TEBase)world.getBlockEntity(pos.south()) : null;
      TEBase teXN = world.getBlockState(pos.west()).getBlock() == block && world.getBlockEntity(pos.west()) instanceof TEBase ? (TEBase)world.getBlockEntity(pos.west()) : null;
      TEBase teXP = world.getBlockState(pos.east()).getBlock() == block && world.getBlockEntity(pos.east()) instanceof TEBase ? (TEBase)world.getBlockEntity(pos.east()) : null;
      switch (facing) {
         case 0:
            if (teZN != null && piece == Hinge.getPiece(teZN) && facing == Hinge.getFacing(teZN) && Hinge.getHinge(teZN) == 0) {
               return 1;
            }
            break;
         case 1:
            if (teXP != null && piece == Hinge.getPiece(teXP) && facing == Hinge.getFacing(teXP) && Hinge.getHinge(teXP) == 0) {
               return 1;
            }
            break;
         case 2:
            if (teZP != null && piece == Hinge.getPiece(teZP) && facing == Hinge.getFacing(teZP) && Hinge.getHinge(teZP) == 0) {
               return 1;
            }
            break;
         case 3:
            if (teXN != null && piece == Hinge.getPiece(teXN) && facing == Hinge.getFacing(teXN) && Hinge.getHinge(teXN) == 0) {
               return 1;
            }
      }

      return 0;
   }
}

