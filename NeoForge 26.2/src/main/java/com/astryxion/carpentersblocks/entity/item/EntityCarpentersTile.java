package com.astryxion.carpentersblocks.entity.item;

import com.astryxion.carpentersblocks.api.ICarpentersHammer;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.DesignHandler;
import com.astryxion.carpentersblocks.util.handler.DyeHandler;
import com.astryxion.carpentersblocks.util.protection.PlayerPermissions;
import com.astryxion.carpentersblocks.util.registry.ItemRegistry;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.Level;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;

public class EntityCarpentersTile extends EntityBase implements IEntityWithComplexSpawn {
   private int ticks;
   private boolean boundsSet = false;
   private static final EntityDataAccessor<Integer> DIRECTION;
   private static final EntityDataAccessor<String> DYE;
   private static final EntityDataAccessor<String> DESIGN;
   private static final EntityDataAccessor<Integer> ROTATION;
   private static final String TAG_DESIGN = "tile";
   private static final String TAG_DIRECTION = "dir";
   private static final String TAG_DYE = "dye";
   private static final String TAG_ROTATION = "rot";
   private static final double depth = (double)0.0625F;
   private static final double[][] bounds;

   public EntityCarpentersTile(net.minecraft.world.entity.EntityType<? extends EntityCarpentersTile> type, Level world) {
      super(type, world);
      this.noPhysics = true;
      this.refreshDimensions();
      this.boundsSet = true;
   }

   public EntityCarpentersTile(Level world) {
      this(com.astryxion.carpentersblocks.CarpentersBlocks.ENTITY_TILE, world);
   }

   public EntityCarpentersTile(Player entityPlayer, Level world, int x, int y, int z, Direction dir, Direction offset_side, boolean ignoreNeighbors) {
      super(com.astryxion.carpentersblocks.CarpentersBlocks.ENTITY_TILE, world, entityPlayer);
      this.setPos((double)x, (double)y, (double)z);
      this.boundsSet = true;
      this.setDirection(dir);
      this.setBoundingBox();
      if (!ignoreNeighbors) {
         AABB queryBB;
         if (offset_side != null) {
            queryBB = new AABB((double)(x + offset_side.getStepX()), (double)(y + offset_side.getStepY()), (double)(z + offset_side.getStepZ()), (double)(x + offset_side.getStepX()) + (double)1.0F, (double)(y + offset_side.getStepY()) + (double)1.0F, (double)(z + offset_side.getStepZ()) + (double)1.0F);
         } else {
            queryBB = new AABB((double)x - (double)1.0F, (double)y - (double)1.0F, (double)z - (double)1.0F, (double)x + (double)2.0F, (double)y + (double)2.0F, (double)z + (double)2.0F);
         }

         for(EntityCarpentersTile tile : world.getEntitiesOfClass(EntityCarpentersTile.class, queryBB)) {
            if (tile != this && tile.getDirection() == this.getDirection()) {
               if (!tile.getDye().equals(this.getDefaultDye())) {
                  this.setDye(tile.getDye());
               }

               if (tile.getRotation() != 0) {
                  this.setRotation(tile.getRotation());
               }

               if (tile.hasDesign()) {
                  this.setDesign(tile.getDesign());
               }
               break;
            }
         }
      }

   }

   public String getDefaultDye() {
      return "dyeWhite";
   }

