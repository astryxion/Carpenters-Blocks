package com.astryxion.carpentersblocks.client.renderer.slope;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import org.joml.Vector3f;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

@Environment(EnvType.CLIENT)
public class SlopeItemStackRenderer implements SpecialModelRenderer<ItemStack> {
   public static final SlopeItemStackRenderer INSTANCE = new SlopeItemStackRenderer();

   public static final class Unbaked implements SpecialModelRenderer.Unbaked {
      public static final Unbaked INSTANCE = new Unbaked();
      public static final com.mojang.serialization.MapCodec<Unbaked> MAP_CODEC = com.mojang.serialization.MapCodec.unit(INSTANCE);

      public com.mojang.serialization.MapCodec<? extends SpecialModelRenderer.Unbaked> type() {
         return MAP_CODEC;
      }

      public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakingContext context) {
         return SlopeItemStackRenderer.INSTANCE;
      }
   }

   public SlopeItemStackRenderer() {
   }

   public ItemStack extractArgument(ItemStack itemStack) {
      return itemStack;
   }

   public void getExtents(java.util.function.Consumer<org.joml.Vector3fc> output) {
      output.accept(new Vector3f(0.0F, 0.0F, 0.0F));
      output.accept(new Vector3f(1.0F, 1.0F, 1.0F));
   }

   public void submit(ItemStack itemStack, com.mojang.blaze3d.vertex.PoseStack poseStack, SubmitNodeCollector collector, int combinedLight, int combinedOverlay, boolean hasFoil, int outlineColor) {
      collector.submitCustomGeometry(poseStack, RenderTypes.cutoutMovingBlock(), (pose, consumer) -> {
         SlopeRenderHelper.pose = pose;
         SlopeRenderHelper.entityFormat = true;
         SlopeRenderHelper.buffer = consumer;
         this.renderByItem(itemStack, 0.0F, combinedLight, net.minecraft.world.item.ItemDisplayContext.NONE);
         SlopeRenderHelper.buffer = null;
         SlopeRenderHelper.pose = null;
         SlopeRenderHelper.entityFormat = false;
      });
   }

   public void renderByItem(ItemStack itemStack, net.minecraft.world.item.ItemDisplayContext transform, com.mojang.blaze3d.vertex.PoseStack poseStack, SubmitNodeCollector collector, int combinedLight, int combinedOverlay) {
      this.submit(itemStack, poseStack, collector, combinedLight, combinedOverlay, false, 0);
   }

   public void renderByItem(ItemStack itemStack, float partialTicks) {
      this.renderByItem(itemStack, partialTicks, 15728880, net.minecraft.world.item.ItemDisplayContext.GUI);
   }

   public void renderByItem(ItemStack itemStack, float partialTicks, int combinedLight, net.minecraft.world.item.ItemDisplayContext transform) {
      int meta = itemStack.getDamageValue();
      CustomData customData = itemStack.get(DataComponents.CUSTOM_DATA);
      if (customData != null && customData.copyTag().contains("cbSlope")) {
         meta = customData.copyTag().getIntOr("cbSlope", 0);
      }
      Slope slope;
      switch (meta) {
         case 0:
         default:
            slope = Slope.WEDGE_POS_N;
            break;
         case 1:
            slope = Slope.OBL_INT_POS_NW;
            break;
         case 2:
            slope = Slope.OBL_EXT_POS_NW;
            break;
         case 3:
            slope = Slope.PRISM_POS;
            break;
         case 4:
            slope = Slope.PRISM_WEDGE_POS_N;
      }

      if (slope != null) {
         Minecraft mc = Minecraft.getInstance();
         TextureAtlasSprite frameSprite = IconRegistry.icon_uncovered_quartered;
         if (frameSprite == null) {
            frameSprite = mc.getAtlasManager().getAtlasOrThrow(net.minecraft.data.AtlasIds.BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
         }

         TextureAtlasSprite oblPos = IconRegistry.icon_uncovered_oblique_pos;
         TextureAtlasSprite oblNeg = IconRegistry.icon_uncovered_oblique_neg;
         if (oblPos == null) {
            oblPos = frameSprite;
         }

         if (oblNeg == null) {
            oblNeg = frameSprite;
         }

         RenderSystem.getModelViewStack().pushMatrix();
         SlopeRenderHelper.world = null;
         SlopeRenderHelper.pos = null;
         int blockLight = combinedLight & '\uffff';
         int skyLight = combinedLight >> 16 & '\uffff';

         try {
            if (SlopeRenderHelper.buffer != null) {
               SlopeModelRenderer.renderSlopeDirect(slope, SlopeRenderHelper.buffer, skyLight, blockLight, 1.0F, 1.0F, 1.0F, frameSprite, (TextureAtlasSprite)null, oblPos, oblNeg, (TextureAtlasSprite[])null);
            } else {
            BufferBuilder buffer = new BufferBuilder(new com.mojang.blaze3d.vertex.ByteBufferBuilder(786432), com.mojang.renderpearl.api.pipeline.PrimitiveTopology.QUADS, DefaultVertexFormat.BLOCK);
            SlopeModelRenderer.renderSlopeDirect(slope, buffer, skyLight, blockLight, 1.0F, 1.0F, 1.0F, frameSprite, (TextureAtlasSprite)null, oblPos, oblNeg, (TextureAtlasSprite[])null);
            com.mojang.blaze3d.vertex.MeshData mesh;
      try {
         mesh = buffer.buildOrThrow();
      } catch (IllegalStateException empty) {
         return;
      }
      try (mesh) {
               net.minecraft.client.renderer.rendertype.RenderType type = RenderTypes.cutoutMovingBlock();
               net.minecraft.client.renderer.rendertype.PreparedRenderType prepared = type.prepare();
               var device = RenderSystem.getDevice();
               com.mojang.renderpearl.api.buffers.GpuBuffer vertex = device.createBuffer(() -> "carpentersblocks-slope-item", com.mojang.renderpearl.api.buffers.GpuBuffer.USAGE_VERTEX | com.mojang.renderpearl.api.buffers.GpuBuffer.USAGE_COPY_DST, mesh.vertexBuffer());
               RenderSystem.getSequentialBuffer(type.primitiveTopology()).getBuffer(mesh.drawState().indexCount());
               net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo info = new net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo(vertex, null, mesh.drawState().indexType(), 0, 0, mesh.drawState().indexCount(), type.primitiveTopology());
               var rt = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               try (com.mojang.renderpearl.api.commands.RenderPass pass = device.createCommandEncoder().createRenderPass(() -> "carpentersblocks-slope-item", rt.getColorTextureView(), java.util.Optional.empty(), rt.getDepthTextureView(), java.util.OptionalDouble.empty())) {
                  prepared.drawFromBuffer(info, pass);
               }
               vertex.close();
            }
            }
         } finally {
         }

         RenderSystem.getModelViewStack().popMatrix();
      }
   }
}
