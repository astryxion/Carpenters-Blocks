package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.api.ICarpentersChisel;
import com.astryxion.carpentersblocks.api.ICarpentersHammer;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.client.renderer.TESRBase;
import com.astryxion.carpentersblocks.network.PacketHandler;
import com.astryxion.carpentersblocks.network.PacketSlopeSelect;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import com.astryxion.carpentersblocks.block.BlockCarpentersSlope;
import com.astryxion.carpentersblocks.data.Slope;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.event.entity.player.CanContinueSleepingEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.minecraft.util.TriState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

public class EventHandler {
   public static int eventFace = 1;
   public static float hitX = 0.5F;
   public static float hitY = 0.5F;
   public static float hitZ = 0.5F;

   @SubscribeEvent
      public void onGuiOpenEvent(ScreenEvent.Opening event) {
      if (event.getScreen() == null && ShadersHandler.enableShadersModCoreIntegration) {
         ShadersHandler.update();
      }

   }

   @SubscribeEvent
   public void onBlockBreakEvent(net.neoforged.neoforge.event.level.block.BreakBlockEvent event) {
      Player entityPlayer = event.getPlayer();
      if (entityPlayer != null) {
         ItemStack itemStack = entityPlayer.getMainHandItem();
         if (!itemStack.isEmpty()) {
            if (event.getState().getBlock() instanceof BlockCoverable && entityPlayer.getAbilities().instabuild && (itemStack.getItem() instanceof ICarpentersHammer || itemStack.getItem() instanceof ICarpentersChisel)) {
               event.setCanceled(true);
            }

         }
      }
   }

