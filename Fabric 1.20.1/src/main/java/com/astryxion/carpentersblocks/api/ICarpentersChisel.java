package com.astryxion.carpentersblocks.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public interface ICarpentersChisel {
   void onChiselUse(Level var1, Player var2);

   boolean canUseChisel(Level var1, Player var2);
}

