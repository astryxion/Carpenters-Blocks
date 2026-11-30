package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Hinge;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.registry.ItemRegistry;
import java.util.Random;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class BlockCarpentersDoor extends BlockHinged {
   public static final String[] type = new String[]{"glassTop", "glassTall", "panel", "screenTall", "french", "hidden"};

   public BlockCarpentersDoor(MapColor material) {
      super(material);
   }

   public boolean onHammerRightClick(TEBase TE, Player entityPlayer) {
      if (!entityPlayer.isShiftKeyDown()) {
         int temp = Hinge.getType(TE);
         ++temp;
         if (temp >= type.length) {
            temp = 0;
         }

         this.setHingeType(TE, temp);
         return true;
      } else {
         return super.onHammerRightClick(TE, entityPlayer);
      }
   }

   public Item getCloneItemStack(BlockState state, Random rand, int fortune) {
      return ItemRegistry.itemCarpentersDoor;
   }

   public ItemStack getItem(Level worldIn, BlockPos pos, BlockState state) {
      return new ItemStack(ItemRegistry.itemCarpentersDoor);
   }

   public boolean rotateBlock(Level world, BlockPos pos, Direction axis) {
      BlockEntity tile = world.getBlockEntity(pos);
      if (tile instanceof TEBase) {
         TEBase cbTile = (TEBase)tile;
         int direction = Hinge.getFacing(cbTile);
         int newDir;
         if (axis == Direction.UP) {
            switch (direction) {
               case 0:
                  newDir = 1;
                  break;
               case 1:
                  newDir = 2;
                  break;
               case 2:
                  newDir = 3;
                  break;
               case 3:
                  newDir = 0;
                  break;
               default:
                  return false;
            }
         } else {
            if (axis != Direction.DOWN) {
               return false;
            }

            switch (direction) {
               case 0:
                  newDir = 3;
                  break;
               case 1:
                  newDir = 0;
                  break;
               case 2:
                  newDir = 1;
                  break;
               case 3:
                  newDir = 2;
                  break;
               default:
                  return false;
            }
         }

         Hinge.setFacing(cbTile, newDir);
         cbTile.markBlockForUpdate();
         boolean isTop = Hinge.getPiece(cbTile) == 1;
         BlockPos adjPos = isTop ? pos.below() : pos.above();
         TEBase adj = this.getBlockEntity(world, adjPos);
         if (adj != null) {
            Hinge.setFacing(adj, newDir);
            adj.markBlockForUpdate();
         }

         return true;
      } else {
         return false;
      }
   }
}

