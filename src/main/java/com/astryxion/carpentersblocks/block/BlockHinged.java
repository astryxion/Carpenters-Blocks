package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.data.Hinge;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.ChatHandler;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public class BlockHinged extends BlockCoverable {
   public BlockHinged(MapColor material) {
      super(material);
   }

   protected boolean requiresFoundation() {
      return true;
   }

   public boolean useShapeForLightOcclusion(BlockState state) {
      return false;
   }

   public boolean isCollisionShapeFullBlock(BlockState state) {
      return false;
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      TEBase TE = this.getBlockEntity(source, pos);
      if (TE != null) {
         int facing = Hinge.getFacing(TE);
         int hinge = Hinge.getHinge(TE);
         boolean isOpen = Hinge.getState(TE) == 1;
         double x_low = (double)0.0F;
         double z_low = (double)0.0F;
         double x_high = (double)1.0F;
         double z_high = (double)1.0F;
         switch (facing) {
            case 0:
               if (!isOpen) {
                  x_high = (double)0.1875F;
               } else if (hinge == 1) {
                  z_low = (double)0.8125F;
               } else {
                  z_high = (double)0.1875F;
               }
               break;
            case 1:
               if (!isOpen) {
                  z_high = (double)0.1875F;
               } else if (hinge == 1) {
                  x_high = (double)0.1875F;
               } else {
                  x_low = (double)0.8125F;
               }
               break;
            case 2:
               if (!isOpen) {
                  x_low = (double)0.8125F;
               } else if (hinge == 1) {
                  z_high = (double)0.1875F;
               } else {
                  z_low = (double)0.8125F;
               }
               break;
            case 3:
               if (!isOpen) {
                  z_low = (double)0.8125F;
               } else if (hinge == 1) {
                  x_low = (double)0.8125F;
               } else {
                  x_high = (double)0.1875F;
               }
         }

         return new AABB(x_low, (double)0.0F, z_low, x_high, (double)1.0F, z_high);
      } else {
         return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      }
   }

   public AABB getCollisionShape(BlockState blockState, BlockGetter worldIn, BlockPos pos) {
      return this.getShape(blockState, worldIn, pos);
   }

   public boolean onHammerLeftClick(TEBase TE, Player entityPlayer) {
      int hinge = Hinge.getHinge(TE);
      this.setHingeSide(TE, hinge == 0 ? 1 : 0);
      return true;
   }

   public boolean onHammerRightClick(TEBase TE, Player entityPlayer) {
      if (entityPlayer.isShiftKeyDown()) {
         int rigidity = Hinge.getRigidity(TE) == 0 ? 1 : 0;
         this.setHingeRigidity(TE, rigidity);
         switch (rigidity) {
            case 0:
               ChatHandler.sendMessageToPlayer("message.activation_wood.name", entityPlayer);
               break;
            case 1:
               ChatHandler.sendMessageToPlayer("message.activation_iron.name", entityPlayer);
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean postOnBlockActivated(TEBase TE, Player entityPlayer, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      ItemStack held = entityPlayer.getItemInHand(hand);
      if (!held.isEmpty() && held.getItem() instanceof com.astryxion.carpentersblocks.api.ICarpentersHammer) {
         return false;
      }

      if (!this.activationRequiresRedstone(TE)) {
         this.setHingeState(TE, Hinge.getState(TE) == 1 ? 0 : 1);
         return true;
      } else {
         return false;
      }
   }

   private boolean activationRequiresRedstone(TEBase TE) {
      return Hinge.getRigidity(TE) == 1;
   }

   private List<TEBase> getHingePieces(TEBase TE) {
      List<TEBase> list = new ArrayList();
      Level world = TE.getLevel();
      BlockPos pos = TE.getBlockPos();
      int piece = Hinge.getPiece(TE);
      int facing = Hinge.getFacing(TE);
      int hinge = Hinge.getHinge(TE);
      int neighbor_offset = piece == 1 ? -1 : 1;
      list.add(TE);
      TEBase TE_neighbor = this.getBlockEntity(world, pos.above(neighbor_offset));
      if (TE_neighbor != null) {
         list.add(TE_neighbor);
      }

      TEBase TE_ZN = this.getBlockEntity(world, pos.north());
      TEBase TE_ZP = this.getBlockEntity(world, pos.south());
      TEBase TE_XN = this.getBlockEntity(world, pos.west());
      TEBase TE_XP = this.getBlockEntity(world, pos.east());
      switch (facing) {
         case 0:
            if (TE_ZN != null && piece == Hinge.getPiece(TE_ZN) && facing == Hinge.getFacing(TE_ZN) && hinge == 1 && Hinge.getHinge(TE_ZN) == 0) {
               list.add(TE_ZN);
               TEBase adj = this.getBlockEntity(world, pos.north().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }

            if (TE_ZP != null && piece == Hinge.getPiece(TE_ZP) && facing == Hinge.getFacing(TE_ZP) && hinge == 0 && Hinge.getHinge(TE_ZP) == 1) {
               list.add(TE_ZP);
               TEBase adj = this.getBlockEntity(world, pos.south().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }
            break;
         case 1:
            if (TE_XN != null && piece == Hinge.getPiece(TE_XN) && facing == Hinge.getFacing(TE_XN) && hinge == 0 && Hinge.getHinge(TE_XN) == 1) {
               list.add(TE_XN);
               TEBase adj = this.getBlockEntity(world, pos.west().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }

            if (TE_XP != null && piece == Hinge.getPiece(TE_XP) && facing == Hinge.getFacing(TE_XP) && hinge == 1 && Hinge.getHinge(TE_XP) == 0) {
               list.add(TE_XP);
               TEBase adj = this.getBlockEntity(world, pos.east().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }
            break;
         case 2:
            if (TE_ZN != null && piece == Hinge.getPiece(TE_ZN) && facing == Hinge.getFacing(TE_ZN) && hinge == 0 && Hinge.getHinge(TE_ZN) == 1) {
               list.add(TE_ZN);
               TEBase adj = this.getBlockEntity(world, pos.north().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }

            if (TE_ZP != null && piece == Hinge.getPiece(TE_ZP) && facing == Hinge.getFacing(TE_ZP) && hinge == 1 && Hinge.getHinge(TE_ZP) == 0) {
               list.add(TE_ZP);
               TEBase adj = this.getBlockEntity(world, pos.south().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }
            break;
         case 3:
            if (TE_XN != null && piece == Hinge.getPiece(TE_XN) && facing == Hinge.getFacing(TE_XN) && hinge == 1 && Hinge.getHinge(TE_XN) == 0) {
               list.add(TE_XN);
               TEBase adj = this.getBlockEntity(world, pos.west().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }

            if (TE_XP != null && piece == Hinge.getPiece(TE_XP) && facing == Hinge.getFacing(TE_XP) && hinge == 0 && Hinge.getHinge(TE_XP) == 1) {
               list.add(TE_XP);
               TEBase adj = this.getBlockEntity(world, pos.east().above(neighbor_offset));
               if (adj != null) {
                  list.add(adj);
               }
            }
      }

      return list;
   }

   public void setHingeState(TEBase TE, int state) {
      for(TEBase piece : this.getHingePieces(TE)) {
         if (piece != null) {
            Hinge.setState(piece, state, piece == TE);
            piece.markBlockForUpdate();
         }
      }

   }

   public void setHingeType(TEBase TE, int type) {
      Hinge.setType(TE, type);
      this.updateAdjoiningPiece(TE);
      TE.markBlockForUpdate();
   }

   public void setHingeRigidity(TEBase TE, int rigidity) {
      for(TEBase piece : this.getHingePieces(TE)) {
         if (piece != null) {
            Hinge.setRigidity(piece, rigidity);
            piece.markBlockForUpdate();
         }
      }

   }

   public void setHingeSide(TEBase TE, int side) {
      Hinge.setHingeSide(TE, side);
      this.updateAdjoiningPiece(TE);
      TE.markBlockForUpdate();
   }

   private void updateAdjoiningPiece(TEBase TE) {
      int state = Hinge.getState(TE);
      int hinge = Hinge.getHinge(TE);
      int type = Hinge.getType(TE);
      int rigidity = Hinge.getRigidity(TE);
      boolean isTop = Hinge.getPiece(TE) == 1;
      Level world = TE.getLevel();
      BlockPos adjPos = isTop ? TE.getBlockPos().below() : TE.getBlockPos().above();
      TEBase TE_adj = this.getBlockEntity(world, adjPos);
      if (TE_adj != null) {
         Hinge.setState(TE_adj, state, false);
         Hinge.setHingeSide(TE_adj, hinge);
         Hinge.setType(TE_adj, type);
         Hinge.setRigidity(TE_adj, rigidity);
         TE_adj.markBlockForUpdate();
      }

   }

   public void neighborChanged(BlockState state, Level world, BlockPos pos, Block block, BlockPos fromPos) {
      if (!world.isClientSide()) {
         TEBase TE = this.getBlockEntity(world, pos);
         if (TE != null) {
            boolean isOpen = Hinge.getState(TE) == 1;
            if (Hinge.getPiece(TE) == 0) {
               if (world.getBlockState(pos.above()).getBlock() != this) {
                  this.destroyBlock(world, pos, false);
                  return;
               }

               if (this.requiresFoundation() && !world.getBlockState(pos.below()).isFaceSturdy(world, pos.below(), Direction.UP)) {
                  this.destroyBlock(world, pos, true);
                  return;
               }
            } else if (world.getBlockState(pos.below()).getBlock() != this) {
               this.destroyBlock(world, pos, false);
               return;
            }

            boolean isPowered = false;

            for(TEBase piece : this.getHingePieces(TE)) {
               if (piece != null && world.hasNeighborSignal(piece.getBlockPos())) {
                  isPowered = true;
                  break;
               }
            }

            if (block != null && block.defaultBlockState().isSignalSource() && isPowered != isOpen) {
               this.setHingeState(TE, isOpen ? 0 : 1);
            }
         }
      }

      super.neighborChanged(state, world, pos, block, fromPos);
   }
}

