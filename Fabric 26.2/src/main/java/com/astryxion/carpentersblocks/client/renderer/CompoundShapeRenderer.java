package com.astryxion.carpentersblocks.client.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import com.astryxion.carpentersblocks.block.BlockCarpentersBarrier;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.client.renderer.slope.SlopeRenderHelper;
import com.astryxion.carpentersblocks.data.Barrier;
import com.astryxion.carpentersblocks.data.Bed;
import com.astryxion.carpentersblocks.data.Button;
import com.astryxion.carpentersblocks.data.DaylightSensor;
import com.astryxion.carpentersblocks.data.GarageDoor;
import com.astryxion.carpentersblocks.data.Gate;
import com.astryxion.carpentersblocks.data.Hatch;
import com.astryxion.carpentersblocks.data.Hinge;
import com.astryxion.carpentersblocks.data.Ladder;
import com.astryxion.carpentersblocks.data.Lever;
import com.astryxion.carpentersblocks.data.Safe;
import com.astryxion.carpentersblocks.data.Torch;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersSafe;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.DyeHandler;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.BlockGetter;


@Environment(EnvType.CLIENT)
public class CompoundShapeRenderer {
   private static final Ladder LADDER = new Ladder();
   private static final Lever LEVER = new Lever();
   private static final Button BUTTON = new Button();
   private static final Torch TORCH = new Torch();
   private static final double[][] PANE_BOUNDS = new double[][]{{(double)0.0F, (double)0.09375F, (double)0.0F, (double)1.0F, (double)0.09375F, (double)1.0F}, {(double)0.0F, (double)0.90625F, (double)0.0F, (double)1.0F, (double)0.90625F, (double)1.0F}, {(double)0.0F, (double)0.0F, (double)0.09375F, (double)1.0F, (double)1.0F, (double)0.09375F}, {(double)0.0F, (double)0.0F, (double)0.90625F, (double)1.0F, (double)1.0F, (double)0.90625F}, {(double)0.09375F, (double)0.0F, (double)0.0F, (double)0.09375F, (double)1.0F, (double)1.0F}, {(double)0.90625F, (double)0.0F, (double)0.0F, (double)0.90625F, (double)1.0F, (double)1.0F}};
   private static final DaylightSensor DAYLIGHT_SENSOR = new DaylightSensor();
   private static final double[][] SAFE_COVER_BOUNDS = new double[][]{{(double)0.0F, (double)0.0F, (double)0.0F, (double)0.0625F, (double)1.0F, (double)1.0F}, {(double)0.9375F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F}, {(double)0.0625F, (double)0.0F, (double)0.0625F, (double)0.3125F, (double)0.0625F, (double)1.0F}, {(double)0.375F, (double)0.0F, (double)0.0625F, (double)0.9375F, (double)0.0625F, (double)1.0F}, {(double)0.0625F, (double)0.9375F, (double)0.0625F, (double)0.3125F, (double)1.0F, (double)1.0F}, {(double)0.375F, (double)0.9375F, (double)0.0625F, (double)0.9375F, (double)1.0F, (double)1.0F}, {(double)0.0625F, (double)0.0F, (double)0.0F, (double)0.3125F, (double)1.0F, (double)0.0625F}, {(double)0.375F, (double)0.0F, (double)0.0F, (double)0.9375F, (double)1.0F, (double)0.0625F}, {(double)0.3125F, (double)0.0F, (double)0.0F, (double)0.375F, (double)1.0F, (double)1.0F}, {(double)0.375F, (double)0.625F, (double)0.0625F, (double)0.9375F, (double)0.6875F, (double)0.875F}, {(double)0.375F, (double)0.3125F, (double)0.0625F, (double)0.9375F, (double)0.375F, (double)0.875F}};
   private static final double[][] SAFE_PANEL_BOUNDS = new double[][]{{(double)0.125F, (double)0.875F, (double)0.9375F, (double)0.25F, (double)0.9375F, (double)1.0F}, {(double)0.0625F, (double)0.0625F, (double)0.9375F, (double)0.125F, (double)0.9375F, (double)1.0F}, {(double)0.25F, (double)0.0625F, (double)0.9375F, (double)0.3125F, (double)0.9375F, (double)1.0F}, {(double)0.125F, (double)0.6875F, (double)0.9375F, (double)0.25F, (double)0.75F, (double)1.0F}, {(double)0.125F, (double)0.0625F, (double)0.9375F, (double)0.25F, (double)0.125F, (double)1.0F}, {(double)0.0625F, (double)0.0625F, (double)0.875F, (double)0.3125F, (double)0.9375F, (double)0.9375F}};
   private static final int SAFE_LOCKED_ACTIVE = 16711680;
   private static final int SAFE_LOCKED_INACTIVE = 8271414;
   private static final int SAFE_UNLOCKED_ACTIVE = 65280;
   private static final int SAFE_UNLOCKED_INACTIVE = 3571254;
   private static final int SAFE_CAPACITY_ACTIVE = 255;
   private static final int SAFE_CAPACITY_INACTIVE = 3684484;

   private static boolean isOverlayPass() {
      return SlopeRenderHelper.faceSprites != null;
   }

   private static void set(double[] b, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      b[0] = minX;
      b[1] = minY;
      b[2] = minZ;
      b[3] = maxX;
      b[4] = maxY;
      b[5] = maxZ;
   }

   private static void rotate(double[] b, Direction dir) {
      double minX = b[0];
      double minY = b[1];
      double minZ = b[2];
      double maxX = b[3];
      double maxY = b[4];
      double maxZ = b[5];
      switch (dir) {
         case DOWN:
            set(b, minX, (double)1.0F - maxZ, minY, maxX, (double)1.0F - minZ, maxY);
            break;
         case UP:
            set(b, minX, minZ, minY, maxX, maxZ, maxY);
            break;
         case NORTH:
            set(b, (double)1.0F - maxX, minY, (double)1.0F - maxZ, (double)1.0F - minX, maxY, (double)1.0F - minZ);
            break;
         case EAST:
            set(b, minZ, minY, (double)1.0F - maxX, maxZ, maxY, (double)1.0F - minX);
            break;
         case WEST:
            set(b, (double)1.0F - maxZ, minY, minX, (double)1.0F - minZ, maxY, maxX);
      }

   }

   private static void box(TextureAtlasSprite icon, double x0, double y0, double z0, double x1, double y1, double z1, Direction... rots) {
      boxOffset(icon, (double)0.0F, (double)0.0F, (double)0.0F, x0, y0, z0, x1, y1, z1, rots);
   }

   private static void boxOffset(TextureAtlasSprite icon, double ox, double oy, double oz, double x0, double y0, double z0, double x1, double y1, double z1, Direction... rots) {
      double[] b = new double[]{x0, y0, z0, x1, y1, z1};

      for(Direction rot : rots) {
         rotate(b, rot);
      }

      SlopeRenderHelper.renderBox(b[0] + ox, b[1] + oy, b[2] + oz, b[3] + ox, b[4] + oy, b[5] + oz, icon);
   }

   private static float[] pushColor(float r, float g, float b) {
      float[] old = new float[]{SlopeRenderHelper.baseR, SlopeRenderHelper.baseG, SlopeRenderHelper.baseB};
      SlopeRenderHelper.baseR = r;
      SlopeRenderHelper.baseG = g;
      SlopeRenderHelper.baseB = b;
      return old;
   }

   private static float[] pushColor(int rgb) {
      return pushColor((float)(rgb >> 16 & 255) / 255.0F, (float)(rgb >> 8 & 255) / 255.0F, (float)(rgb & 255) / 255.0F);
   }

   private static void popColor(float[] old) {
      SlopeRenderHelper.baseR = old[0];
      SlopeRenderHelper.baseG = old[1];
      SlopeRenderHelper.baseB = old[2];
   }

   private static TextureAtlasSprite stateSprite(BlockState state) {
      return SlopeRenderHelper.spriteForState(state, Direction.NORTH);
   }

   private static TextureAtlasSprite ironSprite() {
      return stateSprite(Blocks.IRON_BLOCK.defaultBlockState());
   }

   private static final net.minecraft.world.item.DyeColor[] WOOL_COLORS = new net.minecraft.world.item.DyeColor[]{net.minecraft.world.item.DyeColor.WHITE, net.minecraft.world.item.DyeColor.ORANGE, net.minecraft.world.item.DyeColor.MAGENTA, net.minecraft.world.item.DyeColor.LIGHT_BLUE, net.minecraft.world.item.DyeColor.YELLOW, net.minecraft.world.item.DyeColor.LIME, net.minecraft.world.item.DyeColor.PINK, net.minecraft.world.item.DyeColor.GRAY, net.minecraft.world.item.DyeColor.LIGHT_GRAY, net.minecraft.world.item.DyeColor.CYAN, net.minecraft.world.item.DyeColor.PURPLE, net.minecraft.world.item.DyeColor.BLUE, net.minecraft.world.item.DyeColor.BROWN, net.minecraft.world.item.DyeColor.GREEN, net.minecraft.world.item.DyeColor.RED, net.minecraft.world.item.DyeColor.BLACK};

   private static TextureAtlasSprite woolSprite(int meta) {
      int idx = meta < 0 || meta >= WOOL_COLORS.length ? 0 : meta;
      return stateSprite(Blocks.WOOL.pick(WOOL_COLORS[idx]).defaultBlockState());
   }

   private static TextureAtlasSprite orFallback(TextureAtlasSprite sprite, TextureAtlasSprite fallback) {
      return sprite != null ? sprite : fallback;
   }

   private static void quad(double[] p0, double[] p1, double[] p2, double[] p3) {
      SlopeRenderHelper.setupVertex(p0[0], p0[1], p0[2], p0[3], p0[4], 0);
      SlopeRenderHelper.setupVertex(p1[0], p1[1], p1[2], p1[3], p1[4], 1);
      SlopeRenderHelper.setupVertex(p2[0], p2[1], p2[2], p2[3], p2[4], 2);
      SlopeRenderHelper.setupVertex(p3[0], p3[1], p3[2], p3[3], p3[4], 3);
   }

   private static void quadDoubleSided(double[] p0, double[] p1, double[] p2, double[] p3) {
      quad(p0, p1, p2, p3);
      quad(p3, p2, p1, p0);
   }

   public static void renderLadder(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      Direction dir = LADDER.getDirection(te);
      switch (LADDER.getType(te)) {
         case 1:
            renderLadderRail(icon, dir);
            break;
         case 2:
            renderLadderPole(icon, dir);
            break;
         default:
            renderLadderDefault(te, icon, world, pos, dir);
      }

   }

   private static boolean ladderConnects(BlockGetter world, BlockPos p, Block block, Direction dir) {
      if (world.getBlockState(p).getBlock() != block) {
         return false;
      } else {
         BlockEntity tile = world.getBlockEntity(p);
         return tile instanceof TEBase && LADDER.getDirection((TEBase)tile) == dir;
      }
   }

   private static void axisBox(TextureAtlasSprite icon, boolean alongX, double a0, double a1, double y0, double y1, double c0, double c1) {
      if (alongX) {
         SlopeRenderHelper.renderBox(a0, y0, c0, a1, y1, c1, icon);
      } else {
         SlopeRenderHelper.renderBox(c0, y0, a0, c1, y1, a1, icon);
      }

   }

   private static void renderLadderDefault(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos, Direction dir) {
      boolean alongX;
      double sMin;
      double sMax;
      double tMin;
      double tMax;
      switch (dir) {
         case DOWN:
            alongX = true;
            sMin = (double)0.375F;
            sMax = (double)0.625F;
            tMin = (double)0.4375F;
            tMax = (double)0.5625F;
            break;
         case UP:
            alongX = false;
            sMin = (double)0.375F;
            sMax = (double)0.625F;
            tMin = (double)0.4375F;
            tMax = (double)0.5625F;
            break;
         case NORTH:
            alongX = true;
            sMin = (double)0.8125F;
            sMax = (double)1.0F;
            tMin = (double)0.875F;
            tMax = (double)1.0F;
            break;
         case EAST:
         default:
            alongX = false;
            sMin = (double)0.0F;
            sMax = (double)0.1875F;
            tMin = (double)0.0F;
            tMax = (double)0.1875F;
            break;
         case WEST:
            alongX = false;
            sMin = (double)0.8125F;
            sMax = (double)1.0F;
            tMin = (double)0.875F;
            tMax = (double)1.0F;
            break;
         case SOUTH:
            alongX = true;
            sMin = (double)0.0F;
            sMax = (double)0.1875F;
            tMin = (double)0.0F;
            tMax = (double)0.1875F;
      }

      Block block = te.getBlockState().getBlock();
      boolean connNeg = ladderConnects(world, alongX ? pos.west() : pos.north(), block, dir);
      boolean connPos = ladderConnects(world, alongX ? pos.east() : pos.south(), block, dir);
      if (!connNeg) {
         axisBox(icon, alongX, (double)0.0F, (double)0.125F, (double)0.0F, (double)1.0F, sMin, sMax);
      }

      if (!connPos) {
         axisBox(icon, alongX, (double)0.875F, (double)1.0F, (double)0.0F, (double)1.0F, sMin, sMax);
      }

      double lo = connNeg ? (double)0.0F : (double)0.125F;
      double hi = connPos ? (double)1.0F : (double)0.875F;

      for(double y = (double)0.125F; y < (double)1.0F; y += (double)0.25F) {
         axisBox(icon, alongX, lo, hi, y, y + (double)0.0625F, tMin, tMax);
      }

   }

