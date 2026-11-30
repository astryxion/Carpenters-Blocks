package com.astryxion.carpentersblocks.item;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.api.ICarpentersHammer;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.util.registry.ItemRegistry;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class ItemCarpentersHammer extends ItemCarpenters implements ICarpentersHammer {
   public ItemCarpentersHammer() {
      super(ItemRegistry.itemCarpentersToolsDamageable ? new Item.Properties().stacksTo(1).durability(ItemRegistry.itemCarpentersToolsUses) : new Item.Properties().stacksTo(1));
   }

   public void onHammerUse(Level world, Player entityPlayer) {
      if (!entityPlayer.getMainHandItem().isEmpty()) {
         entityPlayer.getMainHandItem().hurtAndBreak(1, entityPlayer, (p) -> p.broadcastBreakEvent(net.minecraft.world.InteractionHand.MAIN_HAND));
      }

   }

   public boolean canUseHammer(Level world, Player entityPlayer) {
      return true;
   }

   public boolean isCorrectToolForDrops(BlockState blockIn) {
      return blockIn.getBlock() instanceof BlockCoverable;
   }

   public boolean canAttackBlock(BlockState state, Level world, BlockPos pos, Player player) {
      return !(state.getBlock() instanceof BlockCoverable);
   }

   public boolean onBlockStartBreak(ItemStack stack, BlockPos pos, Player player) {
      return player.level().getBlockState(pos).getBlock() instanceof BlockCoverable;
   }

   public boolean doesSneakBypassUse(ItemStack stack, BlockGetter world, BlockPos pos, Player player) {
      return true;
   }
}

