package com.astryxion.carpentersblocks.item;

import com.astryxion.carpentersblocks.util.handler.FallbackTranslations;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

public class ItemCarpenters extends Item {
   public ItemCarpenters() {
      this(new Item.Properties());
   }

   public ItemCarpenters(Item.Properties properties) {
      super(properties.setId(com.astryxion.carpentersblocks.util.registry.ItemRegistry.pendingItemKey));
   }

   public InteractionResult useOn(UseOnContext ctx) {
      net.minecraft.world.phys.Vec3 loc = ctx.getClickLocation();
      BlockPos pos = ctx.getClickedPos();
      return this.useOn(ctx.getPlayer(), ctx.getLevel(), pos, ctx.getHand(), ctx.getClickedFace(), (float)(loc.x - (double)pos.getX()), (float)(loc.y - (double)pos.getY()), (float)(loc.z - (double)pos.getZ()));
   }

   public InteractionResult useOn(Player player, Level world, BlockPos pos, InteractionHand hand, Direction facing, float hitX, float hitY, float hitZ) {
      return InteractionResult.PASS;
   }

   public net.minecraft.network.chat.Component getName(ItemStack stack) {
      net.minecraft.network.chat.Component superName = super.getName(stack);
      String displayName = superName.getString();
      String unloc = this.getDescriptionId() + ".name";
      if (displayName.endsWith(".name") || displayName.equals(unloc) || displayName.equals(this.getDescriptionId())) {
         String fallback = FallbackTranslations.get(unloc);
         if (fallback == null) {
            fallback = FallbackTranslations.get(this.getDescriptionId());
         }

         if (fallback != null) {
            return net.minecraft.network.chat.Component.literal(fallback);
         }
      }

      return superName;
   }
}

