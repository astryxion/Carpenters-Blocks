package com.astryxion.carpentersblocks.entity.item;

import com.astryxion.carpentersblocks.util.protection.IProtected;
import com.astryxion.carpentersblocks.util.protection.ProtectedObject;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.level.Level;

public abstract class EntityBase extends Entity implements IProtected {
   private static final EntityDataAccessor<String> OWNER;

   public EntityBase(EntityType<?> type, Level world) {
      super(type, world);
   }

   public EntityBase(Level world) {
      this(com.astryxion.carpentersblocks.CarpentersBlocks.ENTITY_TILE, world);
   }

   public EntityBase(Level world, Player entityPlayer) {
      this(world);
      this.setOwner(new ProtectedObject(entityPlayer));
   }

   public EntityBase(EntityType<?> type, Level world, Player entityPlayer) {
      this(type, world);
      this.setOwner(new ProtectedObject(entityPlayer));
   }

   public void setOwner(ProtectedObject obj) {
      this.entityData.set(OWNER, obj != null ? obj.toString() : "");
   }

   public String getOwner() {
      return (String)this.entityData.get(OWNER);
   }

   protected void defineSynchedData(SynchedEntityData.Builder builder) {
      builder.define(OWNER, "");
   }

   protected void readAdditionalSaveData(ValueInput nbtTagCompound) {
      this.entityData.set(OWNER, nbtTagCompound.getStringOr("owner", ""));
   }

   protected void addAdditionalSaveData(ValueOutput nbtTagCompound) {
      nbtTagCompound.putString("owner", this.getOwner());
   }

   static {
      OWNER = SynchedEntityData.defineId(EntityBase.class, EntityDataSerializers.STRING);
   }
}

