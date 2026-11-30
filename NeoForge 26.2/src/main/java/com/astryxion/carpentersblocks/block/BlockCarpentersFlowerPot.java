package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersFlowerPot;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockCarpentersFlowerPot extends BlockCoverable {
   protected static final AABB FLOWER_POT_AABB = new AABB((double)0.3125F, (double)0.0F, (double)0.3125F, (double)0.6875F, (double)0.375F, (double)0.6875F);

   public BlockCarpentersFlowerPot(MapColor material) {
      super(material, 0.5F, net.minecraft.world.level.block.SoundType.WOOD, 0);
   }

   public float getShadeBrightness(BlockState state) {
      return 1.0F;
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new TECarpentersFlowerPot(pos, state);
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      return FLOWER_POT_AABB;
   }

   public boolean canCoverSide(TEBase te, Level world, BlockPos pos, int side) {
      return side == 6 && !te.hasDesign();
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      te.setPrevDesign();
      te.createBlockDropEvent(TEBase.ATTR_COVER[6]);
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      if (player.isShiftKeyDown()) {
         te.removeDesign();
      } else {
         te.setNextDesign();
      }

      te.createBlockDropEvent(TEBase.ATTR_COVER[6]);
      return true;
   }

   protected void popAttribute(TEBase te, int side) {
      if (te.hasAttribute((byte)24)) {
         te.createBlockDropEvent((byte)24);
      } else if (te.hasAttribute((byte)22)) {
         te.createBlockDropEvent((byte)22);
      } else if (te.hasAttribute((byte)23)) {
         te.createBlockDropEvent((byte)23);
      } else {
         super.popAttribute(te, side);
      }

   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      ItemStack held = player.getItemInHand(hand);
      if (!held.isEmpty()) {
         if (held.getItem() == Items.DYE.pick(net.minecraft.world.item.DyeColor.WHITE) && held.getDamageValue() == 15) {
            if (!te.hasAttribute((byte)24)) {
               te.addAttribute((byte)24, held);
               if (!player.getAbilities().instabuild) {
                  held.shrink(1);
               }

               net.minecraft.world.item.BoneMealItem.addGrowthParticles(te.getLevel(), te.getBlockPos(), 15);
               return true;
            }
         } else if (held.getItem() instanceof BlockItem) {
            Block b = ((BlockItem)held.getItem()).getBlock();
            boolean isSoil = b == Blocks.DIRT || b == Blocks.GRASS_BLOCK || b == Blocks.SAND || b == Blocks.GRAVEL || b == Blocks.SOUL_SAND || b == Blocks.MYCELIUM;
            boolean soilAreaClicked = facing == Direction.UP && hitX > 0.375F && hitX < 0.625F && hitZ > 0.375F && hitZ < 0.625F;
            if (isSoil && !te.hasAttribute((byte)23) && (soilAreaClicked || te.hasAttribute(TEBase.ATTR_COVER[6]) || te.hasDesign())) {
               ItemStack soil = held.copy();
               soil.setCount(1);
               te.addAttribute((byte)23, soil);
               if (!player.getAbilities().instabuild) {
                  held.shrink(1);
               }

               return true;
            }

            if (b instanceof VegetationBlock && !te.hasAttribute((byte)22)) {
               ItemStack plant = held.copy();
               plant.setCount(1);
               te.addAttribute((byte)22, plant);
               if (!player.getAbilities().instabuild) {
                  held.shrink(1);
               }

               return true;
            }
         }
      }

      return false;
   }
}
