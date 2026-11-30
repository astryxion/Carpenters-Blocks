package com.astryxion.carpentersblocks.util;

import com.astryxion.carpentersblocks.api.IWrappableBlock;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.handler.DyeHandler;
import com.astryxion.carpentersblocks.util.handler.OverlayHandler;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class BlockProperties {
   public static final int MASK_DEFAULT_ICON = 16;

   public static boolean isMetadataDefaultIcon(int metadata) {
      return (metadata & 16) > 0;
   }

   public static TEBase getBlockEntity(Block block, Level world, BlockPos pos) {
      BlockEntity tileEntity = world.getBlockEntity(pos);
      return tileEntity instanceof TEBase && world.getBlockState(pos).getBlock().equals(block) ? (TEBase)tileEntity : null;
   }

   public static TEBase getBlockEntity(Block block, Level world, int x, int y, int z) {
      return getBlockEntity(block, world, new BlockPos(x, y, z));
   }

   public static void prepareItemStackForRendering(ItemStack itemStack) {
      if (toBlock(itemStack) instanceof BlockCoverable) {
         itemStack.setDamageValue(itemStack.getDamageValue() | 16);
      }

   }

   public static boolean hasAttribute(TEBase TE, byte attr) {
      return TE != null && TE.hasAttribute(attr);
   }

   public static Block toBlock(ItemStack itemStack) {
      return itemStack != null && !itemStack.isEmpty() && itemStack.getItem() instanceof BlockItem ? Block.byItem(itemStack.getItem()) : Blocks.AIR;
   }

   public static float getSideCoverDepth(TEBase TE, int side) {
      if (side == 1 && TE.hasAttribute(TEBase.ATTR_COVER[side])) {
         Block block = toBlock(getCover(TE, side));
         if (block.equals(Blocks.SNOW_BLOCK) || block.equals(Blocks.SNOW)) {
            return 0.125F;
         }
      }

      return 0.0625F;
   }

   public static boolean blockRotates(ItemStack itemStack) {
      Block block = toBlock(itemStack);
      return block == Blocks.QUARTZ_BLOCK || block == Blocks.QUARTZ_PILLAR || block instanceof RotatedPillarBlock;
   }

   public static void playBlockSound(Level world, ItemStack itemStack, BlockPos pos, boolean reducedVolume) {
      if (itemStack != null && !itemStack.isEmpty()) {
         Block block;
         if (itemStack.getItem() instanceof BlockItem) {
            block = toBlock(itemStack);
         } else {
            block = Blocks.SAND;
         }

         SoundType soundType = block.defaultBlockState().getSoundType();
         float volume = (soundType.getVolume() + 1.0F) / (reducedVolume ? 8.0F : 2.0F);
         float pitch = soundType.getPitch() * 0.8F;
         world.playSound((Player)null, pos, soundType.getStepSound(), SoundSource.BLOCKS, volume, pitch);
      }

   }

   public static ItemStack getCallableItemStack(ItemStack itemStack) {
      Block block = toBlock(itemStack);
      if (!(block instanceof BlockCoverable) && !(block instanceof IWrappableBlock)) {
         return block.defaultBlockState().hasBlockEntity() ? new ItemStack(Blocks.OAK_PLANKS) : itemStack;
      } else {
         return itemStack;
      }
   }

   public static ItemStack getCover(TEBase TE, int side) {
      ItemStack itemStack = getCoverSafe(TE, side);
      return getCallableItemStack(itemStack);
   }

   public static ItemStack getCoverSafe(TEBase TE, int side) {
      if (TE == null) {
         return ItemStack.EMPTY;
      } else {
         ItemStack itemStack = TE.getAttribute(TEBase.ATTR_COVER[side]);
         return itemStack != null && !itemStack.isEmpty() ? itemStack : (TE.getBlockState() != null ? new ItemStack(TE.getBlockState().getBlock()) : ItemStack.EMPTY);
      }
   }

   public static boolean isCover(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty() && itemStack.getItem() instanceof BlockItem && !isOverlay(itemStack)) {
         Block block = toBlock(itemStack);
         if (block instanceof BlockCoverable) {
            return false;
         }

         String hoverName = itemStack.getHoverName().getString();
         String descName = itemStack.getItem().getDescription().getString();
         if (FeatureRegistry.coverExceptions.contains(hoverName) || FeatureRegistry.coverExceptions.contains(descName)) {
            return true;
         }

         BlockState state = block.defaultBlockState();
         boolean fullCube = false;

         try {
            fullCube = state.isCollisionShapeFullBlock(net.minecraft.world.level.EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
         } catch (Throwable var7) {
            fullCube = state.canOcclude();
         }

         return fullCube || state.canOcclude() || block instanceof SlabBlock || block instanceof IronBarsBlock || block instanceof HalfTransparentBlock;
      } else {
         return false;
      }
   }

   public static boolean isIlluminator(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         if (itemStack.is(net.minecraft.world.item.Items.GLOWSTONE_DUST)) {
            return true;
         }
      }

      return false;
   }

   public static boolean isDye(ItemStack itemStack, boolean allowWhite) {
      return itemStack != null && !itemStack.isEmpty() && DyeHandler.isDye(itemStack, allowWhite);
   }

   public static boolean isOverlay(ItemStack itemStack) {
      return itemStack != null && !itemStack.isEmpty() && OverlayHandler.overlayMap.containsKey(itemStack.getDisplayName());
   }

   public static String getOreDictMatch(ItemStack itemStack, String... names) {
      if (itemStack != null && !itemStack.isEmpty()) {
         for(String oreName : names) {
            if ("dustGlowstone".equals(oreName) && itemStack.is(net.minecraft.world.item.Items.GLOWSTONE_DUST)) {
               return oreName;
            }
            if ("ingotGold".equals(oreName) && itemStack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.GOLD_INGOTS)) {
               return oreName;
            }
            if ("ingotIron".equals(oreName) && itemStack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.IRON_INGOTS)) {
               return oreName;
            }
            if ("gemDiamond".equals(oreName) && itemStack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.DIAMONDS)) {
               return oreName;
            }
            if ("gemEmerald".equals(oreName) && itemStack.is(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.EMERALDS)) {
               return oreName;
            }
            if ("plankWood".equals(oreName) && itemStack.is(net.minecraft.tags.ItemTags.PLANKS)) {
               return oreName;
            }
            if ("stickWood".equals(oreName) && itemStack.is(net.minecraft.world.item.Items.STICK)) {
               return oreName;
            }
         }
      }

      return "";
   }

   public static ItemStack getFeatureSensitiveSideItemStack(TEBase TE, Direction side) {
      if (side == null) {
         return getCover(TE, 6);
      } else {
         ItemStack itemStack = ItemStack.EMPTY;
         int effectiveSide = TE.hasAttribute(TEBase.ATTR_COVER[side.get3DDataValue()]) ? side.get3DDataValue() : 6;
         if (TE.hasAttribute(TEBase.ATTR_OVERLAY[effectiveSide])) {
            OverlayHandler.Overlay overlay = OverlayHandler.getOverlayType(TE.getAttribute(TEBase.ATTR_OVERLAY[effectiveSide]));
            if (overlay != null && OverlayHandler.coversFullSide(overlay, effectiveSide)) {
               itemStack = overlay.getItemStack();
            }
         }

         if (itemStack.isEmpty()) {
            itemStack = getCover(TE, effectiveSide);
         }

         return itemStack;
      }
   }
}

