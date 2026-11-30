package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.core.Direction;

public interface ISided {
   boolean setDirection(TEBase var1, Direction var2);

   Direction getDirection(TEBase var1);
}

