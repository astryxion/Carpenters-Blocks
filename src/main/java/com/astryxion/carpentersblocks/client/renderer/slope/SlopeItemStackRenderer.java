package com.astryxion.carpentersblocks.client.renderer.slope;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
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
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SlopeItemStackRenderer implements SpecialModelRenderer<ItemStack> {
   public static final SlopeItemStackRenderer INSTANCE = new SlopeItemStackRenderer();

   public static final class Unbaked implements SpecialModelRenderer.Unbaked<ItemStack> {
      public static final Unbaked INSTANCE = new Unbaked();
      public static final com.mojang.serialization.MapCodec<Unbaked> MAP_CODEC = com.mojang.serialization.MapCodec.unit(INSTANCE);

      public com.mojang.serialization.MapCodec<? extends SpecialModelRenderer.Unbaked<ItemStack>> type() {
         return MAP_CODEC;
      }

      public SpecialModelRenderer<ItemStack> bake(SpecialModelRenderer.BakingContext context) {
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
            frameSprite = mc.getAtlasManager().getAtlasOrThrow(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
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
            boolean externalBuffer = SlopeRenderHelper.buffer != null;
            com.mojang.blaze3d.vertex.VertexConsumer consumer;
            if (externalBuffer) {
               consumer = SlopeRenderHelper.buffer;
            } else {
               Tesselator tessellator = Tesselator.getInstance();
               consumer = tessellator.begin(com.mojang.blaze3d.vertex.VertexFormat.Mode.QUADS, DefaultVertexFormat.BLOCK);
               SlopeRenderHelper.buffer = consumer;
            }
            SlopeModelRenderer.renderSlopeDirect(slope, consumer, skyLight, blockLight, 1.0F, 1.0F, 1.0F, frameSprite, (TextureAtlasSprite)null, oblPos, oblNeg, (TextureAtlasSprite[])null);
            if (!externalBuffer) {
               try {
                  net.minecraft.client.renderer.rendertype.RenderTypes.cutoutMovingBlock().draw(((BufferBuilder)consumer).buildOrThrow());
               } catch (IllegalStateException empty) {
               }
               SlopeRenderHelper.buffer = null;
            }

         } finally {
         }

         RenderSystem.getModelViewStack().popMatrix();
      }
   }
}
