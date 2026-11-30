package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.registry.FeatureRegistry;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;

public abstract class AbstractMultiBlock {
   public final Set<TEBase> getBlocks(TEBase TE, Block block) {
      Set<TEBase> set = new HashSet();
      int matchData = this.getMatchingDataPattern(TE);
      Direction[] dirs = this.getLocateDirs(TE);
      this.addAndLocateBlocks(TE, block, matchData, dirs, set);
      return set;
   }

   private void addAndLocateBlocks(TEBase TE, Block block, int matchData, Direction[] dirs, Set<TEBase> set) {
      if (set.size() <= FeatureRegistry.multiBlockSizeLimit) {
         if (!set.contains(TE)) {
            set.add(TE);

            for(Direction dir : dirs) {
               TEBase TE_adj = BlockProperties.getBlockEntity(block, TE.getLevel(), TE.getBlockPos().relative(dir));
               if (TE_adj != null && (TE_adj.getData() & 112) == matchData) {
                  this.addAndLocateBlocks(TE_adj, block, matchData, dirs, set);
               }
            }

         }
      }
   }

   public abstract int getMatchingDataPattern(TEBase var1);

   public abstract Direction[] getLocateDirs(TEBase var1);
}

