package com.astryxion.carpentersblocks.client.renderer.slope;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SlopeItemStackRenderer extends BlockEntityWithoutLevelRenderer {
   public static final SlopeItemStackRenderer INSTANCE = new SlopeItemStackRenderer();

   public SlopeItemStackRenderer() {
      super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
   }

   public void renderByItem(ItemStack itemStack, net.minecraft.world.item.ItemDisplayContext transform, com.mojang.blaze3d.vertex.PoseStack poseStack, net.minecraft.client.renderer.MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
      RenderSystem.setShader(GameRenderer::getRendertypeCutoutShader);
      RenderSystem.getModelViewStack().pushPose();
      RenderSystem.getModelViewStack().mulPoseMatrix(poseStack.last().pose());
      RenderSystem.applyModelViewMatrix();
      this.renderByItem(itemStack, 0.0F, combinedLight, transform);
      RenderSystem.getModelViewStack().popPose();
      RenderSystem.applyModelViewMatrix();
   }

   public void renderByItem(ItemStack itemStack, float partialTicks) {
      this.renderByItem(itemStack, partialTicks, 15728880, net.minecraft.world.item.ItemDisplayContext.GUI);
   }

   public void renderByItem(ItemStack itemStack, float partialTicks, int combinedLight, net.minecraft.world.item.ItemDisplayContext transform) {
      int meta = itemStack.getDamageValue();
      if (itemStack.hasTag() && itemStack.getTag().contains("cbSlope")) {
         meta = itemStack.getTag().getInt("cbSlope");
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
         RenderSystem.setShader(GameRenderer::getRendertypeCutoutShader);
         RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_BLOCKS);
         Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer();
         TextureAtlasSprite frameSprite = IconRegistry.icon_uncovered_quartered;
         if (frameSprite == null) {
            frameSprite = mc.getModelManager().getAtlas(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
         }

         TextureAtlasSprite oblPos = IconRegistry.icon_uncovered_oblique_pos;
         TextureAtlasSprite oblNeg = IconRegistry.icon_uncovered_oblique_neg;
         if (oblPos == null) {
            oblPos = frameSprite;
         }

         if (oblNeg == null) {
            oblNeg = frameSprite;
         }

         RenderSystem.getModelViewStack().pushPose(); RenderSystem.applyModelViewMatrix();
         if (transform == net.minecraft.world.item.ItemDisplayContext.GUI) {
            Lighting.setupForFlatItems();
         }

         RenderSystem.enableBlend();
         RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         SlopeRenderHelper.world = null;
         SlopeRenderHelper.pos = null;
         int blockLight = combinedLight & '\uffff';
         int skyLight = combinedLight >> 16 & '\uffff';

         try {
            Tesselator tessellator = Tesselator.getInstance();
            BufferBuilder buffer = tessellator.getBuilder();
            buffer.begin(com.mojang.blaze3d.vertex.VertexFormat.Mode.QUADS, DefaultVertexFormat.BLOCK);
            SlopeModelRenderer.renderSlopeDirect(slope, buffer, skyLight, blockLight, 1.0F, 1.0F, 1.0F, frameSprite, (TextureAtlasSprite)null, oblPos, oblNeg, (TextureAtlasSprite[])null);
            tessellator.end();
         } finally {
            if (transform == net.minecraft.world.item.ItemDisplayContext.GUI) {
               Lighting.setupFor3DItems();
            }
         }

         RenderSystem.getModelViewStack().popPose(); RenderSystem.applyModelViewMatrix();
      }
   }
}