   private static void renderLadderRail(TextureAtlasSprite icon, Direction dir) {
      boolean overlay = isOverlayPass();
      TextureAtlasSprite iron = overlay ? null : ironSprite();
      float[] old = null;
      switch (dir) {
         case DOWN:
         case UP:
            Direction axisDir = dir == Direction.DOWN ? Direction.WEST : Direction.SOUTH;
            Direction axisOpp = axisDir.getOpposite();
            if (!overlay) {
               old = pushColor(1.0F, 1.0F, 1.0F);
               box(iron, (double)0.3125F, (double)0.0F, (double)0.1875F, (double)0.375F, (double)1.0F, (double)0.25F, axisDir);
               box(iron, (double)0.3125F, (double)0.0F, (double)0.1875F, (double)0.375F, (double)1.0F, (double)0.25F, axisOpp);
               box(iron, (double)0.375F, (double)0.0F, (double)0.125F, (double)0.4375F, (double)1.0F, (double)0.25F, axisDir);
               box(iron, (double)0.375F, (double)0.0F, (double)0.125F, (double)0.4375F, (double)1.0F, (double)0.25F, axisOpp);
               box(iron, (double)0.625F, (double)0.0F, (double)0.1875F, (double)0.6875F, (double)1.0F, (double)0.25F, axisDir);
               box(iron, (double)0.625F, (double)0.0F, (double)0.1875F, (double)0.6875F, (double)1.0F, (double)0.25F, axisOpp);
               box(iron, (double)0.5625F, (double)0.0F, (double)0.125F, (double)0.625F, (double)1.0F, (double)0.25F, axisDir);
               box(iron, (double)0.5625F, (double)0.0F, (double)0.125F, (double)0.625F, (double)1.0F, (double)0.25F, axisOpp);
               popColor(old);
            }

            box(icon, (double)0.4375F, (double)0.125F, (double)0.0F, (double)0.5625F, (double)0.1875F, (double)1.0F, axisDir);
            box(icon, (double)0.4375F, (double)0.375F, (double)0.0F, (double)0.5625F, (double)0.4375F, (double)1.0F, axisDir);
            box(icon, (double)0.4375F, (double)0.625F, (double)0.0F, (double)0.5625F, (double)0.6875F, (double)1.0F, axisDir);
            box(icon, (double)0.4375F, (double)0.875F, (double)0.0F, (double)0.5625F, (double)0.9375F, (double)1.0F, axisDir);
            break;
         default:
            if (!overlay) {
               old = pushColor(1.0F, 1.0F, 1.0F);
               box(iron, (double)0.125F, (double)0.0F, (double)0.0625F, (double)0.25F, (double)1.0F, (double)0.125F, dir);
               box(iron, (double)0.1875F, (double)0.0F, (double)0.125F, (double)0.25F, (double)1.0F, (double)0.1875F, dir);
               box(iron, (double)0.75F, (double)0.0F, (double)0.0625F, (double)0.875F, (double)1.0F, (double)0.125F, dir);
               box(iron, (double)0.75F, (double)0.0F, (double)0.125F, (double)0.8125F, (double)1.0F, (double)0.1875F, dir);
               popColor(old);
            }

            box(icon, (double)0.0F, (double)0.0625F, (double)0.0F, (double)1.0F, (double)0.1875F, (double)0.0625F, dir);
            box(icon, (double)0.0F, (double)0.3125F, (double)0.0F, (double)1.0F, (double)0.4375F, (double)0.0625F, dir);
            box(icon, (double)0.0F, (double)0.5625F, (double)0.0F, (double)1.0F, (double)0.6875F, (double)0.0625F, dir);
            box(icon, (double)0.0F, (double)0.8125F, (double)0.0F, (double)1.0F, (double)0.9375F, (double)0.0625F, dir);
      }

   }

   private static void renderLadderPole(TextureAtlasSprite icon, Direction dir) {
      switch (dir) {
         case DOWN:
         case UP:
            Direction axisDir = dir == Direction.DOWN ? Direction.WEST : Direction.SOUTH;
            box(icon, (double)0.375F, (double)0.0F, (double)0.375F, (double)0.625F, (double)1.0F, (double)0.625F);
            box(icon, (double)0.4375F, (double)0.125F, (double)0.625F, (double)0.5625F, (double)0.1875F, (double)0.9375F, axisDir);
            box(icon, (double)0.4375F, (double)0.1875F, (double)0.875F, (double)0.5625F, (double)0.25F, (double)0.9375F, axisDir);
            box(icon, (double)0.4375F, (double)0.75F, (double)0.0625F, (double)0.5625F, (double)0.8125F, (double)0.375F, axisDir);
            box(icon, (double)0.4375F, (double)0.8125F, (double)0.0625F, (double)0.5625F, (double)0.875F, (double)0.125F, axisDir);
            break;
         default:
            for(double yLow = (double)0.125F; yLow < (double)1.0F; yLow += (double)0.25F) {
               double yHigh = yLow + (double)0.0625F;
               box(icon, (double)0.125F, yLow, (double)0.0F, (double)0.1875F, yHigh, (double)0.125F, dir);
               box(icon, (double)0.8125F, yLow, (double)0.0F, (double)0.875F, yHigh, (double)0.125F, dir);
               box(icon, (double)0.125F, yLow, (double)0.125F, (double)0.875F, yHigh, (double)0.1875F, dir);
            }
      }

   }

   public static void renderFlowerPot(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      TextureAtlasSprite potIcon = icon;
      float[] oldDesignColor = null;
      if (te != null && te.hasDesign()) {
         if (isOverlayPass()) {
            return;
         }

         TextureAtlasSprite designSprite = IconRegistry.getFlowerPotSprite(te.getDesign());
         if (designSprite != null) {
            potIcon = designSprite;
         }

         oldDesignColor = pushColor(1.0F, 1.0F, 1.0F);
      } else if (!isOverlayPass()) {
         if (te != null && te.hasAttribute(TEBase.ATTR_COVER[6])) {
            ItemStack cover = te.getAttribute(TEBase.ATTR_COVER[6]);
            Block coverBlock = BlockProperties.toBlock(cover);
            if ((coverBlock == Blocks.GLASS || coverBlock == Blocks.STAINED_GLASS.pick(net.minecraft.world.item.DyeColor.WHITE)) && IconRegistry.icon_flower_pot_glass != null) {
               potIcon = IconRegistry.icon_flower_pot_glass;
            }
         } else if (IconRegistry.icon_uncovered_solid != null) {
            potIcon = IconRegistry.icon_uncovered_solid;
         }
      }

      box(potIcon, (double)0.375F, (double)0.0F, (double)0.375F, (double)0.625F, (double)0.0625F, (double)0.625F);
      box(potIcon, (double)0.375F, (double)0.0F, (double)0.3125F, (double)0.625F, (double)0.375F, (double)0.375F);
      box(potIcon, (double)0.375F, (double)0.0F, (double)0.625F, (double)0.625F, (double)0.375F, (double)0.6875F);
      box(potIcon, (double)0.3125F, (double)0.0F, (double)0.3125F, (double)0.375F, (double)0.375F, (double)0.6875F);
      box(potIcon, (double)0.625F, (double)0.0F, (double)0.3125F, (double)0.6875F, (double)0.375F, (double)0.6875F);
      if (oldDesignColor != null) {
         popColor(oldDesignColor);
      }

      if (!isOverlayPass()) {
         boolean hasPlant = te != null && te.hasAttribute((byte)22);
         boolean hasSoil = te != null && te.hasAttribute((byte)23);
         if (hasSoil || hasPlant) {
            float[] old = pushColor(1.0F, 1.0F, 1.0F);
            BlockState soilState = Blocks.DIRT.defaultBlockState();
            if (hasSoil) {
               ItemStack soil = te.getAttribute((byte)23);
               Block soilBlock = soil.isEmpty() ? Blocks.AIR : Block.byItem(soil.getItem());
               if (soilBlock != Blocks.AIR) {
                  soilState = soilBlock.defaultBlockState();
               }
            }

            box(stateSprite(soilState), (double)0.375F, (double)0.0625F, (double)0.375F, (double)0.625F, (double)0.25F, (double)0.625F);
            if (hasPlant) {
               ItemStack plant = te.getAttribute((byte)22);
               Block plantBlock = plant.isEmpty() ? Blocks.AIR : Block.byItem(plant.getItem());
               if (plantBlock != Blocks.AIR) {
                  BlockState plantState = plantBlock.defaultBlockState();
                  int color = -1;
                  if (world != null && pos != null) {
                     color = SlopeRenderHelper.tintColor(plantState, world, pos);
                  }

                  if (color != -1) {
                     pushColor(color);
                  }

                  renderCrossedPlant(stateSprite(plantState), (double)0.25F, (double)0.75F, 0.3375);
               }
            }

            popColor(old);
         }
      }
   }

   private static void renderCrossedPlant(TextureAtlasSprite sprite, double yBase, double height, double half) {
      SlopeRenderHelper.setRenderBounds((double)0.25F, (double)0.25F, (double)0.25F, (double)0.75F, (double)0.75F, (double)0.75F);
      TextureAtlasSprite s = SlopeRenderHelper.beginCustomFace(Direction.UP, sprite);
      if (s != null) {
         double u0 = (double)s.getU0();
         double u1 = (double)s.getU1();
         double v0 = (double)s.getV0();
         double v1 = (double)s.getV1();
         double x0 = (double)0.5F - half;
         double x1 = (double)0.5F + half;
         double z0 = (double)0.5F - half;
         double z1 = (double)0.5F + half;
         double y1 = yBase + height;
         quadDoubleSided(new double[]{x0, y1, z0, u0, v0}, new double[]{x0, yBase, z0, u0, v1}, new double[]{x1, yBase, z1, u1, v1}, new double[]{x1, y1, z1, u1, v0});
         quadDoubleSided(new double[]{x0, y1, z1, u0, v0}, new double[]{x0, yBase, z1, u0, v1}, new double[]{x1, yBase, z0, u1, v1}, new double[]{x1, y1, z0, u1, v0});
      }
   }

   public static void renderLever(TEBase te, TextureAtlasSprite icon) {
      Direction dir = LEVER.getDirection(te);
      boolean axisX = LEVER.getAxis(te) == Lever.Axis.X;
      double offset = (double)0.1875F;
      switch (dir) {
         case DOWN:
            if (axisX) {
               box(icon, 0.2, (double)1.0F - offset, (double)0.5F - offset, 0.8, (double)1.0F, (double)0.5F + offset);
            } else {
               box(icon, (double)0.5F - offset, (double)1.0F - offset, 0.2, (double)0.5F + offset, (double)1.0F, 0.8);
            }
            break;
         case UP:
            if (axisX) {
               box(icon, 0.2, (double)0.0F, (double)0.5F - offset, 0.8, offset, (double)0.5F + offset);
            } else {
               box(icon, (double)0.5F - offset, (double)0.0F, 0.2, (double)0.5F + offset, offset, 0.8);
            }
            break;
         default:
            box(icon, (double)0.5F - offset, 0.2, (double)0.0F, (double)0.5F + offset, 0.8, offset, dir);
      }

      if (!isOverlayPass()) {
         renderLeverHandle(te, dir, axisX);
      }

   }

   private static void rotX(double[] v, double a) {
      double c = Math.cos(a);
      double s = Math.sin(a);
      double y = v[1] * c + v[2] * s;
      double z = v[2] * c - v[1] * s;
      v[1] = y;
      v[2] = z;
   }

   private static void rotY(double[] v, double a) {
      double c = Math.cos(a);
      double s = Math.sin(a);
      double x = v[0] * c + v[2] * s;
      double z = v[2] * c - v[0] * s;
      v[0] = x;
      v[2] = z;
   }

   private static void rotZ(double[] v, double a) {
      double c = Math.cos(a);
      double s = Math.sin(a);
      double x = v[0] * c + v[1] * s;
      double y = v[1] * c - v[0] * s;
      v[0] = x;
      v[1] = y;
   }

