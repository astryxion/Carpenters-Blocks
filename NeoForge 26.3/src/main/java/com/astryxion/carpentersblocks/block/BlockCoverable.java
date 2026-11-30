package com.astryxion.carpentersblocks.block;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import com.astryxion.carpentersblocks.api.ICarpentersChisel;
import com.astryxion.carpentersblocks.api.ICarpentersHammer;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.tileentity.TECarpentersDaylightSensor;
import com.astryxion.carpentersblocks.tileentity.TECarpentersSafe;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.handler.DesignHandler;
import com.astryxion.carpentersblocks.util.handler.DyeHandler;
import com.astryxion.carpentersblocks.util.handler.EventHandler;
import com.astryxion.carpentersblocks.util.handler.OverlayHandler;
import com.astryxion.carpentersblocks.util.protection.PlayerPermissions;
import com.astryxion.carpentersblocks.util.protection.ProtectedObject;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import com.astryxion.carpentersblocks.util.registry.ItemRegistry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.NonNullList;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.InteractionResult;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.util.TriState;

public class BlockCoverable extends Block implements EntityBlock {
   public static final int EVENT_ID_DROP_ATTR = 0;

   public BlockCoverable(MapColor material) {
      this(material, 0.2F, SoundType.WOOD, 0);
   }

   public BlockCoverable(MapColor material, float hardness, SoundType sound, int light) {
      super(BlockBehaviour.Properties.of().setId(BlockRegistry.pendingBlockKey).mapColor(material).strength(hardness).sound(sound).noOcclusion().dynamicShape().lightLevel((state) -> light));
   }

   public boolean hasTileEntity(BlockState state) {
      return true;
   }

   public RenderShape getRenderShape(BlockState state) {
      return RenderShape.INVISIBLE;
   }

   public boolean useShapeForLightOcclusion(BlockState state) {
      return false;
   }

   public boolean isCollisionShapeFullBlock(BlockState state) {
      return false;
   }

   public boolean isCollisionShapeFullBlock(BlockState state, BlockGetter world, BlockPos pos) {
      return this.isCollisionShapeFullBlock(state);
   }

   public float getShadeBrightness(BlockState state) {
      return 1.0F;
   }

   public float getShadeBrightness(BlockState state, BlockGetter world, BlockPos pos) {
      return this.getShadeBrightness(state);
   }

   public int getLightBlock(BlockState state, BlockGetter world, BlockPos pos) {
      return 0;
   }

   public VoxelShape getOcclusionShape(BlockState state, BlockGetter world, BlockPos pos) {
      return Shapes.empty();
   }

