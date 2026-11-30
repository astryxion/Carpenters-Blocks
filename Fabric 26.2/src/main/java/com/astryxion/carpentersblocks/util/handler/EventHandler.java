package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.api.ICarpentersChisel;
import com.astryxion.carpentersblocks.api.ICarpentersHammer;
import com.astryxion.carpentersblocks.block.BlockCoverable;
import com.astryxion.carpentersblocks.client.renderer.TESRBase;
import com.astryxion.carpentersblocks.network.PacketActivateBlock;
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
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;

public class EventHandler {
   public static int eventFace = 1;
   public static float hitX = 0.5F;
   public static float hitY = 0.5F;
   public static float hitZ = 0.5F;


   public static final int STAGE_AFTER_CUTOUT_BLOCKS = 0;
   public static final int STAGE_AFTER_PARTICLES = 1;

   public enum Result {
      DEFAULT,
      ALLOW,
      DENY;
   }

   public static class BreakCtx {
      private final Player player;
      private final BlockState state;
      private boolean canceled;

      public BreakCtx(Player player, BlockState state) {
         this.player = player;
         this.state = state;
      }

      public Player getPlayer() {
         return this.player;
      }

      public BlockState getState() {
         return this.state;
      }

      public void setCanceled(boolean canceled) {
         this.canceled = canceled;
      }
   }

   public static class InteractCtx {
      private final Player player;
      private final Level level;
      private final BlockPos pos;
      private final Direction face;
      private final InteractionHand hand;
      private boolean canceled;
      private Result useBlock = Result.DEFAULT;
      private Result useItem = Result.DEFAULT;

      public InteractCtx(Player player, Level level, BlockPos pos, Direction face, InteractionHand hand) {
         this.player = player;
         this.level = level;
         this.pos = pos;
         this.face = face;
         this.hand = hand;
      }

      public Player getEntity() {
         return this.player;
      }

      public Level getLevel() {
         return this.level;
      }

      public BlockPos getPos() {
         return this.pos;
      }

      public Direction getFace() {
         return this.face;
      }

      public InteractionHand getHand() {
         return this.hand;
      }

      public void setCanceled(boolean canceled) {
         this.canceled = canceled;
      }

      public void setUseBlock(Result result) {
         this.useBlock = result;
      }

      public void setUseItem(Result result) {
         this.useItem = result;
      }
   }

   public static class MouseScrollCtx {
      private final double scrollDelta;
      private boolean canceled;

      public MouseScrollCtx(double scrollDelta) {
         this.scrollDelta = scrollDelta;
      }

      public double getScrollDelta() {
         return this.scrollDelta;
      }

      public void setCanceled(boolean canceled) {
         this.canceled = canceled;
      }
   }

   public static class LivingTickCtx {
      private final LivingEntity entity;

      public LivingTickCtx(LivingEntity entity) {
         this.entity = entity;
      }

      public LivingEntity getEntity() {
         return this.entity;
      }
   }

   public static class ScreenOpenCtx {
      private final Screen screen;

      public ScreenOpenCtx(Screen screen) {
         this.screen = screen;
      }

      public Screen getScreen() {
         return this.screen;
      }
   }

   public static class RenderLevelCtx {
      private final int stage;
      private final Camera camera;
      private final PoseStack poseStack;
      private final float partialTick;
      private final Frustum frustum;

      public RenderLevelCtx(int stage, Camera camera, PoseStack poseStack, float partialTick, Frustum frustum) {
         this.stage = stage;
         this.camera = camera;
         this.poseStack = poseStack;
         this.partialTick = partialTick;
         this.frustum = frustum;
      }

      public int getStage() {
         return this.stage;
      }

      public Camera getCamera() {
         return this.camera;
      }

      public PoseStack getPoseStack() {
         return this.poseStack;
      }

      public float getPartialTick() {
         return this.partialTick;
      }

      public Frustum getFrustum() {
         return this.frustum;
      }
   }

