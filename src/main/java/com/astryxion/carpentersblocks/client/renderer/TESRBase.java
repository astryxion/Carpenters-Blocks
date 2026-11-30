package com.astryxion.carpentersblocks.client.renderer;

import com.astryxion.carpentersblocks.block.BlockCarpentersBlock;
import com.astryxion.carpentersblocks.block.BlockCarpentersPressurePlate;
import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.block.BlockCarpentersStairs;
import com.astryxion.carpentersblocks.block.BlockCarpentersTorch;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.client.renderer.slope.SlopeModelRenderer;
import com.astryxion.carpentersblocks.client.renderer.slope.SlopeRenderHelper;
import com.astryxion.carpentersblocks.data.Stairs;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.DyeHandler;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import com.astryxion.carpentersblocks.util.stairs.StairsUtil;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class TESRBase implements net.minecraft.client.renderer.blockentity.BlockEntityRenderer<net.minecraft.world.level.block.entity.BlockEntity> {
   public static final TESRBase STAGE = new TESRBase();
   private static final StairsUtil STAIRS_UTIL = new StairsUtil();

   public TESRBase(net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context ctx) {
   }

   public TESRBase() {
   }

   public void render(net.minecraft.world.level.block.entity.BlockEntity blockEntity, float partialTicks, com.mojang.blaze3d.vertex.PoseStack poseStack, net.minecraft.client.renderer.MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
      if (!(blockEntity instanceof TEBase te) || te.getLevel() == null) {
         return;
      }
      RenderType layer = RenderType.translucentMovingBlock();
      SlopeRenderHelper.pose = poseStack.last();
      SlopeRenderHelper.entityFormat = false;
      SlopeRenderHelper.packedLightFallback = packedLight;
      SlopeRenderHelper.buffer = bufferSource.getBuffer(layer);
      try {
         this.render(te, (double)0.0F, (double)0.0F, (double)0.0F, partialTicks, 0, 1.0F);
      } finally {
         SlopeRenderHelper.buffer = null;
         SlopeRenderHelper.pose = null;
         SlopeRenderHelper.entityFormat = false;
         SlopeRenderHelper.packedLightFallback = 0;
      }
   }

   public static boolean isTranslucentCover(TEBase te) {
      if (te == null) {
         return false;
      } else {
         ItemStack cover = BlockProperties.getCoverSafe(te, 6);
         Block block = BlockProperties.toBlock(cover);
         if (block instanceof BlockCoverable || block == Blocks.AIR) {
            return false;
         } else {
            BlockState coverState = block.defaultBlockState();
            net.minecraft.client.renderer.RenderType layer = net.minecraft.client.renderer.ItemBlockRenderTypes.getChunkRenderType(coverState);
            return layer == RenderType.translucent() || block instanceof net.minecraft.world.level.block.TransparentBlock || block instanceof net.minecraft.world.level.block.HalfTransparentBlock && !coverState.canOcclude();
         }
      }
   }

   public void renderFromWorld(TEBase te, com.mojang.blaze3d.vertex.PoseStack poseStack, float partialTicks) {
      if (te.getBlockPos() != null && Minecraft.getInstance().gameRenderer != null) {
         SlopeRenderHelper.pose = null;
         SlopeRenderHelper.entityFormat = false;
         SlopeRenderHelper.buffer = null;
         RenderSystem.getModelViewStack().pushMatrix();
         RenderSystem.getModelViewStack().mul(poseStack.last().pose());
         RenderSystem.applyModelViewMatrix();
         boolean translucent = isTranslucentCover(te);
         RenderType layer = translucent ? RenderType.translucent() : RenderType.cutout();
         layer.setupRenderState();
         RenderSystem.enableDepthTest();
         RenderSystem.depthMask(!translucent);
         this.render(te, (double)0.0F, (double)0.0F, (double)0.0F, partialTicks, 0, 1.0F);
         layer.clearRenderState();
         RenderSystem.depthMask(true);
         RenderSystem.getModelViewStack().popMatrix();
         RenderSystem.applyModelViewMatrix();
      }
   }

   protected void bindTexture(net.minecraft.resources.ResourceLocation loc) {
      RenderSystem.setShaderTexture(0, loc);
   }

   public void render(TEBase te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      if (te != null && te.getLevel() != null) {
         BlockPos pos = te.getBlockPos();
         BlockGetter world = te.getLevel();
         Minecraft mc = Minecraft.getInstance();
         BlockRenderDispatcher dispatcher = mc.getBlockRenderer();
         BlockState renderState = null;
         if (te.hasAttribute(TEBase.ATTR_COVER[6])) {
            ItemStack cover = BlockProperties.getCover(te, 6);
            if (!cover.isEmpty()) {
               Block b = BlockProperties.toBlock(cover);
               if (b != Blocks.AIR && !(b instanceof BlockCoverable)) {
                  renderState = b.defaultBlockState();
               }
            }
         }

         if (renderState == null) {
            renderState = te.getBlockState();
         }

         dispatcher.getBlockModel(renderState);
         SlopeRenderHelper.world = world;
         SlopeRenderHelper.pos = pos;
         SlopeRenderHelper.minLight = te.getLightEmission();
         boolean externalBuffer = SlopeRenderHelper.buffer != null;
         Tesselator tessellator = Tesselator.getInstance();
         BufferBuilder tessBuffer = null;
         if (!externalBuffer) {
            RenderSystem.getModelViewStack().pushMatrix(); RenderSystem.applyModelViewMatrix();
            RenderSystem.getModelViewStack().translate((float)x, (float)y, (float)z); RenderSystem.applyModelViewMatrix();
            this.bindTexture(TextureAtlas.LOCATION_BLOCKS);
            boolean translucentCover = isTranslucentCover(te);
            RenderSystem.setShader(translucentCover ? GameRenderer::getRendertypeTranslucentShader : GameRenderer::getRendertypeCutoutShader);
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_BLOCKS);
            Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(!translucentCover);
            RenderSystem.enableCull();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
            tessBuffer = tessellator.begin(com.mojang.blaze3d.vertex.VertexFormat.Mode.QUADS, DefaultVertexFormat.BLOCK);
            SlopeRenderHelper.buffer = tessBuffer;
         }

         VertexConsumer buffer = SlopeRenderHelper.buffer;
         TextureAtlasSprite coverSprite = null;
         if (te.hasAttribute(TEBase.ATTR_COVER[6])) {
            ItemStack cover = BlockProperties.getCover(te, 6);
            coverSprite = SlopeRenderHelper.spriteForCover(cover, Direction.NORTH);
         }

         int turfType = SlopeRenderHelper.getTurfType(te);
         if (turfType == 1) {
            coverSprite = SlopeRenderHelper.getTurfSideSprite(1);
         } else if (turfType == 2) {
            coverSprite = SlopeRenderHelper.getTurfSideSprite(2);
         } else if (turfType == 3) {
            coverSprite = SlopeRenderHelper.getTurfSideSprite(3);
         }

         Block block = te.getBlockState().getBlock();
         TextureAtlasSprite defaultFrame;
         if (!(block instanceof BlockCarpentersBlock) && !(block instanceof BlockCarpentersStairs)) {
            if (!(block instanceof BlockCarpentersPressurePlate) && !(block instanceof BlockCarpentersSlope)) {
               if (block instanceof BlockCarpentersTorch) {
                  defaultFrame = IconRegistry.icon_uncovered_solid;
                  if (defaultFrame == null) {
                     defaultFrame = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.ResourceLocation.parse("carpentersblocks:blocks/general/solid"));
                  }
               } else {
                  defaultFrame = IconRegistry.icon_uncovered_solid;
                  if (defaultFrame == null) {
                     defaultFrame = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.ResourceLocation.parse("carpentersblocks:blocks/general/solid"));
                  }
               }
            } else {
               defaultFrame = IconRegistry.icon_uncovered_full;
               if (defaultFrame == null) {
                  defaultFrame = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.ResourceLocation.parse("carpentersblocks:blocks/general/full_frame"));
               }
            }
         } else {
            defaultFrame = IconRegistry.icon_uncovered_quartered;
            if (defaultFrame == null) {
               defaultFrame = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.ResourceLocation.parse("carpentersblocks:blocks/general/quartered_frame"));
            }
         }

         int combined = net.minecraft.client.renderer.LevelRenderer.getLightColor((net.minecraft.world.level.BlockAndTintGetter)world, pos);
         if (combined == 0 && SlopeRenderHelper.packedLightFallback != 0) {
            combined = SlopeRenderHelper.packedLightFallback;
         }
         int sky = combined >> 16 & '\uffff';
         int blk = combined & '\uffff';
         float r = 1.0F;
         float g = 1.0F;
         float b = 1.0F;
         int dyeIdx = te.hasAttribute(TEBase.ATTR_DYE[6]) ? 6 : -1;
         if (dyeIdx == -1) {
            for(int s = 0; s < 6; ++s) {
               if (te.hasAttribute(TEBase.ATTR_DYE[s])) {
                  dyeIdx = s;
                  break;
               }
            }
         }

         if (dyeIdx != -1) {
            ItemStack dyeStack = te.getAttribute(TEBase.ATTR_DYE[dyeIdx]);
            int rgb = DyeHandler.getColor(dyeStack);
            r = (float)(rgb >> 16 & 255) / 255.0F;
            g = (float)(rgb >> 8 & 255) / 255.0F;
            b = (float)(rgb & 255) / 255.0F;
         } else if (te.hasAttribute(TEBase.ATTR_COVER[6])) {
            ItemStack cover = BlockProperties.getCover(te, 6);
            if (!cover.isEmpty()) {
               Block covBlock = BlockProperties.toBlock(cover);
               if (covBlock == Blocks.OAK_LEAVES || covBlock == Blocks.ACACIA_LEAVES) {
                  BlockState bState = covBlock.defaultBlockState();
                  int foliageColor = mc.getBlockColors().getColor(bState, (BlockAndTintGetter)world, pos, 0);
                  if (foliageColor != -1) {
                     r = (float)(foliageColor >> 16 & 255) / 255.0F;
                     g = (float)(foliageColor >> 8 & 255) / 255.0F;
                     b = (float)(foliageColor & 255) / 255.0F;
                  }
               }
            }
         }

         SlopeRenderHelper.turfType = turfType;
         SlopeRenderHelper.isGrass = turfType != 0;
         SlopeRenderHelper.activeCoverSprite = coverSprite;
         SlopeRenderHelper.world = world;
         SlopeRenderHelper.pos = pos;
         if (turfType != 0) {
            SlopeRenderHelper.turfTop = SlopeRenderHelper.getTurfTopSprite(turfType);
            SlopeRenderHelper.turfSide = SlopeRenderHelper.getTurfSideSprite(turfType);
            SlopeRenderHelper.turfOverlay = SlopeRenderHelper.getTurfOverlaySprite(turfType);
            SlopeRenderHelper.turfDirt = SlopeRenderHelper.dirtSprite();
            boolean isDyed = dyeIdx != -1;
            float[] tints = SlopeRenderHelper.getTurfTint(turfType, world, pos, isDyed);
            SlopeRenderHelper.turfTintR = tints[0];
            SlopeRenderHelper.turfTintG = tints[1];
            SlopeRenderHelper.turfTintB = tints[2];
            SlopeRenderHelper.grassTop = SlopeRenderHelper.turfTop;
            SlopeRenderHelper.grassSide = SlopeRenderHelper.turfSide;
            SlopeRenderHelper.grassOverlay = SlopeRenderHelper.turfOverlay;
            SlopeRenderHelper.grassDirt = SlopeRenderHelper.turfDirt;
            SlopeRenderHelper.grassTintR = tints[0];
            SlopeRenderHelper.grassTintG = tints[1];
            SlopeRenderHelper.grassTintB = tints[2];
         } else {
            SlopeRenderHelper.turfTop = null;
            SlopeRenderHelper.turfSide = null;
            SlopeRenderHelper.turfOverlay = null;
            SlopeRenderHelper.turfDirt = null;
            SlopeRenderHelper.grassTop = null;
            SlopeRenderHelper.grassSide = null;
            SlopeRenderHelper.grassOverlay = null;
            SlopeRenderHelper.grassDirt = null;
         }

         if (te.getBlockState().getBlock() instanceof BlockCarpentersSlope) {
            TextureAtlasSprite oblPos = IconRegistry.icon_uncovered_oblique_pos;
            if (oblPos == null) {
               oblPos = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.ResourceLocation.parse("carpentersblocks:blocks/slope/oblique_pos"));
            }

            TextureAtlasSprite oblNeg = IconRegistry.icon_uncovered_oblique_neg;
            if (oblNeg == null) {
               oblNeg = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.resources.ResourceLocation.parse("carpentersblocks:blocks/slope/oblique_neg"));
            }

            SlopeModelRenderer.renderSlope(te, buffer, sky, blk, r, g, b, defaultFrame, coverSprite, oblPos, oblNeg);
         } else {
            SlopeRenderHelper.buffer = buffer;
            SlopeRenderHelper.skyLight = sky;
            SlopeRenderHelper.blockLight = blk;
            SlopeRenderHelper.baseR = r;
            SlopeRenderHelper.baseG = g;
            SlopeRenderHelper.baseB = b;
            SlopeRenderHelper.startDrawing(7);
            TextureAtlasSprite activeSprite = coverSprite != null ? coverSprite : defaultFrame;
            CarpentersBlockRenderer.renderBlock(te, activeSprite, world, pos);
         }

         this.renderSideCovers(te, buffer, dispatcher, mc, world, pos, sky, blk);
         if (!externalBuffer) {
            try {
               com.mojang.blaze3d.vertex.BufferUploader.drawWithShader(tessBuffer.buildOrThrow());
            } catch (IllegalStateException empty) {
            }

            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.getModelViewStack().popMatrix(); RenderSystem.applyModelViewMatrix();
         }

         SlopeRenderHelper.turfType = 0;
         SlopeRenderHelper.isGrass = false;
         SlopeRenderHelper.activeCoverSprite = null;
         SlopeRenderHelper.turfTop = null;
         SlopeRenderHelper.turfSide = null;
         SlopeRenderHelper.turfOverlay = null;
         SlopeRenderHelper.turfDirt = null;
         SlopeRenderHelper.grassTop = null;
         SlopeRenderHelper.grassSide = null;
         SlopeRenderHelper.grassOverlay = null;
         SlopeRenderHelper.grassDirt = null;
         this.renderChiselDesigns(te, x, y, z, sky, blk);
      }
   }

   private void renderChiselDesigns(TEBase te, double x, double y, double z, int sky, int blk) {
      String globalDesign = te.hasChiselDesign(6) ? te.getChiselDesign(6) : null;
      String[] sideDesigns = new String[6];
      boolean hasAny = false;

      for(int s = 0; s < 6; ++s) {
         if (te.hasChiselDesign(s)) {
            sideDesigns[s] = te.getChiselDesign(s);
            hasAny = true;
         } else if (globalDesign != null && !globalDesign.isEmpty()) {
            sideDesigns[s] = globalDesign;
            hasAny = true;
         }
      }

      if (hasAny) {
         TextureAtlasSprite[] chiselSprites = new TextureAtlasSprite[6];

         for(int s = 0; s < 6; ++s) {
            if (sideDesigns[s] != null && !te.hasAttribute(TEBase.ATTR_COVER[s])) {
               chiselSprites[s] = IconRegistry.getChiselSprite(sideDesigns[s]);
            }
         }

         Minecraft mc = Minecraft.getInstance();
         BlockPos pos = te.getBlockPos();
         BlockGetter world = te.getLevel();
         VertexConsumer savedBuffer = SlopeRenderHelper.buffer;
         boolean usePose = SlopeRenderHelper.pose != null;
         if (!usePose) {
            RenderSystem.getModelViewStack().pushMatrix(); RenderSystem.applyModelViewMatrix();
            RenderSystem.getModelViewStack().translate((float)x, (float)y, (float)z); RenderSystem.applyModelViewMatrix();
            this.bindTexture(TextureAtlas.LOCATION_BLOCKS);
            RenderSystem.setShader(GameRenderer::getRendertypeCutoutShader);
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_BLOCKS);
            Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer();
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
         }

         Tesselator tessellator = Tesselator.getInstance();
         BufferBuilder buffer = tessellator.begin(com.mojang.blaze3d.vertex.VertexFormat.Mode.QUADS, DefaultVertexFormat.BLOCK);
         boolean savedEntityFormat = SlopeRenderHelper.entityFormat;
         SlopeRenderHelper.entityFormat = false;
         SlopeRenderHelper.buffer = buffer;
         SlopeRenderHelper.faceSprites = chiselSprites;
         if (te.getBlockState().getBlock() instanceof BlockCarpentersSlope) {
            SlopeModelRenderer.renderSlope(te, buffer, sky, blk, 1.0F, 1.0F, 1.0F, (TextureAtlasSprite)null, (TextureAtlasSprite)null, (TextureAtlasSprite)null, (TextureAtlasSprite)null);
         } else {
            SlopeRenderHelper.buffer = buffer;
            SlopeRenderHelper.skyLight = sky;
            SlopeRenderHelper.blockLight = blk;
            SlopeRenderHelper.baseR = 1.0F;
            SlopeRenderHelper.baseG = 1.0F;
            SlopeRenderHelper.baseB = 1.0F;
            SlopeRenderHelper.startDrawing(7);
            CarpentersBlockRenderer.renderBlock(te, (TextureAtlasSprite)null, world, pos);
         }

         SlopeRenderHelper.faceSprites = null;

         for(int s = 0; s < 6; ++s) {
            if (te.hasAttribute(TEBase.ATTR_COVER[s]) && sideDesigns[s] != null) {
               TextureAtlasSprite chiselSprite = IconRegistry.getChiselSprite(sideDesigns[s]);
               if (chiselSprite != null) {
                  double offset = (double)0.0625F;
                  ItemStack sc = BlockProperties.getCover(te, s);
                  if (!sc.isEmpty()) {
                     Block sb = BlockProperties.toBlock(sc);
                     if (s == 1 && (sb == Blocks.SNOW_BLOCK || sb == Blocks.SNOW_BLOCK)) {
                        offset = (double)0.125F;
                     }
                  }

                  this.renderSideCoverForBlock(te, s, chiselSprite, te.getBlockState().getBlock(), world, pos, offset);
               }
            }
         }

         SlopeRenderHelper.offsetX = (double)0.0F;
         SlopeRenderHelper.offsetY = (double)0.0F;
         SlopeRenderHelper.offsetZ = (double)0.0F;
         if (usePose) {
            RenderType.translucentMovingBlock().setupRenderState();
         }

         GlStateManager._enablePolygonOffset();
         GlStateManager._polygonOffset(-1.0F, -10.0F);
         try {
            com.mojang.blaze3d.vertex.BufferUploader.drawWithShader(buffer.buildOrThrow());
         } catch (IllegalStateException empty) {
         }

         GlStateManager._disablePolygonOffset();
         if (usePose) {
            RenderType.translucentMovingBlock().clearRenderState();
         } else {
            RenderSystem.disableBlend();
            RenderSystem.getModelViewStack().popMatrix(); RenderSystem.applyModelViewMatrix();
         }

         SlopeRenderHelper.entityFormat = savedEntityFormat;
         SlopeRenderHelper.buffer = savedBuffer;
      }
   }

   private void renderSideCovers(TEBase te, VertexConsumer buffer, BlockRenderDispatcher dispatcher, Minecraft mc, BlockGetter world, BlockPos pos, int sky, int blk) {
      boolean hasAnySideCover = false;

      for(int s = 0; s < 6; ++s) {
         if (te.hasAttribute(TEBase.ATTR_COVER[s])) {
            hasAnySideCover = true;
            break;
         }
      }

      if (hasAnySideCover) {
         Block block = te.getBlockState().getBlock();

         for(int side = 0; side < 6; ++side) {
            if (te.hasAttribute(TEBase.ATTR_COVER[side])) {
               ItemStack sideCover = BlockProperties.getCover(te, side);
               if (!sideCover.isEmpty()) {
                  Block sideBlock = BlockProperties.toBlock(sideCover);
                  if (sideBlock != Blocks.AIR && !(sideBlock instanceof BlockCoverable)) {
                     BlockState sideState = sideBlock.defaultBlockState();
                     TextureAtlasSprite sideSprite = SlopeRenderHelper.spriteForState(sideState, Direction.from3DDataValue(side));
                     if (sideSprite != null) {
                        double offset = (double)0.0625F;
                        if (side == 1 && (sideBlock == Blocks.SNOW_BLOCK || sideBlock == Blocks.SNOW_BLOCK)) {
                           offset = (double)0.125F;
                        }

                        float sideR = 1.0F;
                        float sideG = 1.0F;
                        float sideB = 1.0F;
                        if (te.hasAttribute(TEBase.ATTR_DYE[side])) {
                           ItemStack dyeStack = te.getAttribute(TEBase.ATTR_DYE[side]);
                           int rgb = DyeHandler.getColor(dyeStack);
                           sideR = (float)(rgb >> 16 & 255) / 255.0F;
                           sideG = (float)(rgb >> 8 & 255) / 255.0F;
                           sideB = (float)(rgb & 255) / 255.0F;
                        } else if (sideBlock == Blocks.OAK_LEAVES || sideBlock == Blocks.ACACIA_LEAVES) {
                           int foliageColor = mc.getBlockColors().getColor(sideState, (BlockAndTintGetter)world, pos, 0);
                           if (foliageColor != -1) {
                              sideR = (float)(foliageColor >> 16 & 255) / 255.0F;
                              sideG = (float)(foliageColor >> 8 & 255) / 255.0F;
                              sideB = (float)(foliageColor & 255) / 255.0F;
                           }
                        }

                        int sideTurfType = SlopeRenderHelper.getTurfTypeFromStack(sideCover);
                        if (sideTurfType != 0) {
                           SlopeRenderHelper.turfType = sideTurfType;
                           SlopeRenderHelper.isGrass = true;
                           SlopeRenderHelper.activeCoverSprite = sideSprite;
                           SlopeRenderHelper.turfTop = SlopeRenderHelper.getTurfTopSprite(sideTurfType);
                           SlopeRenderHelper.turfSide = SlopeRenderHelper.getTurfSideSprite(sideTurfType);
                           SlopeRenderHelper.turfOverlay = SlopeRenderHelper.getTurfOverlaySprite(sideTurfType);
                           SlopeRenderHelper.turfDirt = SlopeRenderHelper.dirtSprite();
                           boolean isDyed = te.hasAttribute(TEBase.ATTR_DYE[side]);
                           float[] tints = SlopeRenderHelper.getTurfTint(sideTurfType, world, pos, isDyed);
                           SlopeRenderHelper.turfTintR = tints[0];
                           SlopeRenderHelper.turfTintG = tints[1];
                           SlopeRenderHelper.turfTintB = tints[2];
                           SlopeRenderHelper.grassTop = SlopeRenderHelper.turfTop;
                           SlopeRenderHelper.grassSide = SlopeRenderHelper.turfSide;
                           SlopeRenderHelper.grassOverlay = SlopeRenderHelper.turfOverlay;
                           SlopeRenderHelper.grassDirt = SlopeRenderHelper.turfDirt;
                           SlopeRenderHelper.grassTintR = tints[0];
                           SlopeRenderHelper.grassTintG = tints[1];
                           SlopeRenderHelper.grassTintB = tints[2];
                        } else {
                           SlopeRenderHelper.turfType = 0;
                           SlopeRenderHelper.isGrass = false;
                           SlopeRenderHelper.activeCoverSprite = null;
                           SlopeRenderHelper.turfTop = null;
                           SlopeRenderHelper.turfSide = null;
                           SlopeRenderHelper.turfOverlay = null;
                           SlopeRenderHelper.turfDirt = null;
                           SlopeRenderHelper.grassTop = null;
                           SlopeRenderHelper.grassSide = null;
                           SlopeRenderHelper.grassOverlay = null;
                           SlopeRenderHelper.grassDirt = null;
                        }

                        SlopeRenderHelper.buffer = buffer;
                        SlopeRenderHelper.skyLight = sky;
                        SlopeRenderHelper.blockLight = blk;
                        SlopeRenderHelper.baseR = sideR;
                        SlopeRenderHelper.baseG = sideG;
                        SlopeRenderHelper.baseB = sideB;
                        SlopeRenderHelper.startDrawing(7);
                        this.renderSideCoverForBlock(te, side, sideSprite, block, world, pos, offset);
                        SlopeRenderHelper.offsetX = (double)0.0F;
                        SlopeRenderHelper.offsetY = (double)0.0F;
                        SlopeRenderHelper.offsetZ = (double)0.0F;
                     }
                  }
               }
            }
         }

         SlopeRenderHelper.turfType = 0;
         SlopeRenderHelper.isGrass = false;
         SlopeRenderHelper.activeCoverSprite = null;
      }
   }

   private void renderSideCoverForBlock(TEBase te, int side, TextureAtlasSprite sprite, Block block, BlockGetter world, BlockPos pos, double offset) {
      if (block instanceof BlockCarpentersBlock) {
         AABB bb = BlockCarpentersBlock.BOUNDS[0];
         int d = te.getData();
         if (d >= 0 && d < BlockCarpentersBlock.BOUNDS.length) {
            bb = BlockCarpentersBlock.BOUNDS[d];
         }

         double[] b = new double[]{bb.minX, bb.minY, bb.minZ, bb.maxX, bb.maxY, bb.maxZ};
         double[] localBounds = new double[6];
         int[] offsetXYZ = new int[3];
         this.getSideCoverRenderBounds(b, side, offset, localBounds, offsetXYZ);
         this.renderSideCoverBox(localBounds, offsetXYZ[0], offsetXYZ[1], offsetXYZ[2], sprite);
      } else if (block instanceof BlockCarpentersStairs) {
         int data = te.getData();
         if (data >= 0 && data < Stairs.stairsList.length) {
            Stairs stairs = Stairs.stairsList[data];

            for(int box = 0; box < 3; ++box) {
               float[] fBounds = STAIRS_UTIL.genBounds(box, stairs);
               if (fBounds != null) {
                  double[] b = new double[]{(double)fBounds[0], (double)fBounds[1], (double)fBounds[2], (double)fBounds[3], (double)fBounds[4], (double)fBounds[5]};
                  double[] localBounds = new double[6];
                  int[] offsetXYZ = new int[3];
                  this.getSideCoverRenderBounds(b, side, offset, localBounds, offsetXYZ);
                  if (STAIRS_UTIL.clipSideCoverBounds(localBounds, stairs.stairsID, box, side)) {
                     this.renderSideCoverBox(localBounds, offsetXYZ[0], offsetXYZ[1], offsetXYZ[2], sprite);
                  }
               }
            }
         }
      } else if (block instanceof BlockCarpentersSlope) {
         if (world.getBlockState(pos).isFaceSturdy(world, pos, Direction.from3DDataValue(side))) {
            double[] b = new double[]{(double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F};
            double[] localBounds = new double[6];
            int[] offsetXYZ = new int[3];
            this.getSideCoverRenderBounds(b, side, offset, localBounds, offsetXYZ);
            this.renderSideCoverBox(localBounds, offsetXYZ[0], offsetXYZ[1], offsetXYZ[2], sprite);
         }
      } else {
         BlockState state = te.getLevel().getBlockState(pos);
         net.minecraft.world.phys.shapes.VoxelShape shape = state.getShape(world, pos);
         AABB bb = shape.isEmpty() ? null : shape.bounds();
         double[] b = new double[]{bb != null ? bb.minX : (double)0.0F, bb != null ? bb.minY : (double)0.0F, bb != null ? bb.minZ : (double)0.0F, bb != null ? bb.maxX : (double)1.0F, bb != null ? bb.maxY : (double)1.0F, bb != null ? bb.maxZ : (double)1.0F};
         double[] localBounds = new double[6];
         int[] offsetXYZ = new int[3];
         this.getSideCoverRenderBounds(b, side, offset, localBounds, offsetXYZ);
         this.renderSideCoverBox(localBounds, offsetXYZ[0], offsetXYZ[1], offsetXYZ[2], sprite);
      }

   }

   private void getSideCoverRenderBounds(double[] src, int side, double offset, double[] outBounds, int[] outOffset) {
      double minX = src[0];
      double minY = src[1];
      double minZ = src[2];
      double maxX = src[3];
      double maxY = src[4];
      double maxZ = src[5];
      int dx = 0;
      int dy = 0;
      int dz = 0;
      switch (side) {
         case 0:
            if (minY > (double)0.0F) {
               maxY = minY;
               minY -= offset;
            } else {
               maxY = (double)1.0F;
               minY = maxY - offset;
               --dy;
            }
            break;
         case 1:
            if (maxY < (double)1.0F) {
               minY = maxY;
               maxY += offset;
            } else {
               maxY = offset;
               minY = (double)0.0F;
               ++dy;
            }
            break;
         case 2:
            if (minZ > (double)0.0F) {
               maxZ = minZ;
               minZ -= offset;
            } else {
               maxZ = (double)1.0F;
               minZ = maxZ - offset;
               --dz;
            }
            break;
         case 3:
            if (maxZ < (double)1.0F) {
               minZ = maxZ;
               maxZ += offset;
            } else {
               maxZ = offset;
               minZ = (double)0.0F;
               ++dz;
            }
            break;
         case 4:
            if (minX > (double)0.0F) {
               maxX = minX;
               minX -= offset;
            } else {
               maxX = (double)1.0F;
               minX = maxX - offset;
               --dx;
            }
            break;
         case 5:
            if (maxX < (double)1.0F) {
               minX = maxX;
               maxX += offset;
            } else {
               maxX = offset;
               minX = (double)0.0F;
               ++dx;
            }
      }

      outBounds[0] = minX;
      outBounds[1] = minY;
      outBounds[2] = minZ;
      outBounds[3] = maxX;
      outBounds[4] = maxY;
      outBounds[5] = maxZ;
      outOffset[0] = dx;
      outOffset[1] = dy;
      outOffset[2] = dz;
   }

   private void renderSideCoverBox(double[] localBounds, int dx, int dy, int dz, TextureAtlasSprite sprite) {
      SlopeRenderHelper.offsetX = (double)dx;
      SlopeRenderHelper.offsetY = (double)dy;
      SlopeRenderHelper.offsetZ = (double)dz;
      SlopeRenderHelper.renderBox(localBounds[0], localBounds[1], localBounds[2], localBounds[3], localBounds[4], localBounds[5], sprite);
   }
}