   public boolean propagatesSkylightDown(BlockState state, BlockGetter world, BlockPos pos) {
      return true;
   }

   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
      return (lvl, pos, st, be) -> {
         if (be instanceof TECarpentersSafe) {
            ((TECarpentersSafe)be).update();
         } else if (be instanceof TECarpentersDaylightSensor) {
            ((TECarpentersDaylightSensor)be).update();
         } else if (st.getBlock() instanceof BlockCarpentersPressurePlate) {
            ((BlockCarpentersPressurePlate)st.getBlock()).checkPressed(lvl, pos, st);
         }
      };
   }

   public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
      this.tick(world, pos, state, new Random(random.nextLong()));
   }

   public void tick(Level world, BlockPos pos, BlockState state, Random random) {
   }

   public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
      this.entityInside(world, pos, state, entity);
   }

   public void entityInside(Level world, BlockPos pos, BlockState state, Entity entity) {
   }
   protected VoxelShape getEntityInsideCollisionShape(BlockState state, BlockGetter world, BlockPos pos, Entity entity) {
      AABB bb = this.getShape(state, world, pos);
      return bb == null ? Shapes.empty() : Shapes.create(bb);
   }

   protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity, net.minecraft.world.entity.InsideBlockEffectApplier applier, boolean firstAndLast) {
      this.entityInside(world, pos, state, entity);
   }

   public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
      this.entityInside(world, pos, state, entity);
   }

   public void stepOn(BlockState state, Level world, BlockPos pos, Entity entity) {
      this.entityInside(world, pos, state, entity);
   }


   public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
      return world instanceof Level ? this.canSurvive((Level)world, pos) : super.canSurvive(state, world, pos);
   }

   public boolean canSurvive(Level world, BlockPos pos) {
      return true;
   }

   public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 20;
   }

   public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
      return 5;
   }

   public static void applyVanillaFireInfo(Block block, int encouragement, int flammability) {
      block.getFlammability(block.defaultBlockState(), (BlockGetter)null, BlockPos.ZERO, Direction.UP);
      block.getFireSpreadSpeed(block.defaultBlockState(), (BlockGetter)null, BlockPos.ZERO, Direction.UP);
   }

   public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
      return new TEBase(pos, state);
   }

   public InteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
      InteractionResult result = this.use(state, world, pos, player, hand, hit);
      return result == InteractionResult.SUCCESS ? InteractionResult.SUCCESS : InteractionResult.PASS;
   }

   public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
      return this.use(state, world, pos, player, InteractionHand.MAIN_HAND, hit);
   }

   public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
      net.minecraft.world.phys.Vec3 loc = hit.getLocation();
      boolean result = this.use(world, pos, state, player, hand, hit.getDirection(), (float)(loc.x - (double)pos.getX()), (float)(loc.y - (double)pos.getY()), (float)(loc.z - (double)pos.getZ()));
      return result ? InteractionResult.SUCCESS : InteractionResult.PASS;
   }

   public boolean use(Level world, BlockPos pos, BlockState state, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      if (hand != InteractionHand.MAIN_HAND) {
         return false;
      } else {
         EventHandler.hitX = hitX;
         EventHandler.hitY = hitY;
         EventHandler.hitZ = hitZ;
         EventHandler.eventFace = facing != null ? facing.get3DDataValue() : 1;
         if (world.isClientSide()) {
            ItemStack clientHeld = player.getItemInHand(hand);
            boolean carpenterTool = !clientHeld.isEmpty() && (clientHeld.getItem() instanceof ICarpentersHammer || clientHeld.getItem() instanceof ICarpentersChisel);
            if (player.isShiftKeyDown() && !carpenterTool && (clientHeld.isEmpty() || !BlockProperties.isDye(clientHeld, false) && !BlockProperties.isOverlay(clientHeld) && !BlockProperties.isIlluminator(clientHeld) && !BlockProperties.isCover(clientHeld))) {
               return false;
            }

            if (!clientHeld.isEmpty()) {
               Item clientItem = clientHeld.getItem();
               boolean carpenterPlaceItem = false;
               if (clientItem instanceof net.minecraft.world.item.BlockItem) {
                  Block heldBlock = ((net.minecraft.world.item.BlockItem)clientItem).getBlock();
                  carpenterPlaceItem = heldBlock instanceof BlockCoverable && !(heldBlock instanceof BlockCarpentersTorch) && !(heldBlock instanceof BlockCarpentersLadder);
                  if (carpenterPlaceItem && !this.allowsActivationWhileHoldingCarpenterItem()) {
                     return false;
                  }
               }

               if (!carpenterPlaceItem && !carpenterTool && !this.allowsActivationWhileHoldingCarpenterItem() && !BlockProperties.isCover(clientHeld) && !BlockProperties.isDye(clientHeld, false) && !BlockProperties.isOverlay(clientHeld) && !BlockProperties.isIlluminator(clientHeld)) {
                  return false;
               }
            }

            return true;
         } else {
            TEBase te = BlockProperties.getBlockEntity(this, world, pos);
            if (te == null) {
               return false;
            } else {
               te = this.getTileEntityForBlockActivation(te);
               if (!PlayerPermissions.hasElevatedPermission(te, player, false)) {
                  return false;
               } else {
                  ItemStack held = player.getItemInHand(hand);
                  int side = facing.get3DDataValue();
                  int effectiveSide = te.hasAttribute(TEBase.ATTR_COVER[side]) ? side : 6;
                  boolean altered = false;
                  ItemStack soundSource = ItemStack.EMPTY;
                  if (!held.isEmpty()) {
                     Item item = held.getItem();
                     if (item instanceof ICarpentersHammer && ((ICarpentersHammer)item).canUseHammer(world, player)) {
                        if (this.onHammerRightClick(te, player, facing)) {
                           altered = true;
                           ((ICarpentersHammer)item).onHammerUse(world, player);
                        }
                     } else if (item instanceof ICarpentersChisel && ((ICarpentersChisel)item).canUseChisel(world, player)) {
                        if (te.hasAttribute(TEBase.ATTR_COVER[effectiveSide]) && this.onChiselClick(te, effectiveSide, false)) {
                           altered = true;
                           ((ICarpentersChisel)item).onChiselUse(world, player);
                        }
                     } else if (FeatureRegistry.enableCovers && BlockProperties.isCover(held) && !player.isShiftKeyDown()) {
                        ItemStack coverStack = held.copy();
                        coverStack.setCount(1);
                        if (effectiveSide == 6 && (!this.canCoverSide(te, world, pos, 6) || te.hasAttribute(TEBase.ATTR_COVER[6]))) {
                           effectiveSide = side;
                        }

                        if (this.canCoverSide(te, world, pos, effectiveSide) && !te.hasAttribute(TEBase.ATTR_COVER[effectiveSide])) {
                           te.addAttribute(TEBase.ATTR_COVER[effectiveSide], coverStack);
                           altered = true;
                           soundSource = held;
                           if (!player.getAbilities().instabuild) {
                              held.shrink(1);
                           }
                        }
                     } else if (FeatureRegistry.enableDyeColors && BlockProperties.isDye(held, false)) {
                        boolean canApplyDye = true;
                        if (te.hasAttribute(TEBase.ATTR_DYE[effectiveSide])) {
                           ItemStack existingDye = te.getAttribute(TEBase.ATTR_DYE[effectiveSide]);
                           if (!ItemStack.isSameItem(existingDye, held) && DyeHandler.getColor(existingDye) != DyeHandler.getColor(held)) {
                              te.createBlockDropEvent(TEBase.ATTR_DYE[effectiveSide]);
                           } else {
                              canApplyDye = false;
                           }
                        }

                        if (canApplyDye) {
                           ItemStack dyeCopy = held.copy();
                           dyeCopy.setCount(1);
                           te.addAttribute(TEBase.ATTR_DYE[effectiveSide], dyeCopy);
                           altered = true;
                           soundSource = held;
                           if (!player.getAbilities().instabuild) {
                              held.shrink(1);
                           }
                        }
                     } else if (player.isShiftKeyDown()) {
                        if (FeatureRegistry.enableIllumination && BlockProperties.isIlluminator(held)) {
                           if (!te.hasAttribute((byte)21)) {
                              te.addAttribute((byte)21, held);
                              altered = true;
                              soundSource = held;
                              if (!player.getAbilities().instabuild) {
                                 held.shrink(1);
                              }
                           }
                        } else if (FeatureRegistry.enableOverlays && BlockProperties.isOverlay(held) && !te.hasAttribute(TEBase.ATTR_OVERLAY[effectiveSide])) {
                           te.addAttribute(TEBase.ATTR_OVERLAY[effectiveSide], held);
                           altered = true;
                           soundSource = held;
                           if (!player.getAbilities().instabuild) {
                              held.shrink(1);
                           }
                        }
                     }
                  }

                  if (altered) {
                     if (soundSource.isEmpty()) {
                        soundSource = BlockProperties.getCover(te, 6);
                     }

                     BlockProperties.playBlockSound(world, soundSource, pos, false);
                     world.updateNeighborsAt(pos, this);
                     te.markBlockForUpdate();
                     return true;
                  } else if (this.postOnBlockActivated(te, player, hand, facing, hitX, hitY, hitZ)) {
                     te.markBlockForUpdate();
                     return true;
                  } else {
                     return false;
                  }
               }
            }
         }
      }
   }

   public void attack(BlockState state, Level world, BlockPos pos, Player player) {
      this.attack(world, pos, player);
   }

   public void attack(Level world, BlockPos pos, Player player) {
      if (!world.isClientSide()) {
         TEBase te = BlockProperties.getBlockEntity(this, world, pos);
         if (te != null) {
            te = this.getTileEntityForBlockActivation(te);
            if (PlayerPermissions.hasElevatedPermission(te, player, false)) {
               ItemStack held = player.getMainHandItem();
               if (!held.isEmpty()) {
                  HitResult ray = player.pick(player.getAbilities().instabuild ? (double)5.0F : (double)4.5F, 1.0F, false);
                  if (ray instanceof net.minecraft.world.phys.BlockHitResult) {
                     net.minecraft.world.phys.BlockHitResult blockHit = (net.minecraft.world.phys.BlockHitResult)ray;
                     if (blockHit.getBlockPos() != null && blockHit.getBlockPos().equals(pos)) {
                        EventHandler.hitX = (float)(blockHit.getLocation().x - (double)pos.getX());
                        EventHandler.hitY = (float)(blockHit.getLocation().y - (double)pos.getY());
                        EventHandler.hitZ = (float)(blockHit.getLocation().z - (double)pos.getZ());
                        if (blockHit.getDirection() != null) {
                           EventHandler.eventFace = blockHit.getDirection().get3DDataValue();
                        }
                     }
                  }

                  Item item = held.getItem();
                  int effectiveSide = EventHandler.eventFace < 6 && te.hasAttribute(TEBase.ATTR_COVER[EventHandler.eventFace]) ? EventHandler.eventFace : 6;
                  if (item instanceof ICarpentersHammer && ((ICarpentersHammer)item).canUseHammer(world, player)) {
                     if (player.isShiftKeyDown()) {
                        this.popAttribute(te, effectiveSide);
                     } else if (this.onHammerLeftClick(te, player)) {
                        ((ICarpentersHammer)item).onHammerUse(world, player);
                     }

                     te.markBlockForUpdate();
                     world.updateNeighborsAt(pos, this);
                  } else if (item instanceof ICarpentersChisel && ((ICarpentersChisel)item).canUseChisel(world, player)) {
                     if (player.isShiftKeyDown() && te.hasChiselDesign(effectiveSide)) {
                        te.removeChiselDesign(effectiveSide);
                     } else if (te.hasAttribute(TEBase.ATTR_COVER[effectiveSide]) && this.onChiselClick(te, effectiveSide, true)) {
                        ((ICarpentersChisel)item).onChiselUse(world, player);
                     }

                     te.markBlockForUpdate();
                     world.updateNeighborsAt(pos, this);
                  }

               }
            }
         }
      }
   }

   protected void popAttribute(TEBase te, int side) {
      if (te.hasAttribute((byte)21)) {
         te.createBlockDropEvent((byte)21);
      } else if (te.hasAttribute(TEBase.ATTR_OVERLAY[side])) {
         te.createBlockDropEvent(TEBase.ATTR_OVERLAY[side]);
      } else if (te.hasAttribute(TEBase.ATTR_DYE[side])) {
         te.createBlockDropEvent(TEBase.ATTR_DYE[side]);
      } else if (te.hasAttribute(TEBase.ATTR_COVER[side])) {
         te.removeChiselDesign(side);
         te.createBlockDropEvent(TEBase.ATTR_COVER[side]);
      }

   }

   public boolean onChiselClick(TEBase te, int side, boolean leftClick) {
      String design = te.getChiselDesign(side);
      design = leftClick ? DesignHandler.getPrev("chisel", design) : DesignHandler.getNext("chisel", design);
      te.setChiselDesign(side, design);
      return true;
   }

   public boolean onHammerRightClick(TEBase te, Player player, Direction side) {
      return this.onHammerRightClick(te, player);
   }

   public boolean onHammerRightClick(TEBase te, Player player) {
      return false;
   }

   public boolean onHammerLeftClick(TEBase te, Player player) {
      return false;
   }

   public boolean canCoverSide(TEBase te, Level world, BlockPos pos, int side) {
      return side == 6;
   }

   public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int id, int param) {
      if (!world.isClientSide() && id == 0) {
         TEBase te = BlockProperties.getBlockEntity(this, world, pos);
         if (te != null && te.hasAttribute((byte)param)) {
            ItemStack itemStack = te.getAttributeForDrop((byte)param);
            popResource(world, pos, itemStack);
            te.onAttrDropped((byte)param);
            return true;
         }
      }

      return super.triggerEvent(state, world, pos, id, param);
   }

   public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
      NonNullList<ItemStack> drops = NonNullList.create();
      ServerLevel level = builder.getLevel();
      Vec3 origin = builder.getOptionalParameter(LootContextParams.ORIGIN);
      BlockPos pos = origin != null ? BlockPos.containing(origin) : BlockPos.ZERO;
      BlockEntity captured = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
      BlockGetter world = level;
      if (captured != null && level.getBlockEntity(pos) != captured) {
         world = new BlockGetter() {
            public BlockEntity getBlockEntity(BlockPos p) {
               return p.equals(pos) ? captured : level.getBlockEntity(p);
            }

            public BlockState getBlockState(BlockPos p) {
               return p.equals(pos) ? state : level.getBlockState(p);
            }

            public FluidState getFluidState(BlockPos p) {
               return level.getFluidState(p);
            }

            public int getHeight() {
               return level.getHeight();
            }

            public int getMinY() {
               return level.getMinY();
            }
         };
      }

      this.getDrops(drops, world, pos, state, 0);
      return new ArrayList<>(drops);
   }

   public void getDrops(NonNullList<ItemStack> drops, BlockGetter world, BlockPos pos, BlockState state, int fortune) {
      BlockEntity tile = world.getBlockEntity(pos);
      TEBase te = tile instanceof TEBase ? (TEBase)tile : null;
      Item dropItem = this.asItem();
      if (dropItem == Items.AIR) {
         if (this == BlockRegistry.blockCarpentersBed && ItemRegistry.itemCarpentersBed != null) {
            dropItem = ItemRegistry.itemCarpentersBed;
         } else if (this == BlockRegistry.blockCarpentersDoor && ItemRegistry.itemCarpentersDoor != null) {
            dropItem = ItemRegistry.itemCarpentersDoor;
         }
      }

      if (dropItem != Items.AIR) {
         drops.add(new ItemStack(dropItem));
      }

      if (te != null) {
         for(int idx = 0; idx < 7; ++idx) {
            if (te.hasAttribute(TEBase.ATTR_COVER[idx])) {
               drops.add(te.getAttributeForDrop(TEBase.ATTR_COVER[idx]));
            }

            if (te.hasAttribute(TEBase.ATTR_OVERLAY[idx])) {
               drops.add(te.getAttributeForDrop(TEBase.ATTR_OVERLAY[idx]));
            }

            if (te.hasAttribute(TEBase.ATTR_DYE[idx])) {
               drops.add(te.getAttributeForDrop(TEBase.ATTR_DYE[idx]));
            }
         }

         if (te.hasAttribute(TEBase.ATTR_ILLUMINATOR)) {
            drops.add(te.getAttributeForDrop(TEBase.ATTR_ILLUMINATOR));
         }

         if (te.hasAttribute(TEBase.ATTR_PLANT)) {
            drops.add(te.getAttributeForDrop(TEBase.ATTR_PLANT));
         }

         if (te.hasAttribute(TEBase.ATTR_SOIL)) {
            drops.add(te.getAttributeForDrop(TEBase.ATTR_SOIL));
         }

         if (te.hasAttribute(TEBase.ATTR_FERTILIZER)) {
            drops.add(te.getAttributeForDrop(TEBase.ATTR_FERTILIZER));
         }

         if (te.hasAttribute(TEBase.ATTR_UPGRADE)) {
            drops.add(te.getAttributeForDrop(TEBase.ATTR_UPGRADE));
         }
      }

   }

   public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
      super.setPlacedBy(world, pos, state, placer, stack);
      if (!world.isClientSide() && placer instanceof Player) {
         TEBase te = BlockProperties.getBlockEntity(this, world, pos);
         if (te != null) {
            te.setOwner(new ProtectedObject((Player)placer));
         }
      }

   }

   public float getDestroyProgress(BlockState state, Player player, BlockGetter world, BlockPos pos) {
      ItemStack itemStack = player.getMainHandItem();
      if (!itemStack.isEmpty()) {
         Item item = itemStack.getItem();
         if (item instanceof ICarpentersHammer || item instanceof ICarpentersChisel) {
            return 0.0F;
         }
      }

      return super.getDestroyProgress(state, player, world, pos);
   }

   public float getDestroySpeed(BlockState blockState, Level world, BlockPos pos) {
      TEBase te = BlockProperties.getBlockEntity(this, world, pos);
      if (te != null && te.hasAttribute(TEBase.ATTR_COVER[6])) {
         ItemStack is = BlockProperties.getCover(te, 6);
         Block b = BlockProperties.toBlock(is);
         if (b != Blocks.AIR && !(b instanceof BlockCoverable)) {
            return b.defaultBlockState().getDestroySpeed(world, pos);
         }
      }

      return 0.2F;
   }

   public boolean hasDynamicLightEmission(BlockState state) {
      return true;
   }

   public int getLightEmission(BlockState state, BlockGetter world, BlockPos pos) {
      BlockEntity tile = world.getBlockEntity(pos);
      return tile instanceof TEBase ? ((TEBase)tile).getLightEmission() : 0;
   }

   protected boolean postOnBlockActivated(TEBase te, Player player, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      return false;
   }

   public boolean allowsActivationWhileHoldingCarpenterItem() {
      return this instanceof BlockCarpentersLever || this instanceof BlockCarpentersButton || this instanceof BlockCarpentersGate || this instanceof BlockCarpentersHatch || this instanceof BlockHinged || this instanceof BlockCarpentersGarageDoor || this instanceof BlockCarpentersSafe || this instanceof BlockCarpentersBed || this instanceof BlockCarpentersFlowerPot;
   }

   protected TEBase getTileEntityForBlockActivation(TEBase te) {
      return te;
   }

   protected boolean suppressDestroyBlock(Player player) {
      if (player == null) {
         return false;
      } else {
         ItemStack held = player.getMainHandItem();
         if (held.isEmpty()) {
            return false;
         } else {
            Item item = held.getItem();
            return player.getAbilities().instabuild && (item instanceof ICarpentersHammer || item instanceof ICarpentersChisel);
         }
      }
   }

   public void destroyBlock(Level world, BlockPos pos, boolean dropBlock) {
      if (dropBlock) {
         Block.dropResources(world.getBlockState(pos), world, pos, world.getBlockEntity(pos));
      } else {
         BlockEntity te = world.getBlockEntity(pos);
         if (te instanceof TEBase) {
            TEBase base = (TEBase)te;

            for(int idx = 0; idx < 7; ++idx) {
               if (base.hasAttribute(TEBase.ATTR_COVER[idx])) {
                  popResource(world, pos, base.getAttributeForDrop(TEBase.ATTR_COVER[idx]));
               }

               if (base.hasAttribute(TEBase.ATTR_OVERLAY[idx])) {
                  popResource(world, pos, base.getAttributeForDrop(TEBase.ATTR_OVERLAY[idx]));
               }

               if (base.hasAttribute(TEBase.ATTR_DYE[idx])) {
                  popResource(world, pos, base.getAttributeForDrop(TEBase.ATTR_DYE[idx]));
               }
            }

            if (base.hasAttribute((byte)21)) {
               popResource(world, pos, base.getAttributeForDrop((byte)21));
            }
         }
      }

      world.removeBlock(pos, false);
   }

   public AABB getShape(BlockState state, BlockGetter source, BlockPos pos) {
      return new AABB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
   }

   public AABB getCollisionShape(BlockState state, BlockGetter world, BlockPos pos) {
      return this.getShape(state, world, pos);
   }

   public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
      AABB bb = this.getShape(state, world, pos);
      return bb == null ? Shapes.empty() : Shapes.create(bb);
   }

   public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
      if (world instanceof Level) {
         Entity entity = ctx instanceof EntityCollisionContext ? ((EntityCollisionContext)ctx).getEntity() : null;
         List<AABB> boxes = new ArrayList<>();
         AABB probe = new AABB(pos).inflate((double)1.0F);
         this.addCollisionBoxToList(state, (Level)world, pos, probe, boxes, entity, true);
         if (!boxes.isEmpty()) {
            VoxelShape shape = Shapes.empty();

            for(AABB box : boxes) {
               VoxelShape part = Shapes.create(box.move((double)(-pos.getX()), (double)(-pos.getY()), (double)(-pos.getZ())));
               shape = shape.isEmpty() ? part : Shapes.joinUnoptimized(shape, part, BooleanOp.OR);
            }

            return shape;
         }
      }

      AABB bb = this.getCollisionShape(state, world, pos);
      return bb == null ? Shapes.empty() : Shapes.create(bb);
   }

   public HitResult rayTrace(BlockPos pos, net.minecraft.world.phys.Vec3 start, net.minecraft.world.phys.Vec3 end, net.minecraft.world.phys.AABB aabb) {
      return net.minecraft.world.phys.shapes.Shapes.create(aabb).clip(start, end, pos);
   }

   public HitResult clip(BlockState state, Level world, BlockPos pos, net.minecraft.world.phys.Vec3 start, net.minecraft.world.phys.Vec3 end) {
      return this.getShape(state, world, pos, net.minecraft.world.phys.shapes.CollisionContext.empty()).clip(start, end, pos);
   }

   public void addCollisionBoxToList(BlockState state, Level world, BlockPos pos, net.minecraft.world.phys.AABB entityBox, java.util.List<net.minecraft.world.phys.AABB> collidingBoxes, net.minecraft.world.entity.Entity entity, boolean isActualState) {
      AABB bb = this.getCollisionShape(state, world, pos);
      if (bb != null) {
         AABB off = bb.move(pos);
         if (entityBox.intersects(off)) {
            collidingBoxes.add(off);
         }
      }

   }

   public BlockState getStateForPlacement(Level world, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer) {
      return this.defaultBlockState();
   }

   public BlockState getStateForPlacement(Level world, BlockPos pos, Direction facing, float hitX, float hitY, float hitZ, int meta, LivingEntity placer, InteractionHand hand) {
      return this.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer);
   }

   public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext ctx) {
      net.minecraft.world.phys.Vec3 loc = ctx.getClickLocation();
      BlockPos against = ctx.replacingClickedOnBlock() ? ctx.getClickedPos() : ctx.getClickedPos().relative(ctx.getClickedFace().getOpposite());
      return this.getStateForPlacement(ctx.getLevel(), ctx.getClickedPos(), ctx.getClickedFace(), (float)(loc.x - (double)against.getX()), (float)(loc.y - (double)against.getY()), (float)(loc.z - (double)against.getZ()), 0, ctx.getPlayer(), ctx.getHand());
   }

   public void neighborChanged(BlockState state, Level world, BlockPos pos, Block block, net.minecraft.world.level.redstone.Orientation orientation, boolean movedByPiston) {
      this.neighborChanged(state, world, pos, block, pos);
   }

   public void neighborChanged(BlockState state, Level world, BlockPos pos, Block block, BlockPos fromPos) {
      super.neighborChanged(state, world, pos, block, (net.minecraft.world.level.redstone.Orientation)null, false);
   }

   public TEBase getBlockEntity(BlockGetter world, BlockPos pos) {
      BlockEntity te = world.getBlockEntity(pos);
      return te instanceof TEBase ? (TEBase)te : null;
   }

   protected boolean isBlockSolid(BlockGetter world, BlockPos pos) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         return !te.hasAttribute(TEBase.ATTR_COVER[6]) || BlockProperties.toBlock(BlockProperties.getCover(te, 6)).defaultBlockState().isSolidRender();
      } else {
         return false;
      }
   }

   public boolean isSideSolid(BlockState base_state, BlockGetter world, BlockPos pos, Direction side) {
      return base_state.isFaceSturdy(world, pos, side);
   }

   public TriState canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction side, BlockState plant) {
      TEBase te = this.getBlockEntity(world, pos);
      if (te != null) {
         if (!this.isSideSolid(state, world, pos, side)) {
            return TriState.FALSE;
         }

         List<Block> blocks = new ArrayList<>();

         for(int side1 = 1; side1 < 7; side1 += 5) {
            if (te.hasAttribute(TEBase.ATTR_COVER[side1])) {
               blocks.add(BlockProperties.toBlock(BlockProperties.getCover(te, side1)));
            }

            if (te.hasAttribute(TEBase.ATTR_OVERLAY[side1])) {
               blocks.add(BlockProperties.toBlock(OverlayHandler.getOverlayType(te.getAttribute(TEBase.ATTR_OVERLAY[side1])).getItemStack()));
            }
         }

         Block coverBlock = BlockProperties.toBlock(BlockProperties.getCover(te, 6));
         MapColor material = coverBlock.defaultBlockState().getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
         if (coverBlock == Blocks.GRASS_BLOCK || coverBlock == Blocks.MYCELIUM || material == MapColor.GRASS) {
            blocks.add(Blocks.GRASS_BLOCK);
         } else if (coverBlock == Blocks.DIRT || coverBlock == Blocks.COARSE_DIRT || coverBlock == Blocks.PODZOL || coverBlock == Blocks.ROOTED_DIRT || material == MapColor.DIRT) {
            blocks.add(Blocks.DIRT);
         } else if (coverBlock == Blocks.SAND || coverBlock == Blocks.RED_SAND || material == MapColor.SAND) {
            blocks.add(Blocks.SAND);
         }

         Block plantBlock = plant.getBlock();
         if (plantBlock instanceof CactusBlock || plantBlock == Blocks.DEAD_BUSH) {
            return blocks.contains(Blocks.SAND) ? TriState.TRUE : TriState.FALSE;
         } else if (plantBlock instanceof NetherWartBlock) {
            return blocks.contains(Blocks.SOUL_SAND) ? TriState.TRUE : TriState.FALSE;
         } else if (plantBlock instanceof CropBlock || plantBlock instanceof SaplingBlock || plantBlock instanceof FlowerBlock || plantBlock instanceof BushBlock || plantBlock instanceof VegetationBlock) {
            return blocks.contains(Blocks.GRASS_BLOCK) || blocks.contains(Blocks.DIRT) ? TriState.TRUE : TriState.FALSE;
         } else if (plantBlock instanceof SugarCaneBlock) {
            boolean isBeach = blocks.contains(Blocks.GRASS_BLOCK) || blocks.contains(Blocks.DIRT) || blocks.contains(Blocks.SAND);
            boolean hasWater = world.getFluidState(pos.west()).is(FluidTags.WATER) || world.getFluidState(pos.east()).is(FluidTags.WATER) || world.getFluidState(pos.north()).is(FluidTags.WATER) || world.getFluidState(pos.south()).is(FluidTags.WATER);
            return isBeach && hasWater ? TriState.TRUE : TriState.FALSE;
         }
      }

      return super.canSustainPlant(state, world, pos, side, plant);
   }
}
