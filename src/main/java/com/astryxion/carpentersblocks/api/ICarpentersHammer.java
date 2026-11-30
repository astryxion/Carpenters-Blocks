package com.astryxion.carpentersblocks.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public interface ICarpentersHammer {
   void onHammerUse(Level var1, Player var2);

   boolean canUseHammer(Level var1, Player var2);
}

