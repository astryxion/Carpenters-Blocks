package com.astryxion.carpentersblocks.util.handler;

import com.astryxion.carpentersblocks.CarpentersBlocks;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import net.fabricmc.loader.api.FabricLoader;
import org.apache.commons.io.FileUtils;

public class DesignHandler {
   public static final List<String> listChisel = new ArrayList();
   public static final List<String> listBed = new ArrayList();
   public static final List<String> listFlowerPot = new ArrayList();
   public static final List<String> listTile = new ArrayList();
   private static final String PATH_BASE = "assets/carpentersblocks/textures/blocks/";
   private static final String PATH_EXEMPT = "template/";
   private static final String PATH_CHISEL = "designs/chisel/";
   private static final String PATH_BED = "designs/bed/";
   private static final String PATH_FLOWER_POT = "designs/flowerpot/";
   private static final String PATH_TILE = "designs/tile/";

   private static boolean isPathValid(String path) {
      return path.contains("assets/carpentersblocks/textures/blocks/") && path.endsWith(".png") && !path.contains("template/") && !path.contains("cache");
   }

   public static void preInit() {
      File file = null;

      try {
         file = FabricLoader.getInstance().getModContainer("carpentersblocks").map((c) -> {
            java.util.List<java.nio.file.Path> paths = c.getOrigin().getPaths();
            return paths.isEmpty() ? null : paths.get(0).toFile();
         }).orElse(null);
      } catch (Exception var6) {
      }
      if (file != null) {
         if (file.isDirectory()) {
            try {
               for(File f : FileUtils.listFiles(file, new String[]{"png"}, true)) {
                  processPath(f.getAbsolutePath().replace("\\", "/"));
               }
            } catch (Exception var5) {
            }
         } else {
            try {
               JarFile jarFile = new JarFile(file);
               Enumeration<? extends ZipEntry> enumeration = jarFile.entries();

               while(enumeration.hasMoreElements()) {
                  processPath(((ZipEntry)enumeration.nextElement()).getName());
               }

               jarFile.close();
            } catch (Exception var4) {
            }
         }

         CarpentersBlocks.logger.info("[Carpenter's block (Port)] ÐÐ°Ð¹Ð´ÐµÐ½Ð¾ Ð´Ð¸Ð·Ð°Ð¹Ð½Ð¾Ð²: Bed(" + listBed.size() + "), Chisel(" + listChisel.size() + "), FlowerPot(" + listFlowerPot.size() + "), Tile(" + listTile.size() + ")");
      }
   }

   private static void processPath(String path) {
      if (isPathValid(path)) {
         String name = path.substring(path.lastIndexOf(47) + 1, path.lastIndexOf(46));
         if (path.contains("designs/chisel/")) {
            if (!listChisel.contains(name)) {
               listChisel.add(name);
            }
         } else if (path.contains("designs/bed/")) {
            if (!path.contains("cache") && !listBed.contains(name)) {
               listBed.add(name);
            }
         } else if (path.contains("designs/flowerpot/")) {
            if (!listFlowerPot.contains(name)) {
               listFlowerPot.add(name);
            }
         } else if (path.contains("designs/tile/") && !listTile.contains(name)) {
            listTile.add(name);
         }
      }

   }

   public static List<String> getListForType(String type) {
      if (type.equals("bed")) {
         return listBed;
      } else if (type.equals("flowerpot")) {
         return listFlowerPot;
      } else {
         return type.equals("tile") ? listTile : listChisel;
      }
   }

   public static String getNext(String type, String iconName) {
      List<String> tempList = getListForType(type);
      if (tempList.isEmpty()) {
         return iconName;
      } else {
         int idx = tempList.indexOf(iconName) + 1;
         return (String)tempList.get(idx >= tempList.size() ? 0 : idx);
      }
   }

   public static String getPrev(String type, String iconName) {
      List<String> tempList = getListForType(type);
      if (tempList.isEmpty()) {
         return iconName;
      } else {
         int idx = iconName != null && !iconName.isEmpty() ? tempList.indexOf(iconName) - 1 : tempList.size() - 1;
         return (String)tempList.get(idx < 0 ? tempList.size() - 1 : idx);
      }
   }

   public static void addChiselDesign(String design) {
      if (!listChisel.contains(design)) {
         listChisel.add(design);
      }

   }

   static {
      listChisel.addAll(Arrays.asList("brick", "brick_slab", "brick_slab_staggered", "brick_slab_staggered_vertical", "brick_slab_vertical", "chiseled", "column", "column_top", "creeper_face"));
      listBed.addAll(Arrays.asList("carpenters_hammer", "carpenters_quilt_green", "carpenters_quilt_multicolor", "carpenters_quilt_orange", "carpenters_rainbow", "carpenters_snowflake"));
      listFlowerPot.addAll(Arrays.asList("black", "blue", "brown", "cyan", "gray", "green", "light_blue", "light_gray", "lime", "magenta", "orange", "original", "pink", "purple", "rainbow", "red", "white", "yellow"));
      listTile.addAll(Arrays.asList("stock_chain", "stock_chainlink", "stock_dandelion", "stock_decorative", "stock_decorative2", "stock_diagonal_striped", "stock_dots", "stock_grid", "stock_leaves", "stock_offset_squares", "stock_quilt", "stock_shifted", "stock_striped"));
   }
}

