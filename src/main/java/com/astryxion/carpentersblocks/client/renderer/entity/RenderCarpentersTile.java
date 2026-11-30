package com.astryxion.carpentersblocks.client.renderer.entity;

import com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile;
import com.astryxion.carpentersblocks.util.handler.DyeHandler;
import com.astryxion.carpentersblocks.util.registry.IconRegistry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public class RenderCarpentersTile extends EntityRenderer<EntityCarpentersTile> {
   public RenderCarpentersTile(net.minecraft.client.renderer.entity.EntityRendererProvider.Context ctx) {
      super(ctx);
   }

   public void render(EntityCarpentersTile entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
      TextureAtlasSprite sprite = IconRegistry.getTileSprite(entity.getDesign());
      if (sprite == null) {
         sprite = IconRegistry.icon_tile_blank;
      }

      if (sprite == null) {
         sprite = Minecraft.getInstance().getModelManager().getAtlas(TextureAtlas.LOCATION_BLOCKS).getSprite(net.minecraft.client.renderer.texture.MissingTextureAtlasSprite.getLocation());
      }

      int color = DyeHandler.getColor(entity.getDye());
      float r = (float)(color >> 16 & 255) / 255.0F;
      float g = (float)(color >> 8 & 255) / 255.0F;
      float b = (float)(color & 255) / 255.0F;
      BlockPos blockpos = BlockPos.containing(entity.getX(), entity.getY(), entity.getZ());
      int light = LevelRenderer.getLightColor(entity.level(), blockpos);
      double[] bounds = entity.getBounds();
      int rot = entity.getRotation() & 3;
      VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutout(InventoryMenu.BLOCK_ATLAS));
      PoseStack.Pose pose = poseStack.last();
      this.renderBox(consumer, pose.pose(), pose.normal(), bounds[0], bounds[1], bounds[2], bounds[3], bounds[4], bounds[5], sprite, r, g, b, light, rot);
      super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
   }

   public ResourceLocation getTextureLocation(EntityCarpentersTile entity) {
      return TextureAtlas.LOCATION_BLOCKS;
   }

   private void renderBox(VertexConsumer buffer, Matrix4f pose, Matrix3f normal, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, TextureAtlasSprite icon, float r, float g, float b, int light, int rot) {
      this.renderFace(buffer, pose, normal, minX, minY, maxZ, minX, minY, minZ, maxX, minY, minZ, maxX, minY, maxZ, icon, r * 0.5F, g * 0.5F, b * 0.5F, light, rot);
      this.renderFace(buffer, pose, normal, maxX, maxY, maxZ, maxX, maxY, minZ, minX, maxY, minZ, minX, maxY, maxZ, icon, r, g, b, light, rot);
      this.renderFace(buffer, pose, normal, maxX, maxY, minZ, maxX, minY, minZ, minX, minY, minZ, minX, maxY, minZ, icon, r * 0.8F, g * 0.8F, b * 0.8F, light, rot);
      this.renderFace(buffer, pose, normal, minX, maxY, maxZ, minX, minY, maxZ, maxX, minY, maxZ, maxX, maxY, maxZ, icon, r * 0.8F, g * 0.8F, b * 0.8F, light, rot);
      this.renderFace(buffer, pose, normal, minX, maxY, minZ, minX, minY, minZ, minX, minY, maxZ, minX, maxY, maxZ, icon, r * 0.6F, g * 0.6F, b * 0.6F, light, rot);
      this.renderFace(buffer, pose, normal, maxX, maxY, maxZ, maxX, minY, maxZ, maxX, minY, minZ, maxX, maxY, minZ, icon, r * 0.6F, g * 0.6F, b * 0.6F, light, rot);
   }

   private void renderFace(VertexConsumer buffer, Matrix4f pose, Matrix3f normal, double x0, double y0, double z0, double x1, double y1, double z1, double x2, double y2, double z2, double x3, double y3, double z3, TextureAtlasSprite icon, float cr, float cg, float cb, int light, int rot) {
      double u0 = (double)icon.getU0();
      double v0 = (double)icon.getV1();
      double u1 = (double)icon.getU0();
      double v1 = (double)icon.getV0();
      double u2 = (double)icon.getU1();
      double v2 = (double)icon.getV0();
      double u3 = (double)icon.getU1();
      double v3 = (double)icon.getV1();
      double[][] uvs = new double[][]{{u0, v0}, {u1, v1}, {u2, v2}, {u3, v3}};
      int i0 = (0 + rot) % 4;
      int i1 = (1 + rot) % 4;
      int i2 = (2 + rot) % 4;
      int i3 = (3 + rot) % 4;
      float nx = (float)((y1 - y0) * (z2 - z0) - (z1 - z0) * (y2 - y0));
      float ny = (float)((z1 - z0) * (x2 - x0) - (x1 - x0) * (z2 - z0));
      float nz = (float)((x1 - x0) * (y2 - y0) - (y1 - y0) * (x2 - x0));
      float nlen = (float)Math.sqrt((double)(nx * nx + ny * ny + nz * nz));
      if (nlen > 0.0F) {
         nx /= nlen;
         ny /= nlen;
         nz /= nlen;
      }

      this.vert(buffer, pose, normal, x0, y0, z0, cr, cg, cb, uvs[i0][0], uvs[i0][1], light, nx, ny, nz);
      this.vert(buffer, pose, normal, x1, y1, z1, cr, cg, cb, uvs[i1][0], uvs[i1][1], light, nx, ny, nz);
      this.vert(buffer, pose, normal, x2, y2, z2, cr, cg, cb, uvs[i2][0], uvs[i2][1], light, nx, ny, nz);
      this.vert(buffer, pose, normal, x3, y3, z3, cr, cg, cb, uvs[i3][0], uvs[i3][1], light, nx, ny, nz);
   }

   private void vert(VertexConsumer buffer, Matrix4f pose, Matrix3f normal, double x, double y, double z, float cr, float cg, float cb, double u, double v, int light, float nx, float ny, float nz) {
      buffer.vertex(pose, (float)x, (float)y, (float)z).color(cr, cg, cb, 1.0F).uv((float)u, (float)v).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(normal, nx, ny, nz).endVertex();
   }
}