   public static class HighlightCtx {
      private final BlockHitResult target;
      private final PoseStack poseStack;
      private final SubmitNodeCollector collector;
      private final Camera camera;
      private boolean canceled;

      public HighlightCtx(BlockHitResult target, PoseStack poseStack, SubmitNodeCollector collector, Camera camera) {
         this.target = target;
         this.poseStack = poseStack;
         this.collector = collector;
         this.camera = camera;
      }

      public BlockHitResult getTarget() {
         return this.target;
      }

      public PoseStack getPoseStack() {
         return this.poseStack;
      }

      public SubmitNodeCollector getSubmitNodeCollector() {
         return this.collector;
      }

      public Camera getCamera() {
         return this.camera;
      }

      public void setCanceled(boolean canceled) {
         this.canceled = canceled;
      }
   }

   public static void register() {
      EventHandler handler = new EventHandler();
      PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
         BreakCtx ctx = new BreakCtx(player, state);
         handler.onBlockBreakEvent(ctx);
         return !ctx.canceled;
      });
      AttackBlockCallback.EVENT.register((player, world, hand, pos, direction) -> {
         InteractCtx ctx = new InteractCtx(player, world, pos, direction, hand);
         handler.onLeftClickBlock(ctx);
         return ctx.canceled ? InteractionResult.FAIL : InteractionResult.PASS;
      });
      UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
         InteractCtx ctx = new InteractCtx(player, world, hit.getBlockPos(), hit.getDirection(), hand);
         handler.onRightClickBlock(ctx);
         if (ctx.canceled) {
            return InteractionResult.FAIL;
         }
         if (ctx.useBlock == Result.ALLOW) {
            return InteractionResult.PASS;
         }
         if (ctx.useBlock == Result.DENY) {
            return InteractionResult.PASS;
         }
         return InteractionResult.PASS;
      });
      ServerTickEvents.END_LEVEL_TICK.register((world) -> {
         for(Player player : world.players()) {
            handler.onLivingUpdateEvent(new LivingTickCtx(player));
         }
      });
      if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
         registerClient(handler);
      }
   }

   @Environment(EnvType.CLIENT)
   private static void registerClient(EventHandler handler) {
      ClientTickEvents.END_CLIENT_TICK.register((client) -> {
         handler.onGuiOpenEvent(new ScreenOpenCtx(client.gui.screen()));
         if (client.level != null) {
            for(net.minecraft.world.entity.Entity entity : client.level.entitiesForRendering()) {
               if (entity instanceof LivingEntity) {
                  handler.onLivingUpdateEvent(new LivingTickCtx((LivingEntity)entity));
               }
            }
         }
         if (client.mouseHandler != null) {
            try {
               java.lang.reflect.Field field = client.mouseHandler.getClass().getDeclaredField("accumulatedScroll");
               field.setAccessible(true);
               double delta = field.getDouble(client.mouseHandler);
               if (delta != 0.0D) {
                  MouseScrollCtx ctx = new MouseScrollCtx(delta);
                  handler.onMouseEvent(ctx);
                  if (ctx.canceled) {
                     field.setDouble(client.mouseHandler, 0.0D);
                  }
               }
            } catch (Exception var6) {
            }
         }
      });
      LevelRenderEvents.AFTER_SOLID_FEATURES.register((context) -> {
         handler.onRenderLevelStage(new RenderLevelCtx(STAGE_AFTER_CUTOUT_BLOCKS, Minecraft.getInstance().gameRenderer.mainCamera(), context.poseStack(), Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false), (Frustum)null));
      });
      LevelRenderEvents.AFTER_TRANSLUCENT_FEATURES.register((context) -> {
         handler.onRenderLevelStage(new RenderLevelCtx(STAGE_AFTER_PARTICLES, Minecraft.getInstance().gameRenderer.mainCamera(), context.poseStack(), Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false), (Frustum)null));
      });
      LevelRenderEvents.BEFORE_BLOCK_OUTLINE.register((context, outline) -> {
         if (Minecraft.getInstance().hitResult instanceof BlockHitResult hit) {
            HighlightCtx ctx = new HighlightCtx(hit, context.poseStack(), context.submitNodeCollector(), Minecraft.getInstance().gameRenderer.mainCamera());
            handler.onRenderBlockHighlight(ctx);
            return !ctx.canceled;
         }
         return true;
      });
   }


   @Environment(EnvType.CLIENT)
   public void onGuiOpenEvent(ScreenOpenCtx event) {
      if (event.getScreen() == null && ShadersHandler.enableShadersModCoreIntegration) {
         ShadersHandler.update();
      }

   }

   public void onBlockBreakEvent(BreakCtx event) {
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

   public void onLeftClickBlock(InteractCtx event) {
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
                  event.setCanceled(true);
                  event.setUseBlock(Result.DENY);
                  event.setUseItem(Result.DENY);
                  if (world.isClientSide()) {
                     PacketHandler.sendToServer(new PacketActivateBlock(pos, event.getFace() != null ? event.getFace() : Direction.UP));
                  } else {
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

   private boolean redirectLeftClickToTile(InteractCtx event, Player entityPlayer, Level world) {
      com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile hitTile = this.findLookedAtTile(entityPlayer, world);
      if (hitTile != null) {
         event.setCanceled(true);
         event.setUseBlock(Result.DENY);
         event.setUseItem(Result.DENY);
         if (!world.isClientSide()) {
            hitTile.hurt(entityPlayer.damageSources().playerAttack(entityPlayer), 1.0F);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean redirectRightClickToTile(InteractCtx event, Player entityPlayer, Level world) {
      com.astryxion.carpentersblocks.entity.item.EntityCarpentersTile hitTile = this.findLookedAtTile(entityPlayer, world);
      if (hitTile != null) {
         event.setCanceled(true);
         event.setUseBlock(Result.DENY);
         event.setUseItem(Result.DENY);
         if (!world.isClientSide()) {
            hitTile.interact(entityPlayer, InteractionHand.MAIN_HAND);
         }

         return true;
      } else {
         return false;
      }
   }

   public void onRightClickBlock(InteractCtx event) {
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
                  event.setUseBlock(Result.ALLOW);
               }

               if (!entityPlayer.isShiftKeyDown() && !held.isEmpty() && held.getItem() instanceof BlockItem) {
                  Block heldBlock = ((BlockItem)held.getItem()).getBlock();
                  boolean stackingLadder = heldBlock instanceof com.astryxion.carpentersblocks.block.BlockCarpentersLadder;
                  boolean carpenterItem = heldBlock instanceof BlockCoverable && !(heldBlock instanceof com.astryxion.carpentersblocks.block.BlockCarpentersTorch) && !stackingLadder;
                  if (stackingLadder) {
                     event.setUseBlock(Result.DENY);
                     event.setUseItem(Result.ALLOW);
                  } else if (carpenterItem) {
                     if (state.getBlock() instanceof BlockCoverable && ((BlockCoverable)state.getBlock()).allowsActivationWhileHoldingCarpenterItem()) {
                        event.setUseBlock(Result.ALLOW);
                        event.setUseItem(Result.DENY);
                     } else {
                        event.setUseBlock(Result.DENY);
                        event.setUseItem(Result.ALLOW);
                     }
                  } else if (BlockProperties.isCover(held)) {
                     event.setUseBlock(Result.ALLOW);
                     event.setUseItem(Result.DENY);
                  }
               }
            }

            if (this.redirectRightClickToTile(event, entityPlayer, world)) {
               return;
            }

         }
      }
   }

   @Environment(EnvType.CLIENT)
   public void onMouseEvent(MouseScrollCtx event) {
      if (event.getScrollDelta() != 0) {
         Player entityPlayer = Minecraft.getInstance().player;
         if (entityPlayer != null && entityPlayer.isShiftKeyDown()) {
            ItemStack itemStack = entityPlayer.getMainHandItem();
            if (!itemStack.isEmpty() && itemStack.getItem() instanceof BlockItem && ((BlockItem)itemStack.getItem()).getBlock() == BlockRegistry.blockCarpentersSlope) {
               PacketHandler.sendToServer(new PacketSlopeSelect(entityPlayer.getInventory().getSelectedSlot(), event.getScrollDelta() > 0));
               event.setCanceled(true);
            }
         }
      }

   }

   public void onLivingUpdateEvent(LivingTickCtx event) {
      LivingEntity entity = event.getEntity();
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

   @Environment(EnvType.CLIENT)
   public void onPlaySoundEvent(Object event) {
   }

   @Environment(EnvType.CLIENT)
   public void onRenderLevelStage(RenderLevelCtx event) {
      int stage = event.getStage();
      if (stage != STAGE_AFTER_CUTOUT_BLOCKS && stage != STAGE_AFTER_PARTICLES) {
         return;
      }

      Minecraft mc = Minecraft.getInstance();
      Level world = mc.level;
      if (world == null || mc.gameRenderer == null) {
         return;
      }

      net.minecraft.world.phys.Vec3 cam = event.getCamera().position();
      int range = mc.options.getEffectiveRenderDistance();
      BlockPos camBlock = BlockPos.containing(cam);
      int minCx = (camBlock.getX() >> 4) - range;
      int maxCx = (camBlock.getX() >> 4) + range;
      int minCz = (camBlock.getZ() >> 4) - range;
      int maxCz = (camBlock.getZ() >> 4) + range;
      PoseStack pose = event.getPoseStack();
      if (pose == null) {
         return;
      }
      float partialTicks = event.getPartialTick();

      for(int cx = minCx; cx <= maxCx; ++cx) {
         for(int cz = minCz; cz <= maxCz; ++cz) {
            if (world.hasChunk(cx, cz)) {
               ChunkAccess access = world.getChunk(cx, cz, ChunkStatus.FULL, false);
               if (access instanceof LevelChunk) {
                  for(BlockEntity be : ((LevelChunk)access).getBlockEntities().values()) {
                     if (be instanceof TEBase) {
                        TEBase te = (TEBase)be;
                        BlockPos pos = te.getBlockPos();
                        if (event.getFrustum() == null || event.getFrustum().isVisible(new AABB(pos))) {
                           boolean translucent = TESRBase.isTranslucentCover(te);
                           if (stage == STAGE_AFTER_CUTOUT_BLOCKS && translucent) {
                              continue;
                           }
                           if (stage == STAGE_AFTER_PARTICLES && !translucent) {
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

   @Environment(EnvType.CLIENT)
   public void onRenderBlockHighlight(HighlightCtx event) {
      Level world = Minecraft.getInstance().level;
      if (world == null) {
         return;
      }

      BlockPos pos = event.getTarget().getBlockPos();
      BlockState state = world.getBlockState(pos);
      if (!(state.getBlock() instanceof BlockCarpentersSlope)) {
         return;
      }

      TEBase te = BlockProperties.getBlockEntity(state.getBlock(), world, pos);
      if (te == null) {
         return;
      }

      Slope slope = Slope.getSlope(te);
      PoseStack pose = event.getPoseStack();
      net.minecraft.world.phys.Vec3 cam = event.getCamera().position();
      event.getSubmitNodeCollector().submitCustomGeometry(pose, RenderTypes.lines(), (entry, builder) -> {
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
      event.setCanceled(true);
   }

   @Environment(EnvType.CLIENT)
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

   @Environment(EnvType.CLIENT)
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

   @Environment(EnvType.CLIENT)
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

   @Environment(EnvType.CLIENT)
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

   @Environment(EnvType.CLIENT)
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

   @Environment(EnvType.CLIENT)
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

   @Environment(EnvType.CLIENT)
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