   @SubscribeEvent
   public void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
      if (event.getHand() == InteractionHand.MAIN_HAND) {
         Player entityPlayer = event.getEntity();
         Level world = event.getLevel();
         BlockPos pos = event.getPos();
         if (entityPlayer != null && world != null && pos != null) {
            BlockState state = world.getBlockState(pos);
            if (state.getBlock() instanceof BlockCoverable) {
               if (event.getFace() != null) {
                  eventFace = event.getFace().get3DDataValue();
               }

               net.minecraft.world.phys.HitResult ray = entityPlayer.pick(entityPlayer.getAbilities().instabuild ? (double)5.0F : (double)4.5F, 1.0F, false);
               if (ray instanceof net.minecraft.world.phys.BlockHitResult) {
                  net.minecraft.world.phys.Vec3 loc = ray.getLocation();
                  hitX = (float)(loc.x - (double)pos.getX());
                  hitY = (float)(loc.y - (double)pos.getY());
                  hitZ = (float)(loc.z - (double)pos.getZ());
               }

               ItemStack itemStack = entityPlayer.getMainHandItem();
               boolean toolEquipped = !itemStack.isEmpty() && (itemStack.getItem() instanceof ICarpentersHammer || itemStack.getItem() instanceof ICarpentersChisel);
               if (toolEquipped) {
                  if (!world.isClientSide()) {
                     event.setCanceled(true);
                     event.setUseBlock(TriState.FALSE);
                     event.setUseItem(TriState.FALSE);
                     ((BlockCoverable)state.getBlock()).attack(state, world, pos, entityPlayer);
                  }
               }
            }

            if (this.redirectLeftClickToTile(event, entityPlayer, world)) {
               return;
            }

         }
      }
   }

   private com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile findLookedAtTile(Player entityPlayer, Level world) {
      net.minecraft.world.phys.Vec3 start = entityPlayer.getEyePosition(1.0F);
      net.minecraft.world.phys.Vec3 look = entityPlayer.getViewVector(1.0F);
      double reach = entityPlayer.getAbilities().instabuild ? (double)5.0F : (double)4.5F;
      net.minecraft.world.phys.Vec3 end = start.add(look.scale(reach));
      net.minecraft.world.phys.AABB search = entityPlayer.getBoundingBox().expandTowards(look.scale(reach)).inflate((double)1.0F);
      com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile hitTile = null;
      double hitDist = reach * reach;
      net.minecraft.world.phys.HitResult blockRay = entityPlayer.pick(reach, 1.0F, false);
      if (blockRay != null && blockRay.getType() != net.minecraft.world.phys.HitResult.Type.MISS) {
         hitDist = start.distanceToSqr(blockRay.getLocation());
      }

      for(com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile tile : world.getEntitiesOfClass(com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile.class, search)) {
         java.util.Optional<net.minecraft.world.phys.Vec3> clip = tile.getBoundingBox().clip(start, end);
         if (clip.isPresent()) {
            double dist = start.distanceToSqr((net.minecraft.world.phys.Vec3)clip.get());
            if (dist <= hitDist) {
               hitDist = dist;
               hitTile = tile;
            }
         }
      }

      return hitTile;
   }

   private boolean redirectLeftClickToTile(PlayerInteractEvent.LeftClickBlock event, Player entityPlayer, Level world) {
      com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile hitTile = this.findLookedAtTile(entityPlayer, world);
      if (hitTile != null) {
         event.setCanceled(true);
         event.setUseBlock(TriState.FALSE);
         event.setUseItem(TriState.FALSE);
         if (!world.isClientSide()) {
            hitTile.hurt(entityPlayer.damageSources().playerAttack(entityPlayer), 1.0F);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean redirectRightClickToTile(PlayerInteractEvent.RightClickBlock event, Player entityPlayer, Level world) {
      com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile hitTile = this.findLookedAtTile(entityPlayer, world);
      if (hitTile != null) {
         event.setCanceled(true);
         event.setUseBlock(TriState.FALSE);
         event.setUseItem(TriState.FALSE);
         if (!world.isClientSide()) {
            hitTile.interact(entityPlayer, InteractionHand.MAIN_HAND);
         }

         return true;
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
      if (event.getHand() == InteractionHand.MAIN_HAND) {
         Player entityPlayer = event.getEntity();
         Level world = event.getLevel();
         BlockPos pos = event.getPos();
         if (entityPlayer != null && world != null && pos != null) {
            BlockState state = world.getBlockState(pos);
            if (state.getBlock() instanceof BlockCoverable) {
               if (event.getFace() != null) {
                  eventFace = event.getFace().get3DDataValue();
               }

               net.minecraft.world.phys.HitResult ray = entityPlayer.pick(entityPlayer.getAbilities().instabuild ? (double)5.0F : (double)4.5F, 1.0F, false);
               if (ray instanceof net.minecraft.world.phys.BlockHitResult) {
                  net.minecraft.world.phys.Vec3 loc = ray.getLocation();
                  hitX = (float)(loc.x - (double)pos.getX());
                  hitY = (float)(loc.y - (double)pos.getY());
                  hitZ = (float)(loc.z - (double)pos.getZ());
               }

               ItemStack held = entityPlayer.getMainHandItem();
               if (!held.isEmpty() && (held.getItem() instanceof ICarpentersHammer || held.getItem() instanceof ICarpentersChisel || BlockProperties.isDye(held, false) || BlockProperties.isOverlay(held) || BlockProperties.isIlluminator(held))) {
                  event.setUseBlock(TriState.TRUE);
               }

               if (!entityPlayer.isShiftKeyDown() && !held.isEmpty() && held.getItem() instanceof BlockItem) {
                  Block heldBlock = ((BlockItem)held.getItem()).getBlock();
                  boolean stackingLadder = heldBlock instanceof com.astryxion.carpentersblocks.block.BlockCarpentersLadder;
                  boolean carpenterItem = heldBlock instanceof BlockCoverable && !(heldBlock instanceof com.astryxion.carpentersblocks.block.BlockCarpentersTorch) && !stackingLadder;
                  if (stackingLadder) {
                     event.setUseBlock(TriState.FALSE);
                     event.setUseItem(TriState.TRUE);
                  } else if (carpenterItem) {
                     if (state.getBlock() instanceof BlockCoverable && ((BlockCoverable)state.getBlock()).allowsActivationWhileHoldingCarpenterItem()) {
                        event.setUseBlock(TriState.TRUE);
                        event.setUseItem(TriState.FALSE);
                     } else {
                        event.setUseBlock(TriState.FALSE);
                        event.setUseItem(TriState.TRUE);
                     }
                  } else if (BlockProperties.isCover(held)) {
                     event.setUseBlock(TriState.TRUE);
                     event.setUseItem(TriState.FALSE);
                  }
               }
            }

            if (this.redirectRightClickToTile(event, entityPlayer, world)) {
               return;
            }

         }
      }
   }

      @SubscribeEvent
   public void onMouseEvent(InputEvent.MouseScrollingEvent event) {
      if (event.getScrollDeltaY() != 0) {
         Player entityPlayer = Minecraft.getInstance().player;
         if (entityPlayer != null && entityPlayer.isShiftKeyDown()) {
            ItemStack itemStack = entityPlayer.getMainHandItem();
            if (!itemStack.isEmpty() && itemStack.getItem() instanceof BlockItem && ((BlockItem)itemStack.getItem()).getBlock() == BlockRegistry.blockCarpentersSlope) {
               PacketHandler.sendToServer(new PacketSlopeSelect(entityPlayer.getInventory().getSelectedSlot(), event.getScrollDeltaY() > 0));
               event.setCanceled(true);
            }
         }
      }

   }

   @SubscribeEvent
   public void onCanContinueSleeping(CanContinueSleepingEvent event) {
      event.getEntity().getSleepingPos().ifPresent((pos) -> {
         if (event.getEntity().level().getBlockState(pos).getBlock() instanceof com.astryxion.carpentersblocks.block.BlockCarpentersBed) {
            event.setContinueSleeping(true);
         }
      });
   }

   @SubscribeEvent
   public void onLivingUpdateEvent(EntityTickEvent.Post event) {
      if (!(event.getEntity() instanceof LivingEntity entity)) {
         return;
      }
      if (entity instanceof Player) {
         Player player = (Player)entity;
         if (player.isSleeping()) {
            player.getSleepingPos().ifPresent((pos) -> {
               if (player.level().getBlockState(pos).getBlock() instanceof com.astryxion.carpentersblocks.block.BlockCarpentersBed) {
                  player.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 0.5D, (double)pos.getZ() + 0.5D);
               }
            });
         }
      }

      if (entity != null && entity.level().isClientSide() && entity.isSprinting() && !entity.isInWater() && entity.onGround()) {
         BlockPos pos = net.minecraft.core.BlockPos.containing(entity.getX(), entity.getY() - 0.2, entity.getZ());
         BlockEntity te = entity.level().getBlockEntity(pos);
         if (te instanceof TEBase) {
         }

      }
   }

      @SubscribeEvent
   public void onPlaySoundEvent(PlaySoundEvent event) {
   }

      @SubscribeEvent
   public void onRenderLevelAfterOpaqueBlocks(RenderLevelStageEvent.AfterOpaqueBlocks event) {
      this.renderCarpenterTesrs(event, false);
   }

      @SubscribeEvent
   public void onRenderLevelAfterTranslucentParticles(RenderLevelStageEvent.AfterTranslucentParticles event) {
      this.renderCarpenterTesrs(event, true);
   }

      private void renderCarpenterTesrs(RenderLevelStageEvent event, boolean translucentPass) {
      Minecraft mc = Minecraft.getInstance();
      Level world = mc.level;
      if (world == null || mc.gameRenderer == null) {
         return;
      }

      net.minecraft.world.phys.Vec3 cam = event.getLevelRenderState().cameraRenderState.pos;
      int range = mc.options.getEffectiveRenderDistance();
      BlockPos camBlock = BlockPos.containing(cam);
      int minCx = (camBlock.getX() >> 4) - range;
      int maxCx = (camBlock.getX() >> 4) + range;
      int minCz = (camBlock.getZ() >> 4) - range;
      int maxCz = (camBlock.getZ() >> 4) + range;
      PoseStack pose = event.getPoseStack();
      float partialTicks = mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
      net.minecraft.client.renderer.culling.Frustum frustum = event.getLevelRenderState().cameraRenderState.cullFrustum;

      for(int cx = minCx; cx <= maxCx; ++cx) {
         for(int cz = minCz; cz <= maxCz; ++cz) {
            if (world.hasChunk(cx, cz)) {
               ChunkAccess access = world.getChunk(cx, cz, ChunkStatus.FULL, false);
               if (access instanceof LevelChunk) {
                  for(BlockEntity be : ((LevelChunk)access).getBlockEntities().values()) {
                     if (be instanceof TEBase) {
                        TEBase te = (TEBase)be;
                        BlockPos pos = te.getBlockPos();
                        if (frustum == null || frustum.isVisible(new AABB(pos))) {
                           boolean translucent = TESRBase.isTranslucentCover(te);
                           if (!translucentPass && translucent) {
                              continue;
                           }
                           if (translucentPass && !translucent) {
                              continue;
                           }


                        }
                     }
                  }
               }
            }
         }
      }
   }

      @SubscribeEvent
   public void onRenderBlockHighlight(ExtractBlockOutlineRenderStateEvent event) {
      Level world = event.getLevel();
      if (world == null) {
         return;
      }

      BlockPos pos = event.getBlockPos();
      BlockState state = event.getBlockState();
      if (!(state.getBlock() instanceof BlockCarpentersSlope)) {
         return;
      }

      TEBase te = BlockProperties.getBlockEntity(state.getBlock(), world, pos);
      if (te == null) {
         return;
      }

      Slope slope = Slope.getSlope(te);
      net.minecraft.world.phys.Vec3 cam = event.getCamera().position();
      event.addCustomRenderer((renderState, collector, pose, levelRenderState) -> {
         collector.submitCustomGeometry(pose, RenderTypes.lines(), (entry, builder) -> {
         pose.pushPose();
         pose.translate((double)pos.getX() - cam.x, (double)pos.getY() - cam.y, (double)pos.getZ() - cam.z);
         pose.translate(0.5D, 0.5D, 0.5D);
         if (slope.getPrimaryType() != Slope.Type.PRISM) {
            pose.mulPose(Axis.YN.rotationDegrees(outlineYaw(slope).toYRot()));
         }

         if (!slope.isPositive && slope.type != Slope.Type.WEDGE_SIDE) {
            pose.mulPose(Axis.ZP.rotationDegrees(180.0F));
            if (slope.type == Slope.Type.WEDGE_INT || slope.type == Slope.Type.WEDGE_EXT || slope.type == Slope.Type.OBLIQUE_INT || slope.type == Slope.Type.OBLIQUE_EXT) {
               pose.mulPose(Axis.YN.rotationDegrees(90.0F));
            }
         }

         pose.translate(-0.5D, -0.5D, -0.5D);
         if (slope.type == Slope.Type.WEDGE_SIDE) {
            drawHorizontalSlopeOutline(builder, pose);
         } else if (slope.type == Slope.Type.WEDGE_INT || slope.type == Slope.Type.OBLIQUE_INT) {
            drawInnerSlopeOutline(builder, pose);
         } else if (slope.type == Slope.Type.WEDGE_EXT || slope.type == Slope.Type.OBLIQUE_EXT) {
            drawOuterSlopeOutline(builder, pose);
         } else if (slope.getPrimaryType() == Slope.Type.PRISM) {
            drawPrismOutline(builder, pose);
         } else {
            drawWedgeOutline(builder, pose);
         }

         pose.popPose();
         });
         return true;
      });
   }

      private static Direction outlineYaw(Slope slope) {
      for(Direction facing : Direction.Plane.HORIZONTAL) {
         if (slope.isFaceFull(facing) && slope.isFaceFull(facing.getCounterClockWise())) {
            return facing;
         }
      }

      for(Direction facing : Direction.Plane.HORIZONTAL) {
         if (slope.getFace(facing) == Slope.Face.WEDGE && slope.getFace(facing.getCounterClockWise()) == Slope.Face.WEDGE) {
            return facing;
         }
      }

      for(Direction facing : Direction.Plane.HORIZONTAL) {
         if (slope.isFaceFull(facing)) {
            return facing;
         }
      }

      return Direction.NORTH;
   }

      private static void outlineLine(VertexConsumer builder, PoseStack pose, double x1, double y1, double z1, double x2, double y2, double z2) {
      PoseStack.Pose last = pose.last();
      float nx = (float)(x2 - x1);
      float ny = (float)(y2 - y1);
      float nz = (float)(z2 - z1);
      float len = net.minecraft.util.Mth.sqrt(nx * nx + ny * ny + nz * nz);
      if (len > 1.0E-6F) {
         nx /= len;
         ny /= len;
         nz /= len;
      }

      builder.addVertex(last.pose(), (float)x1, (float)y1, (float)z1).setColor(0.0F, 0.0F, 0.0F, 0.4F).setNormal(last, nx, ny, nz).setLineWidth(2.0F);
      builder.addVertex(last.pose(), (float)x2, (float)y2, (float)z2).setColor(0.0F, 0.0F, 0.0F, 0.4F).setNormal(last, nx, ny, nz).setLineWidth(2.0F);
   }

      private static void drawWedgeOutline(VertexConsumer builder, PoseStack pose) {
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
   }

      private static void drawHorizontalSlopeOutline(VertexConsumer builder, PoseStack pose) {
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 1.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 1.0D, 0.0D, 0.0D, 1.0D, 1.0D);
   }

      private static void drawInnerSlopeOutline(VertexConsumer builder, PoseStack pose) {
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 1.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
   }

      private static void drawOuterSlopeOutline(VertexConsumer builder, PoseStack pose) {
      outlineLine(builder, pose, 1.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D);
   }

      private static void drawPrismOutline(VertexConsumer builder, PoseStack pose) {
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 1.0D, 0.0D, 1.0D, 0.0D, 0.0D, 1.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D);
      outlineLine(builder, pose, 0.0D, 0.0D, 0.0D, 0.5D, 0.5D, 0.5D);
      outlineLine(builder, pose, 1.0D, 0.0D, 0.0D, 0.5D, 0.5D, 0.5D);
      outlineLine(builder, pose, 1.0D, 0.0D, 1.0D, 0.5D, 0.5D, 0.5D);
      outlineLine(builder, pose, 0.0D, 0.0D, 1.0D, 0.5D, 0.5D, 0.5D);
   }
}