   public void playTileSound() {
      this.level().playSound((Player)null, this.getX() + (double)0.5F, this.getY() + (double)0.5F, this.getZ() + (double)0.5F, SoundEvents.STONE_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
   }

   public void playDyeSound() {
      this.level().playSound((Player)null, this.getX() + (double)0.5F, this.getY() + (double)0.5F, this.getZ() + (double)0.5F, SoundEvents.SAND_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
   }

   public double[] getBounds() {
      if (this.entityData == null) {
         return bounds[0];
      } else {
         int idx = 0;

         try {
            idx = (Integer)this.entityData.get(DIRECTION);
         } catch (Exception var3) {
         }

         if (idx < 0 || idx >= bounds.length) {
            idx = 0;
         }

         return bounds[idx];
      }
   }

   public void setBoundingBox() {
      this.setBoundingBox(this.computeBoundingBox());
   }

   protected AABB computeBoundingBox() {
      double[] b = this.getBounds();
      return new AABB(this.getX() + b[0], this.getY() + b[1], this.getZ() + b[2], this.getX() + b[3], this.getY() + b[4], this.getZ() + b[5]);
   }

   public void set(double x, double y, double z) {
      this.setPos(x, y, z);
      if (this.boundsSet) {
         this.setBoundingBox();
      }

   }

   public Direction getDirection() {
      int idx = 0;
      if (this.entityData != null) {
         try {
            idx = (Integer)this.entityData.get(DIRECTION);
         } catch (Exception var3) {
         }
      }

      return Direction.from3DDataValue(idx);
   }

   public void setDirection(Direction dir) {
      if (this.entityData != null) {
         this.entityData.set(DIRECTION, dir.get3DDataValue());
      }

      if (this.boundsSet) {
         this.setBoundingBox();
      }

   }

   public void setRotation(int rotation) {
      if (this.entityData != null) {
         this.entityData.set(ROTATION, rotation);
      }

   }

   public void rotate() {
      int rotation = this.getRotation();
      this.setRotation(rotation + 1 & 3);
   }

   public int getRotation() {
      if (this.entityData != null) {
         try {
            return (Integer)this.entityData.get(ROTATION);
         } catch (Exception var2) {
         }
      }

      return 0;
   }

   public void setDye(String dye) {
      if (this.entityData != null) {
         this.entityData.set(DYE, dye != null ? dye : "dyeWhite");
      }

   }

   public String getDye() {
      if (this.entityData != null) {
         try {
            return (String)this.entityData.get(DYE);
         } catch (Exception var2) {
         }
      }

      return "dyeWhite";
   }

   public boolean hasDesign() {
      return DesignHandler.listTile.contains(this.getDesign());
   }

   public void setDesign(String tile) {
      if (this.entityData != null) {
         this.entityData.set(DESIGN, tile != null ? tile : "");
      }

   }

   public String getDesign() {
      if (this.entityData != null) {
         try {
            return (String)this.entityData.get(DESIGN);
         } catch (Exception var2) {
         }
      }

      return "";
   }

   protected void defineSynchedData(SynchedEntityData.Builder builder) {
      super.defineSynchedData(builder);
      builder.define(DESIGN, "");
      builder.define(DYE, "dyeWhite");
      builder.define(DIRECTION, 0);
      builder.define(ROTATION, 0);
   }

   public void readAdditionalSaveData(ValueInput compound) {
      super.readAdditionalSaveData(compound);
      this.setDesign(compound.getStringOr("tile", ""));
      this.setDye(compound.getString("dye").orElse("dyeWhite"));
      this.setDirection(Direction.from3DDataValue(compound.getIntOr("dir", 0)));
      this.setRotation(compound.getIntOr("rot", 0));
      this.boundsSet = true;
      this.setBoundingBox();
   }

   public void addAdditionalSaveData(ValueOutput compound) {
      super.addAdditionalSaveData(compound);
      compound.putString("tile", this.getDesign());
      compound.putString("dye", this.getDye());
      compound.putInt("dir", this.getDirection().get3DDataValue());
      compound.putInt("rot", this.getRotation());
   }

   public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
      this.writeSpawnData((ByteBuf)buffer);
   }

   public void readSpawnData(RegistryFriendlyByteBuf buffer) {
      this.readSpawnData((ByteBuf)buffer);
   }

   public void writeSpawnData(ByteBuf buffer) {
      buffer.writeInt(this.getDirection().get3DDataValue());
      buffer.writeInt(this.getRotation());
      new net.minecraft.network.FriendlyByteBuf(buffer).writeUtf(this.getDye());
      new net.minecraft.network.FriendlyByteBuf(buffer).writeUtf(this.getDesign());
   }

   public void readSpawnData(ByteBuf buffer) {
      this.setDirection(Direction.from3DDataValue(buffer.readInt()));
      this.setRotation(buffer.readInt());
      this.setDye(new net.minecraft.network.FriendlyByteBuf(buffer).readUtf(32767));
      this.setDesign(new net.minecraft.network.FriendlyByteBuf(buffer).readUtf(32767));
      this.boundsSet = true;
      this.setBoundingBox();
   }

   public void tick() {
      this.setBoundingBox();
      this.boundsSet = true;

      if (!this.level().isClientSide() && ++this.ticks >= 20) {
         this.ticks = 0;
         if (!this.isRemoved() && !this.onValidSurface()) {
            this.discard();
            this.dropTileItem();
         }
      }

   }

   public ItemStack getPickedResult(HitResult target) {
      return new ItemStack(ItemRegistry.itemCarpentersTile);
   }

   public boolean onValidSurface() {
      Direction dir = this.getDirection();
      BlockPos surfacePos = new BlockPos(Mth.floor(this.getX()) - dir.getStepX(), Mth.floor(this.getY()) - dir.getStepY(), Mth.floor(this.getZ()) - dir.getStepZ());
      BlockState state = this.level().getBlockState(surfacePos);
      return state.isFaceSturdy(this.level(), surfacePos, dir) || state.isSolidRender();
   }

   public boolean hurtServer(ServerLevel level, DamageSource damageSource, float amount) {
      if (!this.isRemoved()) {
         Entity entity = damageSource.getEntity();
         boolean dropItem = false;
         if (entity instanceof Player && PlayerPermissions.hasElevatedPermission(this, (Player)entity, false)) {
            Player entityPlayer = (Player)entity;
            ItemStack itemStack = entityPlayer.getMainHandItem();
            if (!itemStack.isEmpty()) {
               if (itemStack.getItem() instanceof ICarpentersHammer) {
                  if (entityPlayer.isShiftKeyDown()) {
                     dropItem = true;
                  } else {
                     this.setDesign(DesignHandler.getNext("tile", this.getDesign()));
                  }
               } else {
                  dropItem = true;
               }
            } else {
               dropItem = true;
            }
         }

         this.playTileSound();
         if (dropItem) {
            this.discard();
            this.dropTileItem();
            return true;
         }
      }

      return false;
   }

   public net.minecraft.world.InteractionResult interact(Player entityPlayer, InteractionHand hand, net.minecraft.world.phys.Vec3 location) {
      return this.interact(entityPlayer, hand);
   }

   public net.minecraft.world.InteractionResult interact(Player entityPlayer, InteractionHand hand) {
      if (this.level().isClientSide()) {
         return net.minecraft.world.InteractionResult.SUCCESS;
      } else {
         if (PlayerPermissions.hasElevatedPermission(this, entityPlayer, false)) {
            ItemStack itemStack = entityPlayer.getItemInHand(hand);
            if (!itemStack.isEmpty()) {
               if (itemStack.getItem() instanceof ICarpentersHammer) {
                  if (entityPlayer.isShiftKeyDown()) {
                     this.rotate();
                  } else {
                     this.setDesign(DesignHandler.getPrev("tile", this.getDesign()));
                  }

                  this.playTileSound();
                  return net.minecraft.world.InteractionResult.SUCCESS;
               }

               if (BlockProperties.isDye(itemStack, true)) {
                  if (entityPlayer.isShiftKeyDown()) {
                     String dye = DyeHandler.getOreDictName(itemStack);
                     if (!this.getDye().equals(dye)) {
                        this.setDye(dye);
                        this.playDyeSound();
                     }
                  }

                  return net.minecraft.world.InteractionResult.SUCCESS;
               }
            }
         }

         return net.minecraft.world.InteractionResult.PASS;
      }
   }

   public void move(MoverType type, double x, double y, double z) {
      if (!this.level().isClientSide() && !this.isRemoved() && x * x + y * y + z * z > 1.0E-4) {
         this.discard();
         this.dropTileItem();
      }

   }

   public void push(double x, double y, double z) {
      if (!this.level().isClientSide() && !this.isRemoved() && x * x + y * y + z * z > 1.0E-4) {
         this.discard();
         this.dropTileItem();
      }

   }

   public boolean isPickable() {
      return true;
   }

   @Nullable
   public AABB getBoundingBoxForCulling() {
      return this.computeBoundingBox();
   }

   public AABB getCollisionShape() {
      return this.getBoundingBox();
   }

   public float getPickRadius() {
      return 0.0F;
   }

   public boolean isPushable() {
      return false;
   }

   private void dropTileItem() {
      if (this.level() instanceof ServerLevel serverLevel) {
         this.spawnAtLocation(serverLevel, new ItemStack(ItemRegistry.itemCarpentersTile));
      }
   }

   static {
      DIRECTION = SynchedEntityData.defineId(EntityCarpentersTile.class, EntityDataSerializers.INT);
      DYE = SynchedEntityData.defineId(EntityCarpentersTile.class, EntityDataSerializers.STRING);
      DESIGN = SynchedEntityData.defineId(EntityCarpentersTile.class, EntityDataSerializers.STRING);
      ROTATION = SynchedEntityData.defineId(EntityCarpentersTile.class, EntityDataSerializers.INT);
      bounds = new double[][]{{(double)0.0F, (double)0.9375F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F}, {(double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.0625F, (double)1.0F}, {(double)0.0F, (double)0.0F, (double)0.9375F, (double)1.0F, (double)1.0F, (double)1.0F}, {(double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.0625F}, {(double)0.9375F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F}, {(double)0.0F, (double)0.0F, (double)0.0F, (double)0.0625F, (double)1.0F, (double)1.0F}};
   }
}
