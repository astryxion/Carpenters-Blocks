package com.astryxion.carpentersblocks.client.renderer.slope;

import com.astryxion.carpentersblocks.data.Slope;
import com.astryxion.carpentersblocks.tileentity.TEBase;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SlopeModelRenderer extends SlopeRenderHelper {
   public static void renderSlope(TEBase te, VertexConsumer buf, int sky, int blk, float r, float g, float b, TextureAtlasSprite defaultFrame, TextureAtlasSprite coverSprite, TextureAtlasSprite oblPos, TextureAtlasSprite oblNeg) {
      int turf = SlopeRenderHelper.turfType;
      if (turf == 0 && te != null) {
         turf = SlopeRenderHelper.getTurfType(te);
      }

      boolean isDyed = te != null && te.hasAttribute(TEBase.ATTR_DYE[6]);
      renderSlopeDirect(Slope.getSlope(te), buf, sky, blk, r, g, b, defaultFrame, coverSprite, oblPos, oblNeg, faceSprites, turf, isDyed);
   }

   public static void renderSlopeDirect(Slope slope, VertexConsumer buf, int sky, int blk, float r, float g, float b, TextureAtlasSprite defaultFrame, TextureAtlasSprite coverSprite, TextureAtlasSprite oblPos, TextureAtlasSprite oblNeg, TextureAtlasSprite[] customFaceSprites) {
      renderSlopeDirect(slope, buf, sky, blk, r, g, b, defaultFrame, coverSprite, oblPos, oblNeg, customFaceSprites, 0, false);
   }

   public static void renderSlopeDirect(Slope slope, VertexConsumer buf, int sky, int blk, float r, float g, float b, TextureAtlasSprite defaultFrame, TextureAtlasSprite coverSprite, TextureAtlasSprite oblPos, TextureAtlasSprite oblNeg, TextureAtlasSprite[] customFaceSprites, boolean isGrass, boolean isDyed) {
      int turf = isGrass ? 1 : SlopeRenderHelper.turfType;
      renderSlopeDirect(slope, buf, sky, blk, r, g, b, defaultFrame, coverSprite, oblPos, oblNeg, customFaceSprites, turf, isDyed);
   }

   public static void renderSlopeDirect(Slope slope, VertexConsumer buf, int sky, int blk, float r, float g, float b, TextureAtlasSprite defaultFrame, TextureAtlasSprite coverSprite, TextureAtlasSprite oblPos, TextureAtlasSprite oblNeg, TextureAtlasSprite[] customFaceSprites, int turfType, boolean isDyed) {
      if (slope != null) {
         buffer = buf;
         skyLight = sky;
         blockLight = blk;
         baseR = r;
         baseG = g;
         baseB = b;
         faceSprites = customFaceSprites;
         boolean isCovered = coverSprite != null;
         Minecraft mc = Minecraft.getInstance();
         TextureAtlasSprite turfTop = turfType != 0 ? (SlopeRenderHelper.turfTop != null ? SlopeRenderHelper.turfTop : SlopeRenderHelper.getTurfTopSprite(turfType)) : null;
         TextureAtlasSprite turfSide = turfType != 0 ? (SlopeRenderHelper.turfSide != null ? SlopeRenderHelper.turfSide : SlopeRenderHelper.getTurfSideSprite(turfType)) : null;
         TextureAtlasSprite turfOverlay = turfType != 0 ? (SlopeRenderHelper.turfOverlay != null ? SlopeRenderHelper.turfOverlay : SlopeRenderHelper.getTurfOverlaySprite(turfType)) : null;
         TextureAtlasSprite turfDirt = turfType != 0 ? (SlopeRenderHelper.turfDirt != null ? SlopeRenderHelper.turfDirt : SlopeRenderHelper.dirtSprite()) : null;
         float tintR = 1.0F;
         float tintG = 1.0F;
         float tintB = 1.0F;
         if (turfType != 0) {
            float[] tints = SlopeRenderHelper.getTurfTint(turfType, world, pos, isDyed);
            tintR = tints[0];
            tintG = tints[1];
            tintB = tints[2];
         }

         TextureAtlasSprite slopeSprite;
         if (turfType != 0) {
            if (slope.isPositive) {
               slopeSprite = turfTop;
               baseR = r * tintR;
               baseG = g * tintG;
               baseB = b * tintB;
            } else {
               slopeSprite = turfDirt;
               baseR = 1.0F;
               baseG = 1.0F;
               baseB = 1.0F;
            }
         } else if (isCovered) {
            slopeSprite = coverSprite;
         } else if (slope.type != Slope.Type.OBLIQUE_EXT && slope.type != Slope.Type.OBLIQUE_INT) {
            slopeSprite = defaultFrame;
         } else {
            slopeSprite = slope.isPositive ? oblPos : oblNeg;
         }

         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
         switch (slope.getPrimaryType()) {
            case WEDGE_SIDE:
               startDrawing(7);
               if (slope.facings.contains(Direction.NORTH)) {
                  HelperOblWedge.renderSlopeZNeg(slope.slopeID, slopeSprite);
               } else {
                  HelperOblWedge.renderSlopeZPos(slope.slopeID, slopeSprite);
               }
               break;
            case WEDGE:
               startDrawing(7);
               if (slope.facings.contains(Direction.NORTH)) {
                  HelperOblWedge.renderSlopeZNeg(slope.slopeID, slopeSprite);
               } else if (slope.facings.contains(Direction.SOUTH)) {
                  HelperOblWedge.renderSlopeZPos(slope.slopeID, slopeSprite);
               } else if (slope.facings.contains(Direction.WEST)) {
                  HelperOblWedge.renderSlopeXNeg(slope.slopeID, slopeSprite);
               } else {
                  HelperOblWedge.renderSlopeXPos(slope.slopeID, slopeSprite);
               }
               break;
            case WEDGE_INT:
            case WEDGE_EXT:
               startDrawing(4);
               if (slope.facings.contains(Direction.WEST)) {
                  HelperCorner.renderSlopeXNeg(slope.slopeID, slopeSprite);
               } else {
                  HelperCorner.renderSlopeXPos(slope.slopeID, slopeSprite);
               }

               if (slope.facings.contains(Direction.NORTH)) {
                  HelperCorner.renderSlopeZNeg(slope.slopeID, slopeSprite);
               } else {
                  HelperCorner.renderSlopeZPos(slope.slopeID, slopeSprite);
               }
               break;
            case OBLIQUE_INT:
               startDrawing(4);
               setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
               if (slope.isPositive) {
                  HelperOblique.renderIntObliqueYPos(slope.slopeID, slopeSprite);
               } else {
                  HelperOblique.renderIntObliqueYNeg(slope.slopeID, slopeSprite);
               }
               break;
            case OBLIQUE_EXT:
               startDrawing(4);
               setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
               if (slope.isPositive) {
                  HelperOblique.renderExtObliqueYPosLeft(slope.slopeID, slopeSprite);
                  HelperOblique.renderExtObliqueYPosRight(slope.slopeID, slopeSprite);
               } else {
                  HelperOblique.renderExtObliqueYNegLeft(slope.slopeID, slopeSprite);
                  HelperOblique.renderExtObliqueYNegRight(slope.slopeID, slopeSprite);
               }
               break;
            case PRISM:
               preparePrism(slope, slopeSprite);
               break;
            case PRISM_WEDGE:
               preparePrismWedge(slope, slopeSprite);
         }

         TextureAtlasSprite flatSprite = isCovered ? coverSprite : defaultFrame;
         if (slope.hasSide(Direction.DOWN)) {
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            if (turfType != 0) {
               baseR = 1.0F;
               baseG = 1.0F;
               baseB = 1.0F;
               flatSprite = turfDirt;
            }

            if (slope.getFace(Direction.DOWN) == Slope.Face.WEDGE) {
               startDrawing(4);
               HelperOrthoWedge.renderFaceYNeg(slope.slopeID, flatSprite);
            } else {
               startDrawing(7);
               renderFaceYNeg(flatSprite);
            }
         }

         if (slope.hasSide(Direction.UP)) {
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            if (turfType != 0) {
               baseR = r * tintR;
               baseG = g * tintG;
               baseB = b * tintB;
               flatSprite = turfTop;
            }

            if (slope.getFace(Direction.UP) == Slope.Face.WEDGE) {
               startDrawing(4);
               HelperOrthoWedge.renderFaceYPos(slope.slopeID, flatSprite);
            } else {
               startDrawing(7);
               renderFaceYPos(flatSprite);
            }
         }

         if (slope.hasSide(Direction.NORTH)) {
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            if (turfType != 0) {
               baseR = 1.0F;
               baseG = 1.0F;
               baseB = 1.0F;
               floatingIcon = false;
               renderSideNorth(slope, turfSide);
               if (turfOverlay != null) {
                  baseR = r * tintR;
                  baseG = g * tintG;
                  baseB = b * tintB;
                  floatingIcon = true;
                  renderSideNorth(slope, turfOverlay);
                  floatingIcon = false;
               }
            } else {
               renderSideNorth(slope, flatSprite);
            }
         }

         if (slope.hasSide(Direction.SOUTH)) {
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            if (turfType != 0) {
               baseR = 1.0F;
               baseG = 1.0F;
               baseB = 1.0F;
               floatingIcon = false;
               renderSideSouth(slope, turfSide);
               if (turfOverlay != null) {
                  baseR = r * tintR;
                  baseG = g * tintG;
                  baseB = b * tintB;
                  floatingIcon = true;
                  renderSideSouth(slope, turfOverlay);
                  floatingIcon = false;
               }
            } else {
               renderSideSouth(slope, flatSprite);
            }
         }

         if (slope.hasSide(Direction.WEST)) {
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            if (turfType != 0) {
               baseR = 1.0F;
               baseG = 1.0F;
               baseB = 1.0F;
               floatingIcon = false;
               renderSideWest(slope, turfSide);
               if (turfOverlay != null) {
                  baseR = r * tintR;
                  baseG = g * tintG;
                  baseB = b * tintB;
                  floatingIcon = true;
                  renderSideWest(slope, turfOverlay);
                  floatingIcon = false;
               }
            } else {
               renderSideWest(slope, flatSprite);
            }
         }

         if (slope.hasSide(Direction.EAST)) {
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            if (turfType != 0) {
               baseR = 1.0F;
               baseG = 1.0F;
               baseB = 1.0F;
               floatingIcon = false;
               renderSideEast(slope, turfSide);
               if (turfOverlay != null) {
                  baseR = r * tintR;
                  baseG = g * tintG;
                  baseB = b * tintB;
                  floatingIcon = true;
                  renderSideEast(slope, turfOverlay);
                  floatingIcon = false;
               }
            } else {
               renderSideEast(slope, flatSprite);
            }
         }

         baseR = r;
         baseG = g;
         baseB = b;
         startDrawing(7);
      }
   }

   private static void renderSideNorth(Slope slope, TextureAtlasSprite sprite) {
      if (slope.getFace(Direction.NORTH) == Slope.Face.WEDGE) {
         startDrawing(4);
         HelperOrthoWedge.renderFaceZNeg(slope.slopeID, sprite);
      } else if (slope.getFace(Direction.NORTH) == Slope.Face.TRIANGLE) {
         startDrawing(4);
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperTriangle.renderFaceZNegXPos(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)1.0F);
         HelperTriangle.renderFaceZNegXNeg(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
      } else {
         startDrawing(7);
         renderFaceZNeg(sprite);
      }

   }

   private static void renderSideSouth(Slope slope, TextureAtlasSprite sprite) {
      if (slope.getFace(Direction.SOUTH) == Slope.Face.WEDGE) {
         startDrawing(4);
         HelperOrthoWedge.renderFaceZPos(slope.slopeID, sprite);
      } else if (slope.getFace(Direction.SOUTH) == Slope.Face.TRIANGLE) {
         startDrawing(4);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)1.0F);
         HelperTriangle.renderFaceZPosXNeg(sprite);
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperTriangle.renderFaceZPosXPos(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
      } else {
         startDrawing(7);
         renderFaceZPos(sprite);
      }

   }

   private static void renderSideWest(Slope slope, TextureAtlasSprite sprite) {
      if (slope.getFace(Direction.WEST) == Slope.Face.WEDGE) {
         startDrawing(4);
         HelperOrthoWedge.renderFaceXNeg(slope.slopeID, sprite);
      } else if (slope.getFace(Direction.WEST) == Slope.Face.TRIANGLE) {
         startDrawing(4);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
         HelperTriangle.renderFaceXNegZNeg(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperTriangle.renderFaceXNegZPos(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
      } else {
         startDrawing(7);
         renderFaceXNeg(sprite);
      }

   }

   private static void renderSideEast(Slope slope, TextureAtlasSprite sprite) {
      if (slope.getFace(Direction.EAST) == Slope.Face.WEDGE) {
         startDrawing(4);
         HelperOrthoWedge.renderFaceXPos(slope.slopeID, sprite);
      } else if (slope.getFace(Direction.EAST) == Slope.Face.TRIANGLE) {
         startDrawing(4);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperTriangle.renderFaceXPosZPos(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
         HelperTriangle.renderFaceXPosZNeg(sprite);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
      } else {
         startDrawing(7);
         renderFaceXPos(sprite);
      }

   }

   private static void preparePrism(Slope slope, TextureAtlasSprite icon) {
      startDrawing(4);
      if (slope.facings.contains(Direction.NORTH)) {
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F);
         HelperPrism.renderNorthPointSlopeXNeg(icon);
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
         HelperPrism.renderNorthPointSlopeXPos(icon);
      } else if (slope.isPositive) {
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
         HelperPrism.renderSlopeYPosZNeg(icon);
      } else {
         setRenderBounds((double)0.0F, (double)0.5F, (double)0.0F, (double)1.0F, (double)1.0F, (double)0.5F);
         HelperPrism.renderSlopeYNegZNeg(icon);
      }

      if (slope.facings.contains(Direction.SOUTH)) {
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F, (double)1.0F);
         HelperPrism.renderSouthPointSlopeXNeg(icon);
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperPrism.renderSouthPointSlopeXPos(icon);
      } else if (slope.isPositive) {
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperPrism.renderSlopeYPosZPos(icon);
      } else {
         setRenderBounds((double)0.0F, (double)0.5F, (double)0.5F, (double)1.0F, (double)1.0F, (double)1.0F);
         HelperPrism.renderSlopeYNegZPos(icon);
      }

      if (slope.facings.contains(Direction.WEST)) {
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F);
         HelperPrism.renderWestPointSlopeZNeg(icon);
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F, (double)1.0F);
         HelperPrism.renderWestPointSlopeZPos(icon);
      } else if (slope.isPositive) {
         setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)1.0F);
         HelperPrism.renderSlopeYPosXNeg(icon);
      } else {
         setRenderBounds((double)0.0F, (double)0.5F, (double)0.0F, (double)0.5F, (double)1.0F, (double)1.0F);
         HelperPrism.renderSlopeYNegXNeg(icon);
      }

      if (slope.facings.contains(Direction.EAST)) {
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
         HelperPrism.renderEastPointSlopeZNeg(icon);
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperPrism.renderEastPointSlopeZPos(icon);
      } else if (slope.isPositive) {
         setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)1.0F);
         HelperPrism.renderSlopeYPosXPos(icon);
      } else {
         setRenderBounds((double)0.5F, (double)0.5F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
         HelperPrism.renderSlopeYNegXPos(icon);
      }

   }

   private static void preparePrismWedge(Slope slope, TextureAtlasSprite icon) {
      switch (slope.slopeID) {
         case 61:
            startDrawing(4);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F);
            HelperPrism.renderNorthPointSlopeXNeg(icon);
            setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
            HelperPrism.renderNorthPointSlopeXPos(icon);
            startDrawing(7);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            HelperPrism.renderWedgeSlopeZNeg(icon);
            break;
         case 62:
            startDrawing(4);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F, (double)1.0F);
            HelperPrism.renderSouthPointSlopeXNeg(icon);
            setRenderBounds((double)0.5F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
            HelperPrism.renderSouthPointSlopeXPos(icon);
            startDrawing(7);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            HelperPrism.renderWedgeSlopeZPos(icon);
            break;
         case 63:
            startDrawing(4);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F);
            HelperPrism.renderWestPointSlopeZNeg(icon);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.5F, (double)0.5F, (double)0.5F, (double)1.0F);
            HelperPrism.renderWestPointSlopeZPos(icon);
            startDrawing(7);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            HelperPrism.renderWedgeSlopeXNeg(icon);
            break;
         case 64:
            startDrawing(4);
            setRenderBounds((double)0.5F, (double)0.0F, (double)0.0F, (double)1.0F, (double)0.5F, (double)0.5F);
            HelperPrism.renderEastPointSlopeZNeg(icon);
            setRenderBounds((double)0.5F, (double)0.0F, (double)0.5F, (double)1.0F, (double)0.5F, (double)1.0F);
            HelperPrism.renderEastPointSlopeZPos(icon);
            startDrawing(7);
            setRenderBounds((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
            HelperPrism.renderWedgeSlopeXPos(icon);
      }

   }
}
