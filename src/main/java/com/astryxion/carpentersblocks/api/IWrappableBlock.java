package com.astryxion.carpentersblocks.api;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;

public interface IWrappableBlock {
   int getWeakRedstone(Level var1, BlockPos var2, BlockState var3);

   int getStrongRedstone(Level var1, BlockPos var2, BlockState var3);

   float getHardness(Level var1, BlockPos var2, BlockState var3);

   float getBlastResistance(Entity var1, Level var2, BlockPos var3, double var4, double var6, double var8);

   int getFlammability(BlockGetter var1, BlockPos var2, Direction var3);

   int getFireSpread(BlockGetter var1, BlockPos var2, Direction var3);

   boolean sustainsFire(BlockGetter var1, BlockPos var2, Direction var3);

   boolean isLog(BlockGetter var1, BlockPos var2);

   boolean canEntityDestroy(BlockGetter var1, BlockPos var2, Entity var3);
}

