package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Safe;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersSafe;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.EntityLivingUtil;
import com.astryxion.carpentersblocks.util.handler.ChatHandler;
import com.astryxion.carpentersblocks.util.protection.PlayerPermissions;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class BlockCarpentersSafe extends BlockCoverable {
   public BlockCarpentersSafe(MapColor material) {
      super(material, 2.5F, net.minecraft.world.level.block.SoundType.WOOD, 0);
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new TECarpentersSafe(pos, state);
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      int rot = EntityLivingUtil.getRotationValue(player);
      Safe.setFacing(te, rot);
      te.markBlockForUpdate();
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      if (player.isShiftKeyDown()) {
         boolean locked = !Safe.isLocked(te);
         Safe.setLocked(te, locked);
         if (locked) {
            Safe.setAutoPerm(te, 0);
         } else {
            Safe.setAutoPerm(te, 3);
         }

         te.markBlockForUpdate();
         ChatHandler.sendMessageToPlayer(locked ? "message.safe_lock.name" : "message.safe_unlock.name", player);
         return true;
      } else {
         int autoPerm = Safe.getAutoPerm(te);
         ++autoPerm;
         if (autoPerm > 3) {
            autoPerm = 0;
         }

         Safe.setAutoPerm(te, autoPerm);
         te.markBlockForUpdate();
         switch (autoPerm) {
            case 0:
               ChatHandler.sendMessageToPlayer("message.automation_disabled.name", player);
               break;
            case 1:
               ChatHandler.sendMessageToPlayer("message.automation_extract.name", player);
               break;
            case 2:
               ChatHandler.sendMessageToPlayer("message.automation_insert.name", player);
               break;
            case 3:
               ChatHandler.sendMessageToPlayer("message.automation_all.name", player);
         }

         return true;
      }
   }

   public static boolean isUpgrade(ItemStack stack) {
      if (stack.isEmpty()) {
         return false;
      } else {
         return stack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.GOLD_INGOTS) || stack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.DIAMONDS) || stack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.EMERALDS);
      }
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (Safe.isLocked(te) && !PlayerPermissions.hasElevatedPermission(te, player, true)) {
         ChatHandler.sendMessageToPlayer("message.block_lock.name", player);
         return true;
      } else {
         if (player.isShiftKeyDown()) {
            ItemStack held = player.getItemInHand(hand);
            if (!held.isEmpty() && isUpgrade(held) && !te.hasAttribute((byte)25)) {
               ItemStack copy = held.copy();
               copy.setCount(1);
               te.addAttribute((byte)25, copy);
               if (!player.getAbilities().instabuild) {
                  held.shrink(1);
               }

               te.markBlockForUpdate();
               return true;
            }
         }

         if (te instanceof TECarpentersSafe) {
            player.openMenu((net.minecraft.world.MenuProvider)te);
            return true;
         } else {
            return false;
         }
      }
   }

   public void onRemove(BlockState state, Level worldIn, BlockPos pos, BlockState newState, boolean isMoving) {
      if (!state.is(newState.getBlock())) {
         BlockEntity tile = worldIn.getBlockEntity(pos);
         if (tile instanceof TECarpentersSafe) {
            Containers.dropContents(worldIn, pos, (TECarpentersSafe)tile);
         }
      }

      super.onRemove(state, worldIn, pos, newState, isMoving);
   }

   public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(worldIn, pos, state, placer, stack);
      TEBase te = BlockProperties.getBlockEntity(this, worldIn, pos);
      if (te != null) {
         Safe.setFacing(te, EntityLivingUtil.getRotationValue(placer));
      }

   }
}

