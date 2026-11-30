package com.astryxion.carpentersblocks.client.renderer;

import com.astryxion.carpentersblocks.block.BlockCarpentersBarrier;
import com.astryxion.carpentersblocks.block.BlockCarpentersBed;
import com.astryxion.carpentersblocks.block.BlockCarpentersButton;
import com.astryxion.carpentersblocks.block.BlockCarpentersCollapsibleBlock;
import com.astryxion.carpentersblocks.block.BlockCarpentersDaylightSensor;
import com.astryxion.carpentersblocks.block.BlockCarpentersDoor;
import com.astryxion.carpentersblocks.block.BlockCarpentersFlowerPot;
import com.astryxion.carpentersblocks.block.BlockCarpentersGarageDoor;
import com.astryxion.carpentersblocks.block.BlockCarpentersGate;
import com.astryxion.carpentersblocks.block.BlockCarpentersHatch;
import com.astryxion.carpentersblocks.block.BlockCarpentersLadder;
import com.astryxion.carpentersblocks.block.BlockCarpentersLever;
import com.astryxion.carpentersblocks.block.BlockCarpentersSafe;
import com.astryxion.carpentersblocks.block.BlockCarpentersStairs;
import com.astryxion.carpentersblocks.block.BlockCarpentersTorch;
import com.astryxion.carpentersblocks.client.renderer.collapsible.CollapsibleModelRenderer;
import com.astryxion.carpentersblocks.client.renderer.slope.SlopeRenderHelper;
import com.astryxion.carpentersblocks.data.Stairs;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.stairs.StairsUtil;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;

public class CarpentersBlockRenderer {
   private static final StairsUtil STAIRS_UTIL = new StairsUtil();

   public static void renderBlock(TEBase te, TextureAtlasSprite sprite, BlockGetter world, BlockPos pos) {
      Block block = te.getBlockState().getBlock();
      if (block instanceof BlockCarpentersCollapsibleBlock) {
         CollapsibleModelRenderer.renderCollapsible(te, sprite);
      } else if (block instanceof BlockCarpentersStairs) {
         int data = te.getData();
         if (data >= 0 && data < Stairs.stairsList.length) {
            Stairs stairs = Stairs.stairsList[data];

            for(int box = 0; box < 3; ++box) {
               float[] bounds = STAIRS_UTIL.genBounds(box, stairs);
               if (bounds != null) {
                  renderBoxAuto((double)bounds[0], (double)bounds[1], (double)bounds[2], (double)bounds[3], (double)bounds[4], (double)bounds[5], sprite, te, world, pos);
               }
            }
         } else {
            renderBoxAuto((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)1.0F, sprite, te, world, pos);
            renderBoxAuto((double)0.5F, (double)0.5F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F, sprite, te, world, pos);
         }
      } else if (block instanceof BlockCarpentersBarrier) {
         CompoundShapeRenderer.renderBarrier(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersTorch) {
         CompoundShapeRenderer.renderTorch(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersLadder) {
         CompoundShapeRenderer.renderLadder(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersFlowerPot) {
         CompoundShapeRenderer.renderFlowerPot(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersLever) {
         CompoundShapeRenderer.renderLever(te, sprite);
      } else if (block instanceof BlockCarpentersButton) {
         CompoundShapeRenderer.renderButton(te, sprite);
      } else if (block instanceof BlockCarpentersGate) {
         CompoundShapeRenderer.renderGate(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersHatch) {
         CompoundShapeRenderer.renderHatch(te, sprite);
      } else if (block instanceof BlockCarpentersBed) {
         CompoundShapeRenderer.renderBed(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersGarageDoor) {
         CompoundShapeRenderer.renderGarageDoor(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersDoor) {
         CompoundShapeRenderer.renderDoor(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersDaylightSensor) {
         CompoundShapeRenderer.renderDaylightSensor(te, sprite, world, pos);
      } else if (block instanceof BlockCarpentersSafe) {
         CompoundShapeRenderer.renderSafe(te, sprite, world, pos);
      } else {
         BlockState state = te.getBlockState();
         net.minecraft.world.phys.shapes.VoxelShape shape = state.getShape(world, pos);
         AABB bb = shape.isEmpty() ? null : shape.bounds();
         double minX = bb != null ? bb.minX : (double)0.0F;
         double minY = bb != null ? bb.minY : (double)0.0F;
         double minZ = bb != null ? bb.minZ : (double)0.0F;
         double maxX = bb != null ? bb.maxX : (double)1.0F;
         double maxY = bb != null ? bb.maxY : (double)1.0F;
         double maxZ = bb != null ? bb.maxZ : (double)1.0F;
         renderBoxAuto(minX, minY, minZ, maxX, maxY, maxZ, sprite, te, world, pos);
      }

   }

   private static void renderBoxAuto(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, TextureAtlasSprite sprite, TEBase te, BlockGetter world, BlockPos pos) {
      SlopeRenderHelper.renderBox(minX, minY, minZ, maxX, maxY, maxZ, sprite);
   }
}