   private static void renderLeverHandle(TEBase te, Direction dir, boolean rotateLever) {
      boolean toggleState = LEVER.getState(te) == 1;
      TextureAtlasSprite iconBase = IconRegistry.icon_lever;
      if (iconBase == null) {
         iconBase = SlopeRenderHelper.spriteForState(Blocks.LEVER.defaultBlockState(), Direction.NORTH);
      }

      double[][] v = new double[][]{{(double)-0.0625F, (double)0.0F, (double)-0.0625F}, {(double)0.0625F, (double)0.0F, (double)-0.0625F}, {(double)0.0625F, (double)0.0F, (double)0.0625F}, {(double)-0.0625F, (double)0.0F, (double)0.0625F}, {(double)-0.0625F, (double)0.625F, (double)-0.0625F}, {(double)0.0625F, (double)0.625F, (double)-0.0625F}, {(double)0.0625F, (double)0.625F, (double)0.0625F}, {(double)-0.0625F, (double)0.625F, (double)0.0625F}};
      double tilt = 0.6981317007977318;

      for(double[] vec : v) {
         if (toggleState) {
            vec[2] -= (double)0.0625F;
            rotX(vec, 0.6981317007977318);
         } else {
            vec[2] += (double)0.0625F;
            rotX(vec, -0.6981317007977318);
         }

         if (dir.get3DDataValue() < 2) {
            if (dir == Direction.DOWN) {
               rotZ(vec, Math.PI);
            }

            if (rotateLever) {
               rotY(vec, (Math.PI / 2D));
            }

            vec[0] += (double)0.5F;
            vec[1] += dir == Direction.UP ? (double)0.125F : (double)0.875F;
            vec[2] += (double)0.5F;
         } else {
            vec[1] -= (double)0.375F;
            rotX(vec, (Math.PI / 2D));
            switch (dir) {
               case EAST:
                  rotY(vec, (-Math.PI / 2D));
                  break;
               case WEST:
                  rotY(vec, (Math.PI / 2D));
                  break;
               case SOUTH:
                  rotY(vec, Math.PI);
            }

            vec[0] += (double)0.5F;
            vec[1] += (double)0.5F;
            vec[2] += (double)0.5F;
         }
      }

      int[][] faces = new int[][]{{0, 1, 2, 3}, {7, 6, 5, 4}, {1, 0, 4, 5}, {2, 1, 5, 6}, {3, 2, 6, 7}, {0, 3, 7, 4}};
      Direction[] shade = new Direction[]{Direction.DOWN, Direction.UP, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
      float[] old = pushColor(1.0F, 1.0F, 1.0F);

      for(int idx = 0; idx < 6; ++idx) {
         SlopeRenderHelper.setRenderBounds((double)0.25F, (double)0.25F, (double)0.25F, (double)0.75F, (double)0.75F, (double)0.75F);
         TextureAtlasSprite icon = SlopeRenderHelper.beginCustomFace(shade[idx], iconBase);
         if (icon != null) {
            double uMin = (double)icon.getU((float)((7.0F)/16.0F));
            double uMax = (double)icon.getU((float)((9.0F)/16.0F));
            double vMin = (double)icon.getV((float)((6.0F)/16.0F));
            double vMax = idx < 2 ? (double)icon.getV((float)((8.0F)/16.0F)) : (double)icon.getV1();
            double[] a = v[faces[idx][0]];
            double[] b = v[faces[idx][1]];
            double[] c = v[faces[idx][2]];
            double[] d = v[faces[idx][3]];
            quad(new double[]{a[0], a[1], a[2], uMin, vMax}, new double[]{b[0], b[1], b[2], uMax, vMax}, new double[]{c[0], c[1], c[2], uMax, vMin}, new double[]{d[0], d[1], d[2], uMin, vMin});
         }
      }

      popColor(old);
   }

   public static void renderButton(TEBase te, TextureAtlasSprite icon) {
      BlockState bState = te.getBlockState();
      double depth = BUTTON.getState(te) == 1 ? (double)0.0625F : (double)0.125F;
      if (bState != null && bState.hasProperty(com.astryxion.carpentersblocks.block.BlockCarpentersButton.FACE) && bState.hasProperty(com.astryxion.carpentersblocks.block.BlockCarpentersButton.FACING)) {
         net.minecraft.world.phys.AABB aabb = ((com.astryxion.carpentersblocks.block.BlockCarpentersButton)bState.getBlock()).getShape(bState, te.getLevel(), te.getBlockPos());
         double y0 = aabb.minY;
         double y1 = aabb.maxY;
         if (bState.getValue(com.astryxion.carpentersblocks.block.BlockCarpentersButton.FACE) == net.minecraft.world.level.block.state.properties.AttachFace.FLOOR) {
            y1 = depth;
         } else if (bState.getValue(com.astryxion.carpentersblocks.block.BlockCarpentersButton.FACE) == net.minecraft.world.level.block.state.properties.AttachFace.CEILING) {
            y0 = (double)1.0F - depth;
         } else {
            Direction facing = (Direction)bState.getValue(com.astryxion.carpentersblocks.block.BlockCarpentersButton.FACING);
            switch (facing) {
               case NORTH:
                  SlopeRenderHelper.renderBox(aabb.minX, aabb.minY, (double)1.0F - depth, aabb.maxX, aabb.maxY, aabb.maxZ, icon);
                  return;
               case SOUTH:
                  SlopeRenderHelper.renderBox(aabb.minX, aabb.minY, aabb.minZ, aabb.maxX, aabb.maxY, depth, icon);
                  return;
               case WEST:
                  SlopeRenderHelper.renderBox((double)1.0F - depth, aabb.minY, aabb.minZ, aabb.maxX, aabb.maxY, aabb.maxZ, icon);
                  return;
               case EAST:
                  SlopeRenderHelper.renderBox(aabb.minX, aabb.minY, aabb.minZ, depth, aabb.maxY, aabb.maxZ, icon);
                  return;
               default:
                  break;
            }
         }

         SlopeRenderHelper.renderBox(aabb.minX, y0, aabb.minZ, aabb.maxX, y1, aabb.maxZ, icon);
      } else {
         Direction dir = BUTTON.getDirection(te);
         box(icon, (double)0.3125F, (double)0.375F, (double)0.0F, (double)0.6875F, (double)0.625F, depth, dir);
      }
   }

   public static void renderGate(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      Block block = te.getBlockState().getBlock();
      int type = Gate.getType(te);
      boolean isOpen = Gate.getState(te) == 1;
      boolean yn = world.getBlockState(pos.below()).getBlock() == block;
      boolean yp = world.getBlockState(pos.above()).getBlock() == block;
      Direction dir;
      if (Gate.getFacing(te) == 1) {
         dir = Gate.getDirOpen(te) == 1 ? Direction.NORTH : Direction.SOUTH;
      } else {
         dir = Gate.getDirOpen(te) == 1 ? Direction.EAST : Direction.WEST;
      }

      switch (type) {
         case 4:
            renderGatePicket(icon, dir, isOpen, yn, yp);
            break;
         case 5:
            renderGateShadowbox(icon, dir, isOpen, yn, yp);
            break;
         case 6:
            renderGateWall(icon, dir, isOpen, yp);
            break;
         default:
            renderGateVanilla(icon, dir, type, isOpen, yn, yp);
      }

   }

   private static void renderGateVanilla(TextureAtlasSprite icon, Direction dir, int type, boolean isOpen, boolean yn, boolean yp) {
      double yOffset = (double)type * (double)0.0625F;
      boolean singlePlank = type == 3;
      double yMin = yn ? (double)0.0F : (double)0.3125F - yOffset;
      box(icon, (double)0.4375F, yMin, (double)0.0F, (double)0.5625F, (double)1.0F, (double)0.125F, dir);
      box(icon, (double)0.4375F, yMin, (double)0.875F, (double)0.5625F, (double)1.0F, (double)1.0F, dir);
      if (isOpen) {
         if (!singlePlank) {
            yMin = yn ? (double)0.0F : (double)0.375F - yOffset;
            double yMax = yp ? (double)1.0F : (double)0.9375F;
            box(icon, (double)0.8125F, yMin, (double)0.0F, (double)0.9375F, yMax, (double)0.125F, dir);
            box(icon, (double)0.8125F, yMin, (double)0.875F, (double)0.9375F, yMax, (double)1.0F, dir);
            yMin = (double)0.375F - yOffset;
            box(icon, (double)0.5625F, yMin, (double)0.0F, (double)0.8125F, (double)0.5625F, (double)0.125F, dir);
            box(icon, (double)0.5625F, yMin, (double)0.875F, (double)0.8125F, (double)0.5625F, (double)1.0F, dir);
            yMin = (double)0.75F - yOffset;
            box(icon, (double)0.5625F, yMin, (double)0.0F, (double)0.8125F, (double)0.9375F, (double)0.125F, dir);
            box(icon, (double)0.5625F, yMin, (double)0.875F, (double)0.8125F, (double)0.9375F, (double)1.0F, dir);
         } else {
            yMin = yn ? (double)0.0F : (double)0.1875F;
            double yMax = yp ? (double)1.0F : (double)0.9375F;
            box(icon, (double)0.5625F, yMin, (double)0.0F, (double)0.9375F, yMax, (double)0.125F, dir);
            box(icon, (double)0.5625F, yMin, (double)0.875F, (double)0.9375F, yMax, (double)1.0F, dir);
         }
      } else if (!singlePlank) {
         yMin = yn ? (double)0.0F : (double)0.375F - yOffset;
         double yMax = yp ? (double)1.0F : (double)0.9375F;
         box(icon, (double)0.4375F, yMin, (double)0.375F, (double)0.5625F, yMax, (double)0.5F, dir);
         box(icon, (double)0.4375F, yMin, (double)0.5F, (double)0.5625F, yMax, (double)0.625F, dir);
         yMin = (double)0.375F - yOffset;
         box(icon, (double)0.4375F, yMin, (double)0.625F, (double)0.5625F, (double)0.5625F, (double)0.875F, dir);
         box(icon, (double)0.4375F, yMin, (double)0.125F, (double)0.5625F, (double)0.5625F, (double)0.375F, dir);
         yMin = (double)0.75F - yOffset;
         box(icon, (double)0.4375F, yMin, (double)0.625F, (double)0.5625F, (double)0.9375F, (double)0.875F, dir);
         box(icon, (double)0.4375F, yMin, (double)0.125F, (double)0.5625F, (double)0.9375F, (double)0.375F, dir);
      } else {
         yMin = yn ? (double)0.0F : (double)0.375F - yOffset;
         double yMax = yp ? (double)1.0F : (double)0.9375F;
         box(icon, (double)0.4375F, yMin, (double)0.125F, (double)0.5625F, yMax, (double)0.875F, dir);
      }

   }

   private static void renderGatePicket(TextureAtlasSprite icon, Direction dir, boolean isOpen, boolean yn, boolean yp) {
      if (isOpen) {
         if (!yp) {
            box(icon, (double)0.5F, (double)0.625F, (double)0.0625F, (double)1.0F, (double)0.6875F, (double)0.1875F, dir);
            box(icon, (double)0.5F, (double)0.625F, (double)0.8125F, (double)1.0F, (double)0.6875F, (double)0.9375F, dir);
         }

         if (!yn) {
            box(icon, (double)0.5F, (double)0.1875F, (double)0.0625F, (double)1.0F, (double)0.25F, (double)0.1875F, dir);
            box(icon, (double)0.5F, (double)0.1875F, (double)0.8125F, (double)1.0F, (double)0.25F, (double)0.9375F, dir);
         }

         double yMin = yn ? (double)0.0F : (double)0.0625F;
         double yMax = yp ? (double)1.0F : (double)0.8125F;
         box(icon, (double)0.5F, yMin, (double)0.0F, (double)0.5625F, yMax, (double)0.0625F, dir);
         box(icon, (double)0.5F, yMin, (double)0.1875F, (double)0.5625F, yMax, (double)0.25F, dir);
         box(icon, (double)0.5F, yMin, (double)0.75F, (double)0.5625F, yMax, (double)0.8125F, dir);
         box(icon, (double)0.5F, yMin, (double)0.9375F, (double)0.5625F, yMax, (double)1.0F, dir);
         yMax = yp ? (double)1.0F : (double)0.875F;
         box(icon, (double)0.6875F, yMin, (double)0.0F, (double)0.8125F, yMax, (double)0.0625F, dir);
         box(icon, (double)0.6875F, yMin, (double)0.1875F, (double)0.8125F, yMax, (double)0.25F, dir);
         box(icon, (double)0.6875F, yMin, (double)0.75F, (double)0.8125F, yMax, (double)0.8125F, dir);
         box(icon, (double)0.6875F, yMin, (double)0.9375F, (double)0.8125F, yMax, (double)1.0F, dir);
         box(icon, (double)0.9375F, yMin, (double)0.0F, (double)1.0F, yMax, (double)0.0625F, dir);
         box(icon, (double)0.9375F, yMin, (double)0.1875F, (double)1.0F, yMax, (double)0.25F, dir);
         box(icon, (double)0.9375F, yMin, (double)0.75F, (double)1.0F, yMax, (double)0.8125F, dir);
         box(icon, (double)0.9375F, yMin, (double)0.9375F, (double)1.0F, yMax, (double)1.0F, dir);
      } else {
         if (!yp) {
            box(icon, (double)0.4375F, (double)0.625F, (double)0.0F, (double)0.5625F, (double)0.6875F, (double)1.0F, dir);
         }

         if (!yn) {
            box(icon, (double)0.4375F, (double)0.1875F, (double)0.0F, (double)0.5625F, (double)0.25F, (double)1.0F, dir);
         }

         double yMin = yn ? (double)0.0F : (double)0.0625F;
         double yMax = yp ? (double)1.0F : (double)0.8125F;
         box(icon, (double)0.5625F, yMin, (double)0.0F, (double)0.625F, yMax, (double)0.0625F, dir);
         box(icon, (double)0.375F, yMin, (double)0.0F, (double)0.4375F, yMax, (double)0.0625F, dir);
         box(icon, (double)0.5625F, yMin, (double)0.9375F, (double)0.625F, yMax, (double)1.0F, dir);
         box(icon, (double)0.375F, yMin, (double)0.9375F, (double)0.4375F, yMax, (double)1.0F, dir);
         yMax = yp ? (double)1.0F : (double)0.875F;
         box(icon, (double)0.5625F, yMin, (double)0.1875F, (double)0.625F, yMax, (double)0.3125F, dir);
         box(icon, (double)0.375F, yMin, (double)0.1875F, (double)0.4375F, yMax, (double)0.3125F, dir);
         box(icon, (double)0.5625F, yMin, (double)0.4375F, (double)0.625F, yMax, (double)0.5625F, dir);
         box(icon, (double)0.375F, yMin, (double)0.4375F, (double)0.4375F, yMax, (double)0.5625F, dir);
         box(icon, (double)0.5625F, yMin, (double)0.6875F, (double)0.625F, yMax, (double)0.8125F, dir);
         box(icon, (double)0.375F, yMin, (double)0.6875F, (double)0.4375F, yMax, (double)0.8125F, dir);
      }

   }

   private static void renderGateShadowbox(TextureAtlasSprite icon, Direction dir, boolean isOpen, boolean yn, boolean yp) {
      if (isOpen) {
         if (!yp) {
            box(icon, (double)0.5F, (double)0.75F, (double)0.0625F, (double)1.0F, (double)0.875F, (double)0.1875F, dir);
            box(icon, (double)0.5F, (double)0.75F, (double)0.8125F, (double)1.0F, (double)0.875F, (double)0.9375F, dir);
         }

         if (!yn) {
            box(icon, (double)0.5F, (double)0.125F, (double)0.0625F, (double)1.0F, (double)0.25F, (double)0.1875F, dir);
            box(icon, (double)0.5F, (double)0.125F, (double)0.8125F, (double)1.0F, (double)0.25F, (double)0.9375F, dir);
         }

         box(icon, (double)0.5F, (double)0.0F, (double)0.0F, (double)0.75F, (double)1.0F, (double)0.0625F, dir);
         box(icon, (double)0.75F, (double)0.0F, (double)0.1875F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
         box(icon, (double)0.5F, (double)0.0F, (double)0.75F, (double)0.75F, (double)1.0F, (double)0.8125F, dir);
         box(icon, (double)0.75F, (double)0.0F, (double)0.9375F, (double)1.0F, (double)1.0F, (double)1.0F, dir);
      } else {
         if (!yp) {
            box(icon, (double)0.4375F, (double)0.75F, (double)0.0F, (double)0.5625F, (double)0.875F, (double)1.0F, dir);
         }

         if (!yn) {
            box(icon, (double)0.4375F, (double)0.125F, (double)0.0F, (double)0.5625F, (double)0.25F, (double)1.0F, dir);
         }

         box(icon, (double)0.5625F, (double)0.0F, (double)0.0F, (double)0.625F, (double)1.0F, (double)0.25F, dir);
         box(icon, (double)0.375F, (double)0.0F, (double)0.25F, (double)0.4375F, (double)1.0F, (double)0.5F, dir);
         box(icon, (double)0.5625F, (double)0.0F, (double)0.5F, (double)0.625F, (double)1.0F, (double)0.75F, dir);
         box(icon, (double)0.375F, (double)0.0F, (double)0.75F, (double)0.4375F, (double)1.0F, (double)1.0F, dir);
      }

   }

   private static void renderGateWall(TextureAtlasSprite icon, Direction dir, boolean isOpen, boolean yp) {
      double yMax = yp ? (double)1.0F : (double)0.8125F;
      if (isOpen) {
         box(icon, (double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, yMax, (double)0.125F, dir);
         box(icon, (double)0.5F, (double)0.0F, (double)0.875F, (double)1.0F, yMax, (double)1.0F, dir);
      } else {
         box(icon, (double)0.4375F, (double)0.0F, (double)0.0F, (double)0.5625F, yMax, (double)1.0F, dir);
      }

   }

   public static void renderHatch(TEBase te, TextureAtlasSprite icon) {
      int type = Hatch.getType(te);
      boolean isHigh = Hatch.getBlockPos(te) == 1;
      boolean isOpen = Hatch.getState(te) == 1;
      Direction baseDir;
      switch (Hatch.getDir(te)) {
         case 0:
         default:
            baseDir = Direction.SOUTH;
            break;
         case 1:
            baseDir = Direction.NORTH;
            break;
         case 2:
            baseDir = Direction.EAST;
            break;
         case 3:
            baseDir = Direction.WEST;
      }

      Direction side = isOpen ? baseDir : (isHigh ? Direction.UP : Direction.DOWN);
      boolean overlay = isOverlayPass();
      switch (type) {
         case 0:
         default:
            box(icon, (double)0.0F, (double)0.0F, (double)0.875F, (double)1.0F, (double)1.0F, (double)1.0F, side);
            if (!overlay) {
               renderHatchHandle(type, side, baseDir, isOpen, isHigh, true, false);
            }
            break;
         case 1:
         case 2:
            renderHatchFrame(icon, side);
            if (!overlay) {
               renderHatchPane(orFallback(type == 2 ? IconRegistry.icon_hatch_screen : IconRegistry.icon_hatch_glass, icon), side);
               renderHatchHandle(type, side, baseDir, isOpen, isHigh, true, true);
            }
            break;
         case 3:
            box(icon, (double)0.1875F, (double)0.4375F, (double)0.875F, (double)0.8125F, (double)0.5625F, (double)0.9375F, side);
            box(icon, (double)0.4375F, (double)0.1875F, (double)0.875F, (double)0.5625F, (double)0.4375F, (double)0.9375F, side);
            box(icon, (double)0.4375F, (double)0.5625F, (double)0.875F, (double)0.5625F, (double)0.8125F, (double)0.9375F, side);
            renderHatchFrame(icon, side);
            if (!overlay) {
               renderHatchPane(orFallback(IconRegistry.icon_hatch_french_glass, icon), side);
               renderHatchHandle(type, side, baseDir, isOpen, isHigh, true, true);
            }
            break;
         case 4:
            box(icon, (double)0.1875F, (double)0.1875F, (double)0.875F, (double)0.8125F, (double)0.8125F, (double)0.9375F, side);
            box(icon, (double)0.3125F, (double)0.3125F, (double)0.8125F, (double)0.6875F, (double)0.6875F, (double)1.0F, side);
            renderHatchFrame(icon, side);
            if (!overlay) {
               renderHatchHandle(type, side, baseDir, isOpen, isHigh, true, true);
            }
      }

   }

   private static void renderHatchFrame(TextureAtlasSprite icon, Direction side) {
      box(icon, (double)0.0F, (double)0.0F, (double)0.8125F, (double)0.1875F, (double)1.0F, (double)1.0F, side);
      box(icon, (double)0.1875F, (double)0.8125F, (double)0.8125F, (double)0.8125F, (double)1.0F, (double)1.0F, side);
      box(icon, (double)0.1875F, (double)0.0F, (double)0.8125F, (double)0.8125F, (double)0.1875F, (double)1.0F, side);
      box(icon, (double)0.8125F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F, side);
   }

   private static void renderHatchPane(TextureAtlasSprite icon, Direction side) {
      double[] b = PANE_BOUNDS[side.get3DDataValue()];
      float[] old = pushColor(1.0F, 1.0F, 1.0F);
      SlopeRenderHelper.setRenderBounds(b[0], b[1], b[2], b[3], b[4], b[5]);
      switch (side.getAxis()) {
         case Y:
            SlopeRenderHelper.renderFaceYNeg(icon);
            SlopeRenderHelper.renderFaceYPos(icon);
            break;
         case Z:
            SlopeRenderHelper.renderFaceZNeg(icon);
            SlopeRenderHelper.renderFaceZPos(icon);
            break;
         case X:
            SlopeRenderHelper.renderFaceXNeg(icon);
            SlopeRenderHelper.renderFaceXPos(icon);
      }

      popColor(old);
   }

   private static void renderHatchHandle(int type, Direction side, Direction baseDir, boolean isOpen, boolean isHigh, boolean renderInterior, boolean renderExterior) {
      if (renderInterior || renderExterior) {
         TextureAtlasSprite iron = ironSprite();
         float[] old = pushColor(1.0F, 1.0F, 1.0F);
         double zOffset = type == 0 ? (double)0.125F : (double)0.1875F;
         double yMin = isHigh ? (double)0.0625F : (double)0.875F;
         double yMax = isHigh ? (double)0.125F : (double)0.9375F;
         double ox = (double)side.getStepX();
         double oy = (double)side.getStepY();
         double oz = (double)side.getStepZ();
         if (renderInterior) {
            if (isOpen) {
               Direction dir = side.getOpposite();
               boxOffset(iron, ox, oy, oz, (double)0.375F, yMin, (double)0.9375F, (double)0.4375F, yMax, (double)1.0F, dir);
               boxOffset(iron, ox, oy, oz, (double)0.5625F, yMin, (double)0.9375F, (double)0.625F, yMax, (double)1.0F, dir);
               boxOffset(iron, ox, oy, oz, (double)0.375F, yMin, (double)0.875F, (double)0.625F, yMax, (double)0.9375F, dir);
            } else {
               Direction dir = isHigh ? baseDir : baseDir.getOpposite();
               box(iron, (double)0.375F, yMin, (double)0.9375F - zOffset, (double)0.4375F, yMax, (double)1.0F - zOffset, side, dir);
               box(iron, (double)0.5625F, yMin, (double)0.9375F - zOffset, (double)0.625F, yMax, (double)1.0F - zOffset, side, dir);
               box(iron, (double)0.375F, yMin, (double)0.875F - zOffset, (double)0.625F, yMax, (double)0.9375F - zOffset, side, dir);
            }
         }

         if (renderExterior) {
            if (isOpen) {
               box(iron, (double)0.375F, yMin, (double)0.9375F - zOffset, (double)0.4375F, yMax, (double)1.0F - zOffset, baseDir);
               box(iron, (double)0.5625F, yMin, (double)0.9375F - zOffset, (double)0.625F, yMax, (double)1.0F - zOffset, baseDir);
               box(iron, (double)0.375F, yMin, (double)0.875F - zOffset, (double)0.625F, yMax, (double)0.9375F - zOffset, baseDir);
            } else {
               Direction dir1 = side.getOpposite();
               Direction dir2 = !isHigh ? baseDir.getOpposite() : baseDir;
               boxOffset(iron, ox, oy, oz, (double)0.375F, yMin, (double)0.9375F, (double)0.4375F, yMax, (double)1.0F, dir1, dir2);
               boxOffset(iron, ox, oy, oz, (double)0.5625F, yMin, (double)0.9375F, (double)0.625F, yMax, (double)1.0F, dir1, dir2);
               boxOffset(iron, ox, oy, oz, (double)0.375F, yMin, (double)0.875F, (double)0.625F, yMax, (double)0.9375F, dir1, dir2);
            }
         }

         popColor(old);
      }
   }

   private static boolean bedParallel(TEBase te, BlockGetter world, BlockPos pos, Direction dir, boolean positive) {
      BlockPos p;
      if (dir.getAxis() == Axis.Z) {
         p = positive ? pos.east() : pos.west();
      } else {
         p = positive ? pos.south() : pos.north();
      }

      if (world.getBlockState(p).getBlock() != te.getBlockState().getBlock()) {
         return false;
      } else {
         BlockEntity tile = world.getBlockEntity(p);
         if (!(tile instanceof TEBase)) {
            return false;
         } else {
            TEBase adj = (TEBase)tile;
            return Bed.isHeadOfBed(te) == Bed.isHeadOfBed(adj) && Bed.getDirection(te) == Bed.getDirection(adj);
         }
      }
   }

   public static void renderBed(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      TEBase opposite = Bed.getOppositeTE(te);
      if (opposite != null) {
         boolean isHead = Bed.isHeadOfBed(te);
         TEBase teHead = isHead ? te : opposite;
         TEBase teFoot = isHead ? opposite : te;
         Direction dir = Bed.getDirection(te);
         if (dir.getAxis() == Axis.Y) {
            dir = Direction.NORTH;
         }

         boolean parNeg = bedParallel(te, world, pos, dir, false);
         boolean parPos = bedParallel(te, world, pos, dir, true);
         boolean isOccupied = Bed.isOccupied(teHead) || Bed.isOccupied(teFoot);
         if (!isOverlayPass()) {
            float[] old = pushColor(1.0F, 1.0F, 1.0F);
            String design = te.hasDesign() ? te.getDesign() : (teFoot != null && teFoot.hasDesign() ? teFoot.getDesign() : (teHead != null && teHead.hasDesign() ? teHead.getDesign() : null));
            TextureAtlasSprite[] designSprites = design != null && !design.isEmpty() ? IconRegistry.getBedSprites(design) : null;
            int[] rotateTop = new int[]{2, 0, 1, 3};
            int valDir = Math.max(0, Math.min(3, dir.get3DDataValue() - 2));
            SlopeRenderHelper.uvRotateTop = SlopeRenderHelper.uvRotateBottom = rotateTop[valDir];
            if (isHead) {
               TextureAtlasSprite pillowSprite = designSprites != null && designSprites.length == 8 ? designSprites[0] : orFallback(IconRegistry.icon_bed_pillow, woolSprite(0));
               box(pillowSprite, (double)0.125F, (double)0.5625F, (double)0.1875F, (double)0.875F, (double)0.6875F, (double)0.5625F, dir);
            }

            int blanketMeta = teFoot.hasAttribute(TEBase.ATTR_DYE[6]) ? DyeHandler.getVanillaDmgValue(teFoot.getAttribute(TEBase.ATTR_DYE[6])) : 0;
            TextureAtlasSprite blanket = woolSprite(blanketMeta);
            double yTop = isOccupied ? (double)0.875F : (double)0.625F;
            double depth = (double)0.3125F;
            SlopeRenderHelper.floatingIcon = true;
            if (designSprites != null && designSprites.length == 8) {
               int[] idxHead = new int[]{2, 2, 2, 7, 1, 3};
               int[] idxFoot = new int[]{5, 5, 2, 7, 4, 6};
               int[][] idxRot = new int[][]{{3, 2, 5, 4}, {2, 3, 4, 5}, {4, 5, 3, 2}, {5, 4, 2, 3}};
               int[] chosen = isHead ? idxHead : idxFoot;
               TextureAtlasSprite[] blanketSprites = new TextureAtlasSprite[6];
               blanketSprites[0] = designSprites[chosen[0]];
               blanketSprites[1] = designSprites[chosen[1]];
               blanketSprites[2] = designSprites[chosen[idxRot[valDir][0]]];
               blanketSprites[3] = designSprites[chosen[idxRot[valDir][1]]];
               blanketSprites[4] = designSprites[chosen[idxRot[valDir][2]]];
               blanketSprites[5] = designSprites[chosen[idxRot[valDir][3]]];
               TextureAtlasSprite[] prevSprites = SlopeRenderHelper.faceSprites;
               SlopeRenderHelper.faceSprites = blanketSprites;
               if (isHead) {
                  box(blanketSprites[1], (double)0.0625F, yTop - (double)0.0625F, (double)0.5F, (double)0.9375F, yTop, (double)1.0F, dir);
                  box(blanketSprites[1], (double)0.0F, yTop - depth, (double)0.5F, (double)0.0625F, yTop, (double)1.0F, dir);
                  box(blanketSprites[1], (double)0.9375F, yTop - depth, (double)0.5F, (double)1.0F, yTop, (double)1.0F, dir);
               } else {
                  box(blanketSprites[1], (double)0.0625F, yTop - (double)0.0625F, (double)0.0F, (double)0.9375F, yTop, (double)0.9375F, dir);
                  box(blanketSprites[1], (double)0.0F, yTop - depth, (double)0.0F, (double)0.0625F, yTop, (double)1.0F, dir);
                  box(blanketSprites[1], (double)0.9375F, yTop - depth, (double)0.0F, (double)1.0F, yTop, (double)1.0F, dir);
                  box(blanketSprites[1], (double)0.0625F, yTop - depth, (double)0.9375F, (double)0.9375F, yTop, (double)1.0F, dir);
               }

               SlopeRenderHelper.faceSprites = prevSprites;
            } else if (isHead) {
               box(blanket, (double)0.0625F, yTop - (double)0.0625F, (double)0.5F, (double)0.9375F, yTop, (double)1.0F, dir);
               box(blanket, (double)0.0F, yTop - depth, (double)0.5F, (double)0.0625F, yTop, (double)1.0F, dir);
               box(blanket, (double)0.9375F, yTop - depth, (double)0.5F, (double)1.0F, yTop, (double)1.0F, dir);
            } else {
               box(blanket, (double)0.0625F, yTop - (double)0.0625F, (double)0.0F, (double)0.9375F, yTop, (double)0.9375F, dir);
               box(blanket, (double)0.0F, yTop - depth, (double)0.0F, (double)0.0625F, yTop, (double)1.0F, dir);
               box(blanket, (double)0.9375F, yTop - depth, (double)0.0F, (double)1.0F, yTop, (double)1.0F, dir);
               box(blanket, (double)0.0625F, yTop - depth, (double)0.9375F, (double)0.9375F, yTop, (double)1.0F, dir);
            }

            SlopeRenderHelper.floatingIcon = false;
            SlopeRenderHelper.uvRotateBottom = 0;
            SlopeRenderHelper.uvRotateTop = 0;
            renderBedMattress(woolSprite(0), dir, isHead, parNeg, parPos);
            popColor(old);
         }

         float[] old;
         if (teHead.hasAttribute(TEBase.ATTR_DYE[6]) && !isOverlayPass()) {
            old = pushColor(DyeHandler.getColor(teHead.getAttribute(TEBase.ATTR_DYE[6])));
         } else if (!isOverlayPass()) {
            old = pushColor(1.0F, 1.0F, 1.0F);
         } else {
            old = pushColor(SlopeRenderHelper.baseR, SlopeRenderHelper.baseG, SlopeRenderHelper.baseB);
         }

         renderBedFrame(icon, dir, isHead, parNeg, parPos);
         popColor(old);
      }
   }

   private static void renderBedMattress(TextureAtlasSprite wool, Direction dir, boolean isHead, boolean parNeg, boolean parPos) {
      switch (dir) {
         case NORTH:
            SlopeRenderHelper.renderBox(parNeg ? (double)0.0F : (double)0.0625F, (double)0.3125F, isHead ? (double)0.0F : (double)0.0625F, parPos ? (double)1.0F : (double)0.9375F, (double)0.5625F, isHead ? (double)0.875F : (double)1.0F, wool);
            break;
         case EAST:
            SlopeRenderHelper.renderBox(isHead ? (double)0.125F : (double)0.0F, (double)0.3125F, parNeg ? (double)0.0F : (double)0.0625F, isHead ? (double)1.0F : (double)0.9375F, (double)0.5625F, parPos ? (double)1.0F : (double)0.9375F, wool);
            break;
         case WEST:
            SlopeRenderHelper.renderBox(isHead ? (double)0.0F : (double)0.0625F, (double)0.3125F, parNeg ? (double)0.0F : (double)0.0625F, isHead ? (double)0.875F : (double)1.0F, (double)0.5625F, parPos ? (double)1.0F : (double)0.9375F, wool);
            break;
         case SOUTH:
            SlopeRenderHelper.renderBox(parNeg ? (double)0.0F : (double)0.0625F, (double)0.3125F, isHead ? (double)0.125F : (double)0.0F, parPos ? (double)1.0F : (double)0.9375F, (double)0.5625F, isHead ? (double)1.0F : (double)0.9375F, wool);
      }

   }

   private static void renderBedFrame(TextureAtlasSprite icon, Direction dir, boolean isHead, boolean parNeg, boolean parPos) {
      switch (dir) {
         case NORTH:
            if (isHead) {
               SlopeRenderHelper.renderBox((double)0.0F, parNeg ? (double)0.1875F : (double)0.0F, (double)0.875F, (double)0.125F, parNeg ? (double)0.875F : (double)1.0F, (double)1.0F, icon);
               SlopeRenderHelper.renderBox((double)0.875F, parPos ? (double)0.1875F : (double)0.0F, (double)0.875F, (double)1.0F, parPos ? (double)0.875F : (double)1.0F, (double)1.0F, icon);
            } else {
               if (!parNeg) {
                  SlopeRenderHelper.renderBox((double)0.0F, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.1875F, (double)0.125F, icon);
               }

               if (!parPos) {
                  SlopeRenderHelper.renderBox((double)0.875F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.1875F, (double)0.125F, icon);
               }
            }
            break;
         case EAST:
            if (isHead) {
               SlopeRenderHelper.renderBox((double)0.0F, parNeg ? (double)0.1875F : (double)0.0F, (double)0.0F, (double)0.125F, parNeg ? (double)0.875F : (double)1.0F, (double)0.125F, icon);
               SlopeRenderHelper.renderBox((double)0.0F, parPos ? (double)0.1875F : (double)0.0F, (double)0.875F, (double)0.125F, parPos ? (double)0.875F : (double)1.0F, (double)1.0F, icon);
            } else {
               if (!parNeg) {
                  SlopeRenderHelper.renderBox((double)0.875F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.1875F, (double)0.125F, icon);
               }

               if (!parPos) {
                  SlopeRenderHelper.renderBox((double)0.875F, (double)0.0F, (double)0.875F, (double)1.0F, (double)0.1875F, (double)1.0F, icon);
               }
            }
            break;
         case WEST:
            if (isHead) {
               SlopeRenderHelper.renderBox((double)0.875F, parNeg ? (double)0.1875F : (double)0.0F, (double)0.0F, (double)1.0F, parNeg ? (double)0.875F : (double)1.0F, (double)0.125F, icon);
               SlopeRenderHelper.renderBox((double)0.875F, parPos ? (double)0.1875F : (double)0.0F, (double)0.875F, (double)1.0F, parPos ? (double)0.875F : (double)1.0F, (double)1.0F, icon);
            } else {
               if (!parNeg) {
                  SlopeRenderHelper.renderBox((double)0.0F, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.1875F, (double)0.125F, icon);
               }

               if (!parPos) {
                  SlopeRenderHelper.renderBox((double)0.0F, (double)0.0F, (double)0.875F, (double)0.125F, (double)0.1875F, (double)1.0F, icon);
               }
            }
            break;
         case SOUTH:
            if (isHead) {
               SlopeRenderHelper.renderBox((double)0.0F, parNeg ? (double)0.1875F : (double)0.0F, (double)0.0F, (double)0.125F, parNeg ? (double)0.875F : (double)1.0F, (double)0.125F, icon);
               SlopeRenderHelper.renderBox((double)0.875F, parPos ? (double)0.1875F : (double)0.0F, (double)0.0F, (double)1.0F, parPos ? (double)0.875F : (double)1.0F, (double)0.125F, icon);
            } else {
               if (!parNeg) {
                  SlopeRenderHelper.renderBox((double)0.0F, (double)0.0F, (double)0.875F, (double)0.125F, (double)0.1875F, (double)1.0F, icon);
               }

               if (!parPos) {
                  SlopeRenderHelper.renderBox((double)0.875F, (double)0.0F, (double)0.875F, (double)1.0F, (double)0.1875F, (double)1.0F, icon);
               }
            }
      }

      if (isHead) {
         box(icon, (double)0.125F, (double)0.1875F, (double)0.0F, (double)0.875F, (double)0.875F, (double)0.125F, dir);
         box(icon, (double)0.0F, (double)0.1875F, (double)0.125F, (double)1.0F, (double)0.3125F, (double)1.0F, dir);
      } else {
         box(icon, (double)0.0F, (double)0.1875F, (double)0.0F, (double)1.0F, (double)0.3125F, (double)1.0F, dir);
      }

   }

   public static void renderBarrier(TEBase te, TextureAtlasSprite sprite, BlockGetter world, BlockPos pos) {
      Block block = te.getBlockState().getBlock();
      if (block instanceof BlockCarpentersBarrier) {
         BlockCarpentersBarrier barrierBlock = (BlockCarpentersBarrier)block;
         boolean[] connect = new boolean[]{barrierBlock.canConnectBarrierTo(world, pos.below(), Direction.UP), barrierBlock.canConnectBarrierTo(world, pos.above(), Direction.DOWN), barrierBlock.canConnectBarrierTo(world, pos.north(), Direction.SOUTH), barrierBlock.canConnectBarrierTo(world, pos.south(), Direction.NORTH), barrierBlock.canConnectBarrierTo(world, pos.west(), Direction.EAST), barrierBlock.canConnectBarrierTo(world, pos.east(), Direction.WEST), barrierBlock.canConnectBarrierTo(world, pos.north().above(), Direction.SOUTH), barrierBlock.canConnectBarrierTo(world, pos.south().above(), Direction.NORTH), barrierBlock.canConnectBarrierTo(world, pos.west().above(), Direction.EAST), barrierBlock.canConnectBarrierTo(world, pos.east().above(), Direction.WEST)};
         if (Barrier.getPost(te) == 1) {
            for(int side = 2; side < 6; ++side) {
               Direction facing = Direction.from3DDataValue(side);
               BlockPos nPos = pos.relative(facing);
               BlockState nState = world.getBlockState(nPos);
               if (nState.isFaceSturdy(world, nPos, facing.getOpposite()) && !(nState.getBlock() instanceof BlockCarpentersBarrier) && nState.getBlock() != BlockRegistry.blockCarpentersGate) {
                  connect[side] = false;
               }
            }
         }

         boolean[] barrier = new boolean[]{world.getBlockState(pos.below()).getBlock() == barrierBlock, world.getBlockState(pos.above()).getBlock() == barrierBlock};
         boolean postAt = isBarrierPostAt(te, world, pos, barrierBlock);
         int type = Barrier.getType(te);
         switch (type) {
            case 4:
               renderBarrierPicket(sprite, postAt, connect, barrier);
               break;
            case 5:
               renderBarrierShadowbox(sprite, postAt, connect, barrier);
               break;
            case 6:
               renderBarrierWall(sprite, postAt, connect);
               break;
            default:
               renderBarrierVanilla(sprite, type, postAt, connect, barrier);
         }

      }
   }

   private static boolean hasBarrierPost(TEBase te, BlockGetter world, BlockPos pos, BlockCarpentersBarrier barrierBlock) {
      BlockPos posUp = pos.above();
      BlockState stateUp = world.getBlockState(posUp);
      boolean flowerPotYP = isCircuitsLike(stateUp);
      boolean connectZN = barrierBlock.canConnectBarrierTo(world, pos.north(), Direction.SOUTH);
      boolean connectZP = barrierBlock.canConnectBarrierTo(world, pos.south(), Direction.NORTH);
      boolean connectXN = barrierBlock.canConnectBarrierTo(world, pos.west(), Direction.EAST);
      boolean connectXP = barrierBlock.canConnectBarrierTo(world, pos.east(), Direction.WEST);
      boolean adjGate = world.getBlockState(pos.north()).getBlock() == BlockRegistry.blockCarpentersGate || world.getBlockState(pos.south()).getBlock() == BlockRegistry.blockCarpentersGate || world.getBlockState(pos.west()).getBlock() == BlockRegistry.blockCarpentersGate || world.getBlockState(pos.east()).getBlock() == BlockRegistry.blockCarpentersGate;
      boolean pathOnX = connectXN && connectXP;
      boolean pathOnZ = connectZN && connectZP;
      return Barrier.getPost(te) == 1 || flowerPotYP || adjGate || pathOnX == pathOnZ || (connectXN || connectXP) && (connectZN || connectZP);
   }

   private static boolean isCircuitsLike(BlockState state) {
      Block b = state.getBlock();
      if (b == BlockRegistry.blockCarpentersTorch || b == BlockRegistry.blockCarpentersFlowerPot || b == BlockRegistry.blockCarpentersLever || b == BlockRegistry.blockCarpentersButton || b == BlockRegistry.blockCarpentersPressurePlate) {
         return true;
      } else if (b instanceof net.minecraft.world.level.block.TorchBlock || b instanceof net.minecraft.world.level.block.RedStoneWireBlock || b instanceof net.minecraft.world.level.block.LeverBlock || b instanceof net.minecraft.world.level.block.ButtonBlock || b instanceof net.minecraft.world.level.block.BasePressurePlateBlock || b instanceof net.minecraft.world.level.block.DiodeBlock || b instanceof net.minecraft.world.level.block.BaseRailBlock || b instanceof net.minecraft.world.level.block.TripWireBlock || b instanceof net.minecraft.world.level.block.TripWireHookBlock || b instanceof net.minecraft.world.level.block.FlowerPotBlock || b instanceof net.minecraft.world.level.block.SkullBlock) {
         return true;
      } else {
         return state.is(net.minecraft.tags.BlockTags.FLOWER_POTS) || state.is(net.minecraft.tags.BlockTags.BUTTONS) || state.is(net.minecraft.tags.BlockTags.PRESSURE_PLATES) || state.is(net.minecraft.tags.BlockTags.RAILS) || state.is(net.minecraft.tags.BlockTags.WALL_POST_OVERRIDE);
      }
   }

   private static boolean isBarrierPostAt(TEBase te, BlockGetter world, BlockPos pos, BlockCarpentersBarrier barrierBlock) {
      if (hasBarrierPost(te, world, pos, barrierBlock)) {
         return true;
      } else {
         BlockPos.MutableBlockPos mpos = pos.mutable();

         for(int y = pos.getY() + 1; y < 256; ++y) {
            mpos.setY(y);
            BlockState state = world.getBlockState(mpos);
            if (state.getBlock() != barrierBlock) {
               break;
            }

            BlockEntity nte = world.getBlockEntity(mpos);
            if (nte instanceof TEBase && hasBarrierPost((TEBase)nte, world, mpos, barrierBlock)) {
               return true;
            }
         }

         for(int y = pos.getY() - 1; y > 0; --y) {
            mpos.setY(y);
            BlockState state = world.getBlockState(mpos);
            if (state.getBlock() != barrierBlock) {
               break;
            }

            BlockEntity nte = world.getBlockEntity(mpos);
            if (nte instanceof TEBase && hasBarrierPost((TEBase)nte, world, mpos, barrierBlock)) {
               return true;
            }
         }

         return false;
      }
   }

   private static void renderBarrierPost(TextureAtlasSprite sprite, double radius) {
      double radiusLow = (double)0.5F - radius;
      double radiusHigh = (double)0.5F + radius;
      SlopeRenderHelper.renderBox(radiusLow, (double)0.0F, radiusLow, radiusHigh, (double)1.0F, radiusHigh, sprite);
   }

   private static void renderBarrierSupportPlank(TextureAtlasSprite sprite, Direction dir, double depthRadius, double yMin, double yMax, boolean enforce, boolean[] connect, boolean[] barrier) {
      boolean isTop = yMax - (double)0.5F > (double)0.5F - yMin;
      double radiusLow = (double)0.5F - depthRadius;
      double radiusHigh = (double)0.5F + depthRadius;
      if (isTop) {
         if (enforce || !connect[dir.get3DDataValue() + 4] || !barrier[1]) {
            box(sprite, radiusLow, yMin, (double)0.5F, radiusHigh, yMax, (double)1.0F, dir);
         }
      } else if (enforce || !barrier[0]) {
         box(sprite, radiusLow, yMin, (double)0.5F, radiusHigh, yMax, (double)1.0F, dir);
      }

   }

   private static void renderBarrierVanilla(TextureAtlasSprite sprite, int type, boolean postAt, boolean[] connect, boolean[] barrier) {
      if (postAt) {
         renderBarrierPost(sprite, (double)0.125F);
      }

      double yOffset = (double)type * (double)0.0625F;
      boolean singlePlank = type == 3;

      for(int side = 2; side < 6; ++side) {
         Direction dir = Direction.from3DDataValue(side);
         if (connect[side]) {
            if (singlePlank) {
               renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.1875F, (double)0.9375F, true, connect, barrier);
            } else {
               renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.75F - yOffset, (double)0.9375F, true, connect, barrier);
               renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.375F - yOffset, (double)0.5625F, true, connect, barrier);
            }
         }
      }

   }

