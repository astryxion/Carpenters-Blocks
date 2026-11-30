package com.astryxion.carpentersblocks.data;

import com.astryxion.carpentersblocks.tileentity.TEBase;
import com.astryxion.carpentersblocks.util.BlockProperties;
import com.astryxion.carpentersblocks.util.ModLogger;
import com.astryxion.carpentersblocks.util.registry.BlockRegistry;
import com.astryxion.carpentersblocks.util.slope.SlopeType;
import com.astryxion.carpentersblocks.util.slope.SlopeTypeFactory;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class Slope {
   public static final byte ID_WEDGE_SE = 0;
   public static final byte ID_WEDGE_NW = 1;
   public static final byte ID_WEDGE_NE = 2;
   public static final byte ID_WEDGE_SW = 3;
   public static final byte ID_WEDGE_NEG_N = 4;
   public static final byte ID_WEDGE_NEG_S = 5;
   public static final byte ID_WEDGE_NEG_W = 6;
   public static final byte ID_WEDGE_NEG_E = 7;
   public static final byte ID_WEDGE_POS_N = 8;
   public static final byte ID_WEDGE_POS_S = 9;
   public static final byte ID_WEDGE_POS_W = 10;
   public static final byte ID_WEDGE_POS_E = 11;
   public static final byte ID_WEDGE_INT_NEG_SE = 12;
   public static final byte ID_WEDGE_INT_NEG_NW = 13;
   public static final byte ID_WEDGE_INT_NEG_NE = 14;
   public static final byte ID_WEDGE_INT_NEG_SW = 15;
   public static final byte ID_WEDGE_INT_POS_SE = 16;
   public static final byte ID_WEDGE_INT_POS_NW = 17;
   public static final byte ID_WEDGE_INT_POS_NE = 18;
   public static final byte ID_WEDGE_INT_POS_SW = 19;
   public static final byte ID_WEDGE_EXT_NEG_SE = 20;
   public static final byte ID_WEDGE_EXT_NEG_NW = 21;
   public static final byte ID_WEDGE_EXT_NEG_NE = 22;
   public static final byte ID_WEDGE_EXT_NEG_SW = 23;
   public static final byte ID_WEDGE_EXT_POS_SE = 24;
   public static final byte ID_WEDGE_EXT_POS_NW = 25;
   public static final byte ID_WEDGE_EXT_POS_NE = 26;
   public static final byte ID_WEDGE_EXT_POS_SW = 27;
   public static final byte ID_OBL_INT_NEG_SE = 28;
   public static final byte ID_OBL_INT_NEG_NW = 29;
   public static final byte ID_OBL_INT_NEG_NE = 30;
   public static final byte ID_OBL_INT_NEG_SW = 31;
   public static final byte ID_OBL_INT_POS_SE = 32;
   public static final byte ID_OBL_INT_POS_NW = 33;
   public static final byte ID_OBL_INT_POS_NE = 34;
   public static final byte ID_OBL_INT_POS_SW = 35;
   public static final byte ID_OBL_EXT_NEG_SE = 36;
   public static final byte ID_OBL_EXT_NEG_NW = 37;
   public static final byte ID_OBL_EXT_NEG_NE = 38;
   public static final byte ID_OBL_EXT_NEG_SW = 39;
   public static final byte ID_OBL_EXT_POS_SE = 40;
   public static final byte ID_OBL_EXT_POS_NW = 41;
   public static final byte ID_OBL_EXT_POS_NE = 42;
   public static final byte ID_OBL_EXT_POS_SW = 43;
   public static final byte ID_PRISM_NEG = 44;
   public static final byte ID_PRISM_POS = 45;
   public static final byte ID_PRISM_1P_POS_N = 46;
   public static final byte ID_PRISM_1P_POS_S = 47;
   public static final byte ID_PRISM_1P_POS_W = 48;
   public static final byte ID_PRISM_1P_POS_E = 49;
   public static final byte ID_PRISM_2P_POS_NS = 50;
   public static final byte ID_PRISM_2P_POS_WE = 51;
   public static final byte ID_PRISM_2P_POS_SE = 52;
   public static final byte ID_PRISM_2P_POS_NW = 53;
   public static final byte ID_PRISM_2P_POS_NE = 54;
   public static final byte ID_PRISM_2P_POS_SW = 55;
   public static final byte ID_PRISM_3P_POS_NWE = 56;
   public static final byte ID_PRISM_3P_POS_SWE = 57;
   public static final byte ID_PRISM_3P_POS_NSW = 58;
   public static final byte ID_PRISM_3P_POS_NSE = 59;
   public static final byte ID_PRISM_POS_4P = 60;
   public static final byte ID_PRISM_WEDGE_POS_N = 61;
   public static final byte ID_PRISM_WEDGE_POS_S = 62;
   public static final byte ID_PRISM_WEDGE_POS_W = 63;
   public static final byte ID_PRISM_WEDGE_POS_E = 64;
   private static final byte[][] ROTATION_Y = new byte[][]{{2, 3, 1, 0, 6, 7, 5, 4, 10, 11, 9, 8, 14, 15, 13, 12, 18, 19, 17, 16, 22, 23, 21, 20, 26, 27, 25, 24, 30, 31, 29, 28, 34, 35, 33, 32, 38, 39, 37, 36, 42, 43, 41, 40, 44, 45, 48, 49, 47, 46, 51, 50, 54, 55, 53, 52, 58, 59, 57, 56, 60, 63, 64, 62, 61}, {3, 2, 0, 1, 7, 6, 4, 5, 11, 10, 8, 9, 15, 14, 12, 13, 19, 18, 16, 17, 23, 22, 20, 21, 27, 26, 24, 25, 31, 30, 28, 29, 35, 34, 32, 33, 39, 38, 36, 37, 43, 42, 40, 41, 44, 45, 49, 48, 46, 47, 51, 50, 55, 54, 52, 53, 59, 58, 56, 57, 60, 64, 63, 61, 62}};
   public static final byte XYNN = 1;
   public static final byte XYNP = 2;
   public static final byte XYPN = 3;
   public static final byte XYPP = 4;
   private static final Slope[] slopesList = new Slope[65];
   public final int slopeID;
   public final SlopeType slopeType;
   public final Type type;
   private final Face[] face;
   private final int[] faceBias;
   public final boolean isPositive;
   public final List<Direction> facings;
   public static final Slope WEDGE_NW;
   public static final Slope WEDGE_NE;
   public static final Slope WEDGE_SW;
   public static final Slope WEDGE_SE;
   public static final Slope WEDGE_NEG_N;
   public static final Slope WEDGE_NEG_S;
   public static final Slope WEDGE_NEG_W;
   public static final Slope WEDGE_NEG_E;
   public static final Slope WEDGE_POS_N;
   public static final Slope WEDGE_POS_S;
   public static final Slope WEDGE_POS_W;
   public static final Slope WEDGE_POS_E;
   public static final Slope WEDGE_INT_NEG_NW;
   public static final Slope WEDGE_INT_NEG_NE;
   public static final Slope WEDGE_INT_NEG_SW;
   public static final Slope WEDGE_INT_NEG_SE;
   public static final Slope WEDGE_INT_POS_NW;
   public static final Slope WEDGE_INT_POS_NE;
   public static final Slope WEDGE_INT_POS_SW;
   public static final Slope WEDGE_INT_POS_SE;
   public static final Slope WEDGE_EXT_NEG_NW;
   public static final Slope WEDGE_EXT_NEG_NE;
   public static final Slope WEDGE_EXT_NEG_SW;
   public static final Slope WEDGE_EXT_NEG_SE;
   public static final Slope WEDGE_EXT_POS_NW;
   public static final Slope WEDGE_EXT_POS_NE;
   public static final Slope WEDGE_EXT_POS_SW;
   public static final Slope WEDGE_EXT_POS_SE;
   public static final Slope OBL_INT_NEG_NW;
   public static final Slope OBL_INT_NEG_NE;
   public static final Slope OBL_INT_NEG_SW;
   public static final Slope OBL_INT_NEG_SE;
   public static final Slope OBL_INT_POS_NW;
   public static final Slope OBL_INT_POS_NE;
   public static final Slope OBL_INT_POS_SW;
   public static final Slope OBL_INT_POS_SE;
   public static final Slope OBL_EXT_NEG_NW;
   public static final Slope OBL_EXT_NEG_NE;
   public static final Slope OBL_EXT_NEG_SW;
   public static final Slope OBL_EXT_NEG_SE;
   public static final Slope OBL_EXT_POS_NW;
   public static final Slope OBL_EXT_POS_NE;
   public static final Slope OBL_EXT_POS_SW;
   public static final Slope OBL_EXT_POS_SE;
   public static final Slope PRISM_NEG;
   public static final Slope PRISM_POS;
   public static final Slope PRISM_1P_POS_N;
   public static final Slope PRISM_1P_POS_S;
   public static final Slope PRISM_1P_POS_W;
   public static final Slope PRISM_1P_POS_E;
   public static final Slope PRISM_2P_POS_NS;
   public static final Slope PRISM_2P_POS_WE;
   public static final Slope PRISM_2P_POS_SE;
   public static final Slope PRISM_2P_POS_NW;
   public static final Slope PRISM_2P_POS_NE;
   public static final Slope PRISM_2P_POS_SW;
   public static final Slope PRISM_3P_POS_WEN;
   public static final Slope PRISM_3P_POS_WES;
   public static final Slope PRISM_3P_POS_NSW;
   public static final Slope PRISM_3P_POS_NSE;
   public static final Slope PRISM_4P_POS;
   public static final Slope PRISM_WEDGE_POS_N;
   public static final Slope PRISM_WEDGE_POS_S;
   public static final Slope PRISM_WEDGE_POS_W;
   public static final Slope PRISM_WEDGE_POS_E;

   private Slope(int slopeID, Type slopeType, Direction[] facings, Face[] faceShape, int[] faceBias) {
      this.slopeID = slopeID;
      slopesList[slopeID] = this;
      this.type = slopeType;
      this.slopeType = SlopeTypeFactory.getInstance().getSlope(this.type);
      this.face = faceShape;
      this.faceBias = faceBias;
      this.facings = new ArrayList();

      for(Direction faceDir : facings) {
         this.facings.add(faceDir);
      }

      this.isPositive = this.facings.contains(Direction.UP);
   }

   public Type getPrimaryType() {
      switch (this.type) {
         case PRISM:
         case PRISM_1P:
         case PRISM_2P:
         case PRISM_3P:
         case PRISM_4P:
            return Slope.Type.PRISM;
         default:
            return this.type;
      }
   }

   public Face getFace(Direction side) {
      return this.face[side.get3DDataValue()];
   }

   public boolean isFaceFull(Direction side) {
      return this.face[side.get3DDataValue()] == Slope.Face.FULL;
   }

   public boolean hasSide(Direction side) {
      return this.face[side.get3DDataValue()] != Slope.Face.NONE;
   }

   public int getFaceBias(Direction side) {
      return this.faceBias[side.get3DDataValue()];
   }

   public static Slope getSlope(TEBase TE) {
      int slopeID = TE.getData();
      if (slopeID >= slopesList.length) {
         ModLogger.info("Detected abnormal slope data, adjusting to safe value.");
         slopeID = 0;
         TE.setData(0);
      }

      return slopesList[slopeID];
   }

   public static Slope getSlopeById(int slopeID) {
      if (slopeID >= slopesList.length) {
         slopeID = 0;
      }

      return slopesList[slopeID];
   }

   public static boolean rotate(Level world, BlockPos pos, Direction axis) {
      TEBase TE = BlockProperties.getBlockEntity(BlockRegistry.blockCarpentersSlope, world, pos);
      if (TE != null) {
         int data = TE.getData();
         if (axis.getAxis() != Axis.Y) {
            return false;
         } else if (data >= slopesList.length) {
            ModLogger.info("Detected abnormal slope data at (%d,%d,%d), resetting to default.", pos.getX(), pos.getY(), pos.getZ());
            TE.setData(0);
            return false;
         } else {
            int newData = ROTATION_Y[axis.get3DDataValue()][data];
            TE.setData(newData);
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean rotate(Level world, int x, int y, int z, Direction axis) {
      return rotate(world, new BlockPos(x, y, z), axis);
   }

   static {
      WEDGE_NW = new Slope(1, Slope.Type.WEDGE_SIDE, new Direction[]{Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL}, new int[]{4, 4, 0, 0, 0, 0});
      WEDGE_NE = new Slope(2, Slope.Type.WEDGE_SIDE, new Direction[]{Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.NONE}, new int[]{2, 2, 0, 0, 0, 0});
      WEDGE_SW = new Slope(3, Slope.Type.WEDGE_SIDE, new Direction[]{Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.FULL}, new int[]{3, 3, 0, 0, 0, 0});
      WEDGE_SE = new Slope(0, Slope.Type.WEDGE_SIDE, new Direction[]{Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE}, new int[]{1, 1, 0, 0, 0, 0});
      WEDGE_NEG_N = new Slope(4, Slope.Type.WEDGE, new Direction[]{Direction.DOWN, Direction.NORTH}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 0, 4, 4});
      WEDGE_NEG_S = new Slope(5, Slope.Type.WEDGE, new Direction[]{Direction.DOWN, Direction.SOUTH}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 0, 2, 2});
      WEDGE_NEG_W = new Slope(6, Slope.Type.WEDGE, new Direction[]{Direction.DOWN, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.FULL}, new int[]{0, 0, 4, 4, 0, 0});
      WEDGE_NEG_E = new Slope(7, Slope.Type.WEDGE, new Direction[]{Direction.DOWN, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.NONE}, new int[]{0, 0, 2, 2, 0, 0});
      WEDGE_POS_N = new Slope(8, Slope.Type.WEDGE, new Direction[]{Direction.UP, Direction.NORTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 0, 3, 3});
      WEDGE_POS_S = new Slope(9, Slope.Type.WEDGE, new Direction[]{Direction.UP, Direction.SOUTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 0, 1, 1});
      WEDGE_POS_W = new Slope(10, Slope.Type.WEDGE, new Direction[]{Direction.UP, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.FULL}, new int[]{0, 0, 3, 3, 0, 0});
      WEDGE_POS_E = new Slope(11, Slope.Type.WEDGE, new Direction[]{Direction.UP, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.NONE}, new int[]{0, 0, 1, 1, 0, 0});
      WEDGE_INT_NEG_NW = new Slope(13, Slope.Type.WEDGE_INT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{0, 0, 4, 0, 4, 0});
      WEDGE_INT_NEG_NE = new Slope(14, Slope.Type.WEDGE_INT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{0, 0, 2, 0, 0, 4});
      WEDGE_INT_NEG_SW = new Slope(15, Slope.Type.WEDGE_INT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{0, 0, 0, 4, 2, 0});
      WEDGE_INT_NEG_SE = new Slope(12, Slope.Type.WEDGE_INT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{0, 0, 0, 2, 0, 2});
      WEDGE_INT_POS_NW = new Slope(17, Slope.Type.WEDGE_INT, new Direction[]{Direction.UP, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{0, 0, 3, 0, 3, 0});
      WEDGE_INT_POS_NE = new Slope(18, Slope.Type.WEDGE_INT, new Direction[]{Direction.UP, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{0, 0, 1, 0, 0, 3});
      WEDGE_INT_POS_SW = new Slope(19, Slope.Type.WEDGE_INT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{0, 0, 0, 3, 1, 0});
      WEDGE_INT_POS_SE = new Slope(16, Slope.Type.WEDGE_INT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{0, 0, 0, 1, 0, 1});
      WEDGE_EXT_NEG_NW = new Slope(21, Slope.Type.WEDGE_EXT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 4, 0, 4});
      WEDGE_EXT_NEG_NE = new Slope(22, Slope.Type.WEDGE_EXT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{0, 0, 0, 2, 4, 0});
      WEDGE_EXT_NEG_SW = new Slope(23, Slope.Type.WEDGE_EXT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{0, 0, 4, 0, 0, 2});
      WEDGE_EXT_NEG_SE = new Slope(20, Slope.Type.WEDGE_EXT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{0, 0, 2, 0, 2, 0});
      WEDGE_EXT_POS_NW = new Slope(25, Slope.Type.WEDGE_EXT, new Direction[]{Direction.UP, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 3, 0, 3});
      WEDGE_EXT_POS_NE = new Slope(26, Slope.Type.WEDGE_EXT, new Direction[]{Direction.UP, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{0, 0, 0, 1, 3, 0});
      WEDGE_EXT_POS_SW = new Slope(27, Slope.Type.WEDGE_EXT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{0, 0, 3, 0, 0, 1});
      WEDGE_EXT_POS_SE = new Slope(24, Slope.Type.WEDGE_EXT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{0, 0, 1, 0, 1, 0});
      OBL_INT_NEG_NW = new Slope(29, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{4, 0, 4, 0, 4, 0});
      OBL_INT_NEG_NE = new Slope(30, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{2, 0, 2, 0, 0, 4});
      OBL_INT_NEG_SW = new Slope(31, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{3, 0, 0, 4, 2, 0});
      OBL_INT_NEG_SE = new Slope(28, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{1, 0, 0, 2, 0, 2});
      OBL_INT_POS_NW = new Slope(33, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.UP, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{0, 4, 3, 0, 3, 0});
      OBL_INT_POS_NE = new Slope(34, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.UP, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{0, 2, 1, 0, 0, 3});
      OBL_INT_POS_SW = new Slope(35, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL}, new int[]{0, 3, 0, 3, 1, 0});
      OBL_INT_POS_SE = new Slope(32, Slope.Type.OBLIQUE_INT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.WEDGE}, new int[]{0, 1, 0, 1, 0, 1});
      OBL_EXT_NEG_NW = new Slope(37, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{0, 4, 0, 4, 0, 4});
      OBL_EXT_NEG_NE = new Slope(38, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.DOWN, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{0, 2, 0, 2, 4, 0});
      OBL_EXT_NEG_SW = new Slope(39, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{0, 3, 4, 0, 0, 2});
      OBL_EXT_NEG_SE = new Slope(36, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.DOWN, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{0, 1, 2, 0, 2, 0});
      OBL_EXT_POS_NW = new Slope(41, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.UP, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{4, 0, 0, 3, 0, 3});
      OBL_EXT_POS_NE = new Slope(42, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.UP, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{2, 0, 0, 1, 3, 0});
      OBL_EXT_POS_SW = new Slope(43, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.WEDGE}, new int[]{3, 0, 3, 0, 0, 1});
      OBL_EXT_POS_SE = new Slope(40, Slope.Type.OBLIQUE_EXT, new Direction[]{Direction.UP, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.NONE}, new int[]{1, 0, 1, 0, 1, 0});
      PRISM_NEG = new Slope(44, Slope.Type.PRISM, new Direction[]{Direction.DOWN}, new Face[]{Slope.Face.NONE, Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_POS = new Slope(45, Slope.Type.PRISM, new Direction[]{Direction.UP}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_1P_POS_N = new Slope(46, Slope.Type.PRISM_1P, new Direction[]{Direction.UP, Direction.NORTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_1P_POS_S = new Slope(47, Slope.Type.PRISM_1P, new Direction[]{Direction.UP, Direction.SOUTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_1P_POS_W = new Slope(48, Slope.Type.PRISM_1P, new Direction[]{Direction.UP, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_1P_POS_E = new Slope(49, Slope.Type.PRISM_1P, new Direction[]{Direction.UP, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_2P_POS_NS = new Slope(50, Slope.Type.PRISM_2P, new Direction[]{Direction.UP, Direction.NORTH, Direction.SOUTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_2P_POS_WE = new Slope(51, Slope.Type.PRISM_2P, new Direction[]{Direction.UP, Direction.WEST, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_2P_POS_SE = new Slope(52, Slope.Type.PRISM_2P, new Direction[]{Direction.UP, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_2P_POS_NW = new Slope(53, Slope.Type.PRISM_2P, new Direction[]{Direction.UP, Direction.NORTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_2P_POS_NE = new Slope(54, Slope.Type.PRISM_2P, new Direction[]{Direction.UP, Direction.NORTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_2P_POS_SW = new Slope(55, Slope.Type.PRISM_2P, new Direction[]{Direction.UP, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_3P_POS_WEN = new Slope(56, Slope.Type.PRISM_3P, new Direction[]{Direction.UP, Direction.NORTH, Direction.WEST, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_3P_POS_WES = new Slope(57, Slope.Type.PRISM_3P, new Direction[]{Direction.UP, Direction.SOUTH, Direction.WEST, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_3P_POS_NSW = new Slope(58, Slope.Type.PRISM_3P, new Direction[]{Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.NONE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_3P_POS_NSE = new Slope(59, Slope.Type.PRISM_3P, new Direction[]{Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.NONE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_4P_POS = new Slope(60, Slope.Type.PRISM_4P, new Direction[]{Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE, Slope.Face.TRIANGLE}, new int[]{0, 0, 0, 0, 0, 0});
      PRISM_WEDGE_POS_N = new Slope(61, Slope.Type.PRISM_WEDGE, new Direction[]{Direction.UP, Direction.NORTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.TRIANGLE, Slope.Face.FULL, Slope.Face.WEDGE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 0, 3, 3});
      PRISM_WEDGE_POS_S = new Slope(62, Slope.Type.PRISM_WEDGE, new Direction[]{Direction.UP, Direction.SOUTH}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.FULL, Slope.Face.TRIANGLE, Slope.Face.WEDGE, Slope.Face.WEDGE}, new int[]{0, 0, 0, 0, 1, 1});
      PRISM_WEDGE_POS_W = new Slope(63, Slope.Type.PRISM_WEDGE, new Direction[]{Direction.UP, Direction.WEST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.TRIANGLE, Slope.Face.FULL}, new int[]{0, 0, 3, 3, 0, 0});
      PRISM_WEDGE_POS_E = new Slope(64, Slope.Type.PRISM_WEDGE, new Direction[]{Direction.UP, Direction.EAST}, new Face[]{Slope.Face.FULL, Slope.Face.NONE, Slope.Face.WEDGE, Slope.Face.WEDGE, Slope.Face.FULL, Slope.Face.TRIANGLE}, new int[]{0, 0, 1, 1, 0, 0});
   }

   public static enum Type {
      WEDGE_SIDE,
      WEDGE,
      WEDGE_INT,
      WEDGE_EXT,
      OBLIQUE_INT,
      OBLIQUE_EXT,
      PRISM,
      PRISM_1P,
      PRISM_2P,
      PRISM_3P,
      PRISM_4P,
      PRISM_WEDGE;
   }

   public static enum Face {
      NONE,
      FULL,
      WEDGE,
      TRIANGLE;
   }
}