   private static void renderBarrierPicket(TextureAtlasSprite sprite, boolean postAt, boolean[] connect, boolean[] barrier) {
      if (postAt) {
         renderBarrierPost(sprite, (double)0.0625F);
      }

      double yMin = barrier[0] ? (double)0.0F : (double)0.0625F;

      for(int side = 2; side < 6; ++side) {
         Direction dir = Direction.from3DDataValue(side);
         if (connect[side]) {
            double yMax = connect[side + 4] && connect[1] ? (double)1.0F : (double)0.875F;
            box(sprite, (double)0.5625F, yMin, (double)0.6875F, (double)0.625F, yMax, (double)0.8125F, dir);
            box(sprite, (double)0.375F, yMin, (double)0.6875F, (double)0.4375F, yMax, (double)0.8125F, dir);
            yMax = connect[side + 4] && connect[1] ? (double)1.0F : (double)0.8125F;
            box(sprite, (double)0.5625F, yMin, (double)0.9375F, (double)0.625F, yMax, (double)1.0F, dir);
            box(sprite, (double)0.375F, yMin, (double)0.9375F, (double)0.4375F, yMax, (double)1.0F, dir);
            renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.625F, (double)0.6875F, false, connect, barrier);
            renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.1875F, (double)0.25F, false, connect, barrier);
         } else {
            box(sprite, (double)0.4375F, yMin, (double)0.5625F, (double)0.5625F, (double)1.0F, (double)0.625F, dir);
         }
      }

   }

   private static void renderBarrierWall(TextureAtlasSprite sprite, boolean postAt, boolean[] connect) {
      if (postAt) {
         renderBarrierPost(sprite, (double)0.25F);
      }

      for(int side = 2; side < 6; ++side) {
         if (connect[side]) {
            Direction dir = Direction.from3DDataValue(side);
            double yMax = connect[side + 4] && connect[1] ? (double)1.0F : (double)0.8125F;
            box(sprite, (double)0.3125F, (double)0.0F, (double)0.5F, (double)0.6875F, yMax, (double)1.0F, dir);
         }
      }

   }

   private static void renderBarrierShadowbox(TextureAtlasSprite sprite, boolean postAt, boolean[] connect, boolean[] barrier) {
      if (postAt) {
         renderBarrierPost(sprite, (double)0.0625F);
      }

      for(int side = 2; side < 6; ++side) {
         if (connect[side]) {
            Direction dir = Direction.from3DDataValue(side);
            renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.75F, (double)0.875F, false, connect, barrier);
            renderBarrierSupportPlank(sprite, dir, (double)0.0625F, (double)0.125F, (double)0.25F, false, connect, barrier);
            box(sprite, (double)0.5625F, (double)0.0F, (double)0.5F, (double)0.625F, (double)1.0F, (double)0.75F, dir);
            box(sprite, (double)0.375F, (double)0.0F, (double)0.75F, (double)0.4375F, (double)1.0F, (double)1.0F, dir);
         }
      }

   }

   public static TextureAtlasSprite getCoverSprite(TEBase te, TextureAtlasSprite defaultSprite) {
      if (te != null && te.hasAttribute(TEBase.ATTR_COVER[6])) {
         ItemStack cover = BlockProperties.getCover(te, 6);
         if (!cover.isEmpty()) {
            Block b = BlockProperties.toBlock(cover);
            if (b != Blocks.AIR && !(b instanceof BlockCoverable)) {
               BlockState bState = b.defaultBlockState();
               TextureAtlasSprite s = SlopeRenderHelper.spriteForState(bState, Direction.NORTH);
               if (s != null) {
                  return s;
               }
            }
         }
      }

      return defaultSprite;
   }

   public static void renderGarageDoor(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      GarageDoor data = GarageDoor.INSTANCE;
      if (data.isVisible(te)) {
         Direction dir = data.getDirection(te);
         boolean isOpen = data.isOpen(te);
         boolean isHost = data.isHost(te);
         boolean isBottom = data.isBottommost(te);
         TextureAtlasSprite openCover = icon;
         if (isOpen && te.getLevel() != null) {
            TEBase bottom = data.getBottommost(te.getLevel(), pos);
            openCover = getCoverSprite(bottom, icon);
         }

         boolean overlay = isOverlayPass();
         switch (data.getType(te)) {
            case 0:
               if (isOpen) {
                  box(openCover, (double)0.0F, (double)0.5F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
               } else {
                  box(icon, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.3125F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.3125F, (double)0.75F, (double)0.125F, (double)0.6875F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.3125F, (double)0.0F, (double)0.125F, (double)0.6875F, (double)0.625F, (double)0.25F, dir);
                  box(icon, (double)0.6875F, (double)0.0F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
               }
               break;
            case 1:
               if (isOpen) {
                  renderPanelsOpen(openCover, dir);
               } else if (isHost) {
                  box(icon, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.125F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.875F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.4375F, (double)0.125F, (double)0.875F, (double)0.5625F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.0F, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.125F, (double)0.1875F, (double)0.875F, (double)0.4375F, (double)0.25F, dir);
                  box(icon, (double)0.875F, (double)0.0F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
                  if (!overlay) {
                     renderGarageDoorPane(orFallback(IconRegistry.icon_garage_glass_top, icon), dir, 0.1875F);
                  }
               } else {
                  box(icon, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.125F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.875F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.4375F, (double)0.125F, (double)0.875F, (double)0.5625F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.0F, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.25F, dir);
                  box(icon, (double)0.0F, (double)0.0F, (double)0.1875F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.875F, (double)0.0F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
               }
               break;
            case 2:
               if (isBottom) {
                  if (isOpen) {
                     renderPanelsOpen(openCover, dir);
                  } else {
                     box(icon, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.125F, (double)1.0F, (double)0.25F, dir);
                     box(icon, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.875F, (double)1.0F, (double)0.25F, dir);
                     box(icon, (double)0.125F, (double)0.4375F, (double)0.125F, (double)0.875F, (double)0.5625F, (double)0.25F, dir);
                     box(icon, (double)0.125F, (double)0.0F, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.25F, dir);
                     box(icon, (double)0.125F, (double)0.125F, (double)0.1875F, (double)0.875F, (double)0.4375F, (double)0.25F, dir);
                     box(icon, (double)0.875F, (double)0.0F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
                     if (!overlay) {
                        renderGarageDoorPane(orFallback(IconRegistry.icon_garage_glass_top, icon), dir, 0.1875F);
                     }
                  }
               } else if (isOpen) {
                  renderPanelsOpen(openCover, dir);
               } else {
                  box(icon, (double)0.0F, (double)0.0F, (double)0.125F, (double)0.125F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.875F, (double)1.0F, (double)0.25F, dir);
                  box(icon, (double)0.125F, (double)0.0F, (double)0.125F, (double)0.875F, (double)0.125F, (double)0.25F, dir);
                  box(icon, (double)0.875F, (double)0.0F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
                  if (!overlay) {
                     renderGarageDoorPane(orFallback(IconRegistry.icon_garage_glass, icon), dir, 0.1875F);
                  }
               }
               break;
            case 3:
               TextureAtlasSprite iron = Minecraft.getInstance().getModelManager().getBlockStateModelSet().getParticleMaterial(Blocks.IRON_BLOCK.defaultBlockState()).sprite();
               if (iron == null) {
                  iron = SlopeRenderHelper.spriteForState(Blocks.IRON_BLOCK.defaultBlockState(), Direction.NORTH);
               }

               if (isOpen) {
                  if (!overlay) {
                     box(iron, (double)0.0F, (double)0.5F, (double)0.1875F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
                  }

                  box(openCover, (double)0.0F, (double)0.5F, (double)0.125F, (double)1.0F, (double)0.9375F, (double)0.1875F, dir);
               } else {
                  if (!overlay) {
                     box(iron, (double)0.0F, (double)0.0F, (double)0.1875F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
                  }

                  box(icon, (double)0.0F, (double)0.0F, (double)0.125F, (double)1.0F, (double)0.4375F, (double)0.1875F, dir);
                  box(icon, (double)0.0F, (double)0.5F, (double)0.125F, (double)1.0F, (double)0.9375F, (double)0.1875F, dir);
               }
               break;
            case 4:
            default:
               if (isOpen) {
                  box(openCover, (double)0.0F, (double)0.5F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.125F, dir);
               } else {
                  box(icon, (double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.125F, dir);
               }
         }

      }
   }

   private static void renderPanelsOpen(TextureAtlasSprite itemStack, Direction dir) {
      box(itemStack, (double)0.0F, (double)0.5F, (double)0.1875F, (double)1.0F, (double)1.0F, (double)0.25F, dir);
      box(itemStack, (double)0.0F, (double)0.5F, (double)0.125F, (double)0.125F, (double)1.0F, (double)0.1875F, dir);
      box(itemStack, (double)0.125F, (double)0.9375F, (double)0.125F, (double)0.875F, (double)1.0F, (double)0.1875F, dir);
      box(itemStack, (double)0.125F, (double)0.5F, (double)0.125F, (double)0.875F, (double)0.625F, (double)0.1875F, dir);
      box(itemStack, (double)0.875F, (double)0.5F, (double)0.125F, (double)1.0F, (double)1.0F, (double)0.1875F, dir);
   }

   private static void renderGarageDoorPane(TextureAtlasSprite icon, Direction dir, float offset) {
      if (icon != null) {
         float[] old = pushColor(1.0F, 1.0F, 1.0F);
         switch (dir) {
            case NORTH:
               SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)(1.0F - offset), (double)1.0F, (double)1.0F, (double)(1.0F - offset));
               SlopeRenderHelper.renderFaceZNeg(icon);
               SlopeRenderHelper.renderFaceZPos(icon);
               break;
            case EAST:
               SlopeRenderHelper.setRenderBounds((double)offset, (double)0.0F, (double)0.0F, (double)offset, (double)1.0F, (double)1.0F);
               SlopeRenderHelper.renderFaceXNeg(icon);
               SlopeRenderHelper.renderFaceXPos(icon);
               break;
            case WEST:
               SlopeRenderHelper.setRenderBounds((double)(1.0F - offset), (double)0.0F, (double)0.0F, (double)(1.0F - offset), (double)1.0F, (double)1.0F);
               SlopeRenderHelper.renderFaceXNeg(icon);
               SlopeRenderHelper.renderFaceXPos(icon);
               break;
            case SOUTH:
               SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)offset, (double)1.0F, (double)1.0F, (double)offset);
               SlopeRenderHelper.renderFaceZNeg(icon);
               SlopeRenderHelper.renderFaceZPos(icon);
         }

         popColor(old);
      }
   }

   public static void renderDoor(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      int type = Hinge.getType(te);
      boolean hingeLeft = Hinge.getHinge(te) == 0;
      boolean isOpen = Hinge.getState(te) == 1;
      boolean isBottom = Hinge.getPiece(te) == 0;
      int facing = Hinge.getFacing(te);
      int facingIdx = facing == 3 ? 0 : (facing == 1 ? 1 : (facing == 2 ? 2 : 3));
      Direction[][] extrapolatedSide = new Direction[][]{{Direction.SOUTH, Direction.WEST, Direction.EAST}, {Direction.NORTH, Direction.EAST, Direction.WEST}, {Direction.EAST, Direction.SOUTH, Direction.NORTH}, {Direction.WEST, Direction.NORTH, Direction.SOUTH}};
      Direction side = extrapolatedSide[facingIdx][!isOpen ? 0 : (hingeLeft ? 1 : 2)];
      boolean overlay = isOverlayPass();
      TextureAtlasSprite iron = ironSprite();
      switch (type) {
         case 0:
            box(icon, (double)0.0F, (double)0.0F, (double)0.8125F, (double)0.1875F, (double)1.0F, (double)1.0F, side);
            box(icon, (double)0.8125F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F, side);
            if (isBottom) {
               box(icon, (double)0.1875F, (double)0.1875F, (double)0.875F, (double)0.8125F, (double)1.0F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.0F, (double)0.8125F, (double)0.8125F, (double)0.1875F, (double)1.0F, side);
               box(icon, (double)0.3125F, (double)0.3125F, (double)0.8125F, (double)0.6875F, (double)0.875F, (double)1.0F, side);
            } else {
               box(icon, (double)0.1875F, (double)0.8125F, (double)0.8125F, (double)0.8125F, (double)1.0F, (double)1.0F, side);
               box(icon, (double)0.1875F, (double)0.0F, (double)0.8125F, (double)0.8125F, (double)0.1875F, (double)1.0F, side);
               if (!overlay) {
                  renderDoorPane(orFallback(IconRegistry.icon_door_glass_top, icon), side);
               }
            }

            if (!overlay) {
               renderPartPullHandle(iron, side, isOpen, hingeLeft, isBottom, true, true);
            }
            break;
         case 1:
         case 3:
            box(icon, (double)0.0F, (double)0.0F, (double)0.8125F, (double)0.1875F, (double)1.0F, (double)1.0F, side);
            box(icon, (double)0.8125F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F, side);
            if (isBottom) {
               box(icon, (double)0.1875F, (double)0.0F, (double)0.8125F, (double)0.8125F, (double)0.1875F, (double)1.0F, side);
               if (!overlay) {
                  TextureAtlasSprite pane = type == 3 ? IconRegistry.icon_door_screen_tall : IconRegistry.icon_door_glass_tall_bottom;
                  renderDoorPane(orFallback(pane, icon), side);
               }
            } else {
               box(icon, (double)0.1875F, (double)0.8125F, (double)0.8125F, (double)0.8125F, (double)1.0F, (double)1.0F, side);
               if (!overlay) {
                  TextureAtlasSprite pane = type == 3 ? IconRegistry.icon_door_screen_tall : IconRegistry.icon_door_glass_tall_top;
                  renderDoorPane(orFallback(pane, icon), side);
               }
            }

            if (!overlay) {
               renderPartPullHandle(iron, side, isOpen, hingeLeft, isBottom, true, true);
            }
            break;
         case 2:
            box(icon, (double)0.0F, (double)0.0F, (double)0.8125F, (double)0.1875F, (double)1.0F, (double)1.0F, side);
            box(icon, (double)0.8125F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F, side);
            if (isBottom) {
               box(icon, (double)0.1875F, (double)0.1875F, (double)0.875F, (double)0.8125F, (double)1.0F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.0F, (double)0.8125F, (double)0.8125F, (double)0.1875F, (double)1.0F, side);
               box(icon, (double)0.3125F, (double)0.3125F, (double)0.8125F, (double)0.6875F, (double)0.9375F, (double)1.0F, side);
            } else {
               box(icon, (double)0.1875F, (double)0.0F, (double)0.875F, (double)0.8125F, (double)0.8125F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.8125F, (double)0.8125F, (double)0.8125F, (double)1.0F, (double)1.0F, side);
               box(icon, (double)0.1875F, (double)0.0625F, (double)0.8125F, (double)0.8125F, (double)0.25F, (double)1.0F, side);
               box(icon, (double)0.3125F, (double)0.375F, (double)0.8125F, (double)0.6875F, (double)0.6875F, (double)1.0F, side);
            }

            if (!overlay) {
               renderPartPullHandle(iron, side, isOpen, hingeLeft, isBottom, true, true);
            }
            break;
         case 4:
            box(icon, (double)0.0F, (double)0.0F, (double)0.8125F, (double)0.1875F, (double)1.0F, (double)1.0F, side);
            box(icon, (double)0.8125F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F, side);
            if (isBottom) {
               box(icon, (double)0.4375F, (double)0.1875F, (double)0.875F, (double)0.5625F, (double)0.5F, (double)0.9375F, side);
               box(icon, (double)0.4375F, (double)0.625F, (double)0.875F, (double)0.5625F, (double)0.9375F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.0F, (double)0.8125F, (double)0.8125F, (double)0.1875F, (double)1.0F, side);
               box(icon, (double)0.1875F, (double)0.5F, (double)0.875F, (double)0.8125F, (double)0.625F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.9375F, (double)0.875F, (double)0.8125F, (double)1.0F, (double)0.9375F, side);
               if (!overlay) {
                  renderDoorPane(orFallback(IconRegistry.icon_door_french_glass_bottom, icon), side);
               }
            } else {
               box(icon, (double)0.4375F, (double)0.0625F, (double)0.875F, (double)0.5625F, (double)0.375F, (double)0.9375F, side);
               box(icon, (double)0.4375F, (double)0.5F, (double)0.875F, (double)0.5625F, (double)0.8125F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.8125F, (double)0.8125F, (double)0.8125F, (double)1.0F, (double)1.0F, side);
               box(icon, (double)0.1875F, (double)0.0F, (double)0.875F, (double)0.8125F, (double)0.0625F, (double)0.9375F, side);
               box(icon, (double)0.1875F, (double)0.375F, (double)0.875F, (double)0.8125F, (double)0.5F, (double)0.9375F, side);
               if (!overlay) {
                  renderDoorPane(orFallback(IconRegistry.icon_door_french_glass_top, icon), side);
               }
            }

            if (!overlay) {
               renderPartPullHandle(iron, side, isOpen, hingeLeft, isBottom, true, true);
            }
            break;
         case 5:
         default:
            box(icon, (double)0.0F, (double)0.0F, (double)0.8125F, (double)1.0F, (double)1.0F, (double)1.0F, side);
            if (!overlay) {
               renderPartPullHandle(iron, side, isOpen, hingeLeft, isBottom, true, false);
            }
      }

   }

   private static void renderPartPullHandle(TextureAtlasSprite iron, Direction side, boolean isOpen, boolean hingeLeft, boolean isBottom, boolean renderInner, boolean renderOuter) {
      if (iron != null) {
         if (renderInner || renderOuter) {
            float[] old = pushColor(1.0F, 1.0F, 1.0F);
            double xMin = isOpen ? (!hingeLeft ? (double)0.875F : (double)0.0625F) : (!hingeLeft ? (double)0.0625F : (double)0.875F);
            double yMin = isBottom ? (double)0.875F : (double)0.0625F;
            double yMax = isBottom ? (double)0.9375F : (double)0.125F;
            double yMinOffset = isBottom ? (double)0.875F : (double)0.0F;
            double yMaxOffset = isBottom ? (double)1.0F : (double)0.125F;
            boolean renderSrc = renderInner && !isOpen || renderOuter && isOpen;
            boolean renderOffset = renderOuter && !isOpen || renderInner && isOpen;
            if (renderSrc) {
               box(iron, xMin, yMin, (double)0.75F, xMin + (double)0.0625F, yMax, (double)0.8125F, side);
               box(iron, xMin, yMinOffset, (double)0.6875F, xMin + (double)0.0625F, yMaxOffset, (double)0.75F, side);
            }

            if (renderOffset) {
               box(iron, xMin, yMin, (double)1.0F, xMin + (double)0.0625F, yMax, (double)1.0625F, side);
               box(iron, xMin, yMinOffset, (double)1.0625F, xMin + (double)0.0625F, yMaxOffset, (double)1.125F, side);
            }

            popColor(old);
         }
      }
   }

   private static void renderDoorPane(TextureAtlasSprite icon, Direction side) {
      if (icon != null) {
         float[] old = pushColor(1.0F, 1.0F, 1.0F);
         switch (side) {
            case NORTH:
               SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)0.09375F, (double)1.0F, (double)1.0F, (double)0.09375F);
               SlopeRenderHelper.renderFaceZNeg(icon);
               SlopeRenderHelper.renderFaceZPos(icon);
               break;
            case EAST:
               SlopeRenderHelper.setRenderBounds((double)0.90625F, (double)0.0F, (double)0.0F, (double)0.90625F, (double)1.0F, (double)1.0F);
               SlopeRenderHelper.renderFaceXNeg(icon);
               SlopeRenderHelper.renderFaceXPos(icon);
               break;
            case WEST:
               SlopeRenderHelper.setRenderBounds((double)0.09375F, (double)0.0F, (double)0.0F, (double)0.09375F, (double)1.0F, (double)1.0F);
               SlopeRenderHelper.renderFaceXNeg(icon);
               SlopeRenderHelper.renderFaceXPos(icon);
               break;
            case SOUTH:
               SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)0.90625F, (double)1.0F, (double)1.0F, (double)0.90625F);
               SlopeRenderHelper.renderFaceZNeg(icon);
               SlopeRenderHelper.renderFaceZPos(icon);
         }

         popColor(old);
      }
   }

   private static void withStyle(int rgb) {
      SlopeRenderHelper.baseR = (float)(rgb >> 16 & 255) / 255.0F;
      SlopeRenderHelper.baseG = (float)(rgb >> 8 & 255) / 255.0F;
      SlopeRenderHelper.baseB = (float)(rgb & 255) / 255.0F;
   }

   public static void renderDaylightSensor(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      Direction dir = DAYLIGHT_SENSOR.getDirection(te).getOpposite();
      box(icon, (double)0.0625F, (double)0.0625F, (double)0.9375F, (double)0.9375F, (double)0.9375F, (double)1.0F, dir);
      box(icon, (double)0.0F, (double)0.0F, (double)0.75F, (double)0.0625F, (double)1.0F, (double)1.0F, dir);
      box(icon, (double)0.0625F, (double)0.0F, (double)0.75F, (double)0.9375F, (double)0.0625F, (double)1.0F, dir);
      box(icon, (double)0.0625F, (double)0.9375F, (double)0.75F, (double)0.9375F, (double)1.0F, (double)1.0F, dir);
      box(icon, (double)0.9375F, (double)0.0F, (double)0.75F, (double)1.0F, (double)1.0F, (double)1.0F, dir);
      if (!isOverlayPass()) {
         TextureAtlasSprite glassSprite = IconRegistry.icon_daylight_sensor_glass_top;
         if (glassSprite == null) {
            glassSprite = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(net.minecraft.resources.Identifier.parse("carpentersblocks:blocks/daylightsensor/daylight_sensor_glass_top"));
         }

         if (glassSprite != null) {
            float[] oldGlass = pushColor(1.0F, 1.0F, 1.0F);
            renderDaylightSensorGlassPane(glassSprite, dir.getOpposite());
            popColor(oldGlass);
         }

         TextureAtlasSprite lapis = stateSprite(Blocks.LAPIS_BLOCK.defaultBlockState());
         float[] old = pushColor(1.0F, 1.0F, 1.0F);
         box(lapis, (double)0.125F, (double)0.125F, (double)0.8125F, (double)0.875F, (double)0.875F, (double)0.9375F, dir);
         boolean isActive = DAYLIGHT_SENSOR.isActive(te);
         TextureAtlasSprite redstone = stateSprite(Blocks.REDSTONE_BLOCK.defaultBlockState());
         int prevSky = SlopeRenderHelper.skyLight;
         int prevBlk = SlopeRenderHelper.blockLight;
         if (isActive) {
            SlopeRenderHelper.skyLight = 240;
            SlopeRenderHelper.blockLight = 240;
            withStyle(16777215);
         } else {
            withStyle(8421504);
         }

         box(redstone, (double)0.0625F, (double)0.0625F, (double)0.8125F, (double)0.125F, (double)0.9375F, (double)0.9375F, dir);
         box(redstone, (double)0.125F, (double)0.0625F, (double)0.8125F, (double)0.875F, (double)0.125F, (double)0.9375F, dir);
         box(redstone, (double)0.125F, (double)0.875F, (double)0.8125F, (double)0.875F, (double)0.9375F, (double)0.9375F, dir);
         box(redstone, (double)0.875F, (double)0.0625F, (double)0.8125F, (double)0.9375F, (double)0.9375F, (double)0.9375F, dir);
         SlopeRenderHelper.skyLight = prevSky;
         SlopeRenderHelper.blockLight = prevBlk;
         popColor(old);
      }
   }

   private static void renderDaylightSensorGlassPane(TextureAtlasSprite icon, Direction facing) {
      switch (facing) {
         case DOWN:
            SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.75F, (double)0.0F, (double)1.0F, (double)0.75F, (double)1.0F);
            SlopeRenderHelper.renderFaceYNeg(icon);
            SlopeRenderHelper.renderFaceYPos(icon);
            break;
         case UP:
            SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.25F, (double)0.0F, (double)1.0F, (double)0.25F, (double)1.0F);
            SlopeRenderHelper.renderFaceYPos(icon);
            SlopeRenderHelper.renderFaceYNeg(icon);
            break;
         case NORTH:
            SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)0.75F, (double)1.0F, (double)1.0F, (double)0.75F);
            SlopeRenderHelper.renderFaceZNeg(icon);
            SlopeRenderHelper.renderFaceZPos(icon);
            break;
         case EAST:
            SlopeRenderHelper.setRenderBounds((double)0.25F, (double)0.0F, (double)0.0F, (double)0.25F, (double)1.0F, (double)1.0F);
            SlopeRenderHelper.renderFaceXPos(icon);
            SlopeRenderHelper.renderFaceXNeg(icon);
            break;
         case WEST:
            SlopeRenderHelper.setRenderBounds((double)0.75F, (double)0.0F, (double)0.0F, (double)0.75F, (double)1.0F, (double)1.0F);
            SlopeRenderHelper.renderFaceXNeg(icon);
            SlopeRenderHelper.renderFaceXPos(icon);
            break;
         case SOUTH:
            SlopeRenderHelper.setRenderBounds((double)0.0F, (double)0.0F, (double)0.25F, (double)1.0F, (double)1.0F, (double)0.25F);
            SlopeRenderHelper.renderFaceZPos(icon);
            SlopeRenderHelper.renderFaceZNeg(icon);
      }

   }

   public static void renderSafe(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      Direction dir = Safe.getFacing(te);
      boolean isOpen = Safe.getState(te) == 1;
      boolean isLocked = Safe.isLocked(te);

      for(double[] b : SAFE_COVER_BOUNDS) {
         box(icon, b[0], b[1], b[2], b[3], b[4], b[5], dir);
      }

      box(icon, (double)0.375F, (double)0.0625F, (double)0.875F, isOpen ? (double)0.5625F : (double)0.9375F, (double)0.9375F, (double)0.9375F, dir);
      if (!isOverlayPass()) {
         TextureAtlasSprite panelSprite = ironSprite();
         if (te.hasAttribute((byte)25)) {
            ItemStack up = te.getAttribute((byte)25);
            if (!up.isEmpty()) {
               if (up.is(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.GOLD_INGOTS)) {
                  panelSprite = stateSprite(Blocks.GOLD_BLOCK.defaultBlockState());
               } else if (up.is(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.DIAMOND_GEMS)) {
                  panelSprite = stateSprite(Blocks.DIAMOND_BLOCK.defaultBlockState());
               } else if (up.is(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.EMERALD_GEMS)) {
                  panelSprite = stateSprite(Blocks.EMERALD_BLOCK.defaultBlockState());
               }
            }
         }

         float[] old = pushColor(1.0F, 1.0F, 1.0F);

         for(double[] b : SAFE_PANEL_BOUNDS) {
            box(panelSprite, b[0], b[1], b[2], b[3], b[4], b[5], dir);
         }

         box(panelSprite, isOpen ? (double)0.4375F : (double)0.8125F, (double)0.375F, (double)0.9375F, isOpen ? (double)0.5F : (double)0.875F, (double)0.625F, (double)1.0F, dir);
         TextureAtlasSprite lightIcon = IconRegistry.icon_safe_light;
         if (lightIcon == null) {
            lightIcon = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(net.minecraft.resources.Identifier.parse("carpentersblocks:blocks/safe/safe_light"));
         }

         if (lightIcon == null) {
            lightIcon = panelSprite;
         }

         int prevSky = SlopeRenderHelper.skyLight;
         int prevBlk = SlopeRenderHelper.blockLight;
         if (isLocked) {
            withStyle(3571254);
         } else {
            SlopeRenderHelper.skyLight = 240;
            SlopeRenderHelper.blockLight = 240;
            withStyle(65280);
         }

         box(lightIcon, (double)0.125F, (double)0.8125F, (double)0.9375F, (double)0.25F, (double)0.875F, (double)1.0F, dir);
         SlopeRenderHelper.skyLight = prevSky;
         SlopeRenderHelper.blockLight = prevBlk;
         if (isLocked) {
            SlopeRenderHelper.skyLight = 240;
            SlopeRenderHelper.blockLight = 240;
            withStyle(16711680);
         } else {
            withStyle(8271414);
         }

         box(lightIcon, (double)0.125F, (double)0.75F, (double)0.9375F, (double)0.25F, (double)0.8125F, (double)1.0F, dir);
         SlopeRenderHelper.skyLight = prevSky;
         SlopeRenderHelper.blockLight = prevBlk;
         if (te instanceof TECarpentersSafe) {
            TECarpentersSafe safeTE = (TECarpentersSafe)te;
            int numSlotsFilled = 0;
            int totalSlots = safeTE.getContainerSize();

            for(int slot = 0; slot < totalSlots; ++slot) {
               if (!safeTE.getItem(slot).isEmpty()) {
                  ++numSlotsFilled;
               }
            }

            int capacity = 3 * totalSlots / 27 > 0 ? numSlotsFilled / (3 * totalSlots / 27) : 0;
            double yMin = (double)0.125F;
            double yMax = (double)0.1875F;

            for(int b = 0; b < 9; ++b) {
               if (b + 1 <= capacity) {
                  SlopeRenderHelper.skyLight = 240;
                  SlopeRenderHelper.blockLight = 240;
                  withStyle(255);
               } else {
                  withStyle(3684484);
               }

               box(lightIcon, (double)0.125F, yMin, (double)0.9375F, (double)0.25F, yMax, (double)1.0F, dir);
               SlopeRenderHelper.skyLight = prevSky;
               SlopeRenderHelper.blockLight = prevBlk;
               yMin += (double)0.0625F;
               yMax += (double)0.0625F;
            }
         }

         popColor(old);
      }
   }

   public static void renderTorch(TEBase te, TextureAtlasSprite icon, BlockGetter world, BlockPos pos) {
      Direction dir = TORCH.getDirection(te);
      int type = TORCH.getType(te);
      Torch.State state = TORCH.getState(te);
      boolean lit = state == Torch.State.LIT || state == Torch.State.SMOLDERING;
      TextureAtlasSprite headSprite = getTorchHeadSprite(state);
      if (type == 0) {
         renderTorchVanilla(icon, headSprite, dir, lit);
      } else {
         renderTorchLantern(te, icon, headSprite, dir, lit);
      }

   }

   private static TextureAtlasSprite getTorchHeadSprite(Torch.State state) {
      switch (state) {
         case SMOLDERING:
            return IconRegistry.icon_torch_head_smoldering != null ? IconRegistry.icon_torch_head_smoldering : IconRegistry.icon_torch_head_lit;
         case UNLIT:
            return IconRegistry.icon_torch_head_unlit != null ? IconRegistry.icon_torch_head_unlit : IconRegistry.icon_torch_head_lit;
         default:
            return IconRegistry.icon_torch_head_lit != null ? IconRegistry.icon_torch_head_lit : Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
      }
   }

   private static void renderTorchVanilla(TextureAtlasSprite handleSprite, TextureAtlasSprite headSprite, Direction dir, boolean lit) {
      renderRotatedTorchBox((double)0.0F, (double)0.5F, handleSprite, dir, false, false);
      if (!isOverlayPass()) {
         float[] old = pushColor(1.0F, 1.0F, 1.0F);
         renderRotatedTorchBox((double)0.5F, (double)0.625F, headSprite, dir, true, lit);
         popColor(old);
      }

   }

   private static void renderRotatedTorchBox(double y0, double y1, TextureAtlasSprite icon, Direction dir, boolean isHead, boolean lit) {
      if (!isHead || !isOverlayPass()) {
         double[][] v = new double[][]{{(double)-0.0625F, y0, (double)-0.0625F}, {(double)0.0625F, y0, (double)-0.0625F}, {(double)0.0625F, y0, (double)0.0625F}, {(double)-0.0625F, y0, (double)0.0625F}, {(double)-0.0625F, y1, (double)-0.0625F}, {(double)0.0625F, y1, (double)-0.0625F}, {(double)0.0625F, y1, (double)0.0625F}, {(double)-0.0625F, y1, (double)0.0625F}};

         for(int i = 0; i < 8; ++i) {
            double[] pt = v[i];
            if (dir != Direction.UP && dir != Direction.DOWN) {
               pt[2] += (double)0.0625F;
               rotX(pt, -1.186823891356144);
               pt[1] -= (double)0.4375F;
               rotX(pt, (Math.PI / 2D));
               switch (dir) {
                  case EAST:
                     rotY(pt, (-Math.PI / 2D));
                     break;
                  case WEST:
                     rotY(pt, (Math.PI / 2D));
                     break;
                  case SOUTH:
                     rotY(pt, Math.PI);
               }

               pt[0] += (double)0.5F;
               pt[1] += (double)0.1875F;
               pt[2] += (double)0.5F;
            } else {
               pt[0] += (double)0.5F;
               pt[2] += (double)0.5F;
            }
         }

         int[][] faces = new int[][]{{0, 1, 2, 3}, {7, 6, 5, 4}, {1, 0, 4, 5}, {3, 2, 6, 7}, {0, 3, 7, 4}, {2, 1, 5, 6}};
         Direction[] shade = new Direction[]{Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};

         for(int side = 0; side < 6; ++side) {
            SlopeRenderHelper.setRenderBounds(0.2, 0.2, 0.2, 0.8, 0.8, 0.8);
            TextureAtlasSprite faceSprite = SlopeRenderHelper.beginCustomFace(shade[side], icon);
            if (faceSprite != null) {
               double uMin = (double)faceSprite.getU((float)((7.0F)/16.0F));
               double uMax = (double)faceSprite.getU((float)((9.0F)/16.0F));
               double vMin;
               double vMax;
               if (isHead) {
                  vMin = (double)faceSprite.getV0();
                  vMax = (double)faceSprite.getV((float)((2.0F)/16.0F));
               } else if (side != 0 && side != 1) {
                  vMin = (double)faceSprite.getV0();
                  vMax = (double)faceSprite.getV((float)((8.0F)/16.0F));
               } else {
                  vMin = (double)faceSprite.getV((float)((7.0F)/16.0F));
                  vMax = (double)faceSprite.getV((float)((9.0F)/16.0F));
               }

               double[] a = v[faces[side][0]];
               double[] b = v[faces[side][1]];
               double[] c = v[faces[side][2]];
               double[] d = v[faces[side][3]];
               SlopeRenderHelper.maxLuminosity = lit;
               quad(new double[]{a[0], a[1], a[2], uMin, vMax}, new double[]{b[0], b[1], b[2], uMax, vMax}, new double[]{c[0], c[1], c[2], uMax, vMin}, new double[]{d[0], d[1], d[2], uMin, vMin});
               SlopeRenderHelper.maxLuminosity = false;
            }
         }

      }
   }

   private static void renderTorchLantern(TEBase te, TextureAtlasSprite icon, TextureAtlasSprite headSprite, Direction dir, boolean lit) {
      if (dir != Direction.UP && dir != Direction.DOWN) {
         box(icon, (double)0.4375F, (double)0.375F, (double)0.0F, (double)0.5625F, (double)0.75F, (double)0.25F, dir);
         box(icon, (double)0.375F, (double)0.375F, (double)0.25F, (double)0.625F, (double)0.75F, (double)0.375F, dir);
         box(icon, (double)0.375F, (double)0.25F, (double)0.375F, (double)0.625F, (double)0.375F, (double)0.625F);
      } else {
         box(icon, (double)0.375F, (double)0.0F, (double)0.375F, (double)0.625F, (double)0.375F, (double)0.625F);
      }

      for(int facing = 2; facing < 6; ++facing) {
         Direction nextDir = Direction.from3DDataValue(facing);
         box(icon, (double)0.25F, (double)0.25F, (double)0.25F, (double)0.375F, (double)0.75F, (double)0.375F, nextDir);
         box(icon, (double)0.25F, (double)0.25F, (double)0.375F, (double)0.375F, (double)0.375F, (double)0.625F, nextDir);
         if (facing != dir.get3DDataValue()) {
            TextureAtlasSprite glass = IconRegistry.icon_lantern_glass != null ? IconRegistry.icon_lantern_glass : icon;
            box(glass, (double)0.375F, (double)0.375F, 0.305, (double)0.625F, (double)0.75F, 0.32, nextDir);
         }
      }

      box(icon, (double)0.1875F, (double)0.75F, (double)0.1875F, (double)0.8125F, (double)0.875F, (double)0.8125F);
      box(icon, (double)0.3125F, (double)0.875F, (double)0.3125F, (double)0.6875F, (double)0.9375F, (double)0.6875F);
      float[] old = pushColor(1.0F, 1.0F, 1.0F);
      renderRotatedTorchBox((double)0.375F, (double)0.5F, headSprite, Direction.UP, true, lit);
      popColor(old);
   }
}
