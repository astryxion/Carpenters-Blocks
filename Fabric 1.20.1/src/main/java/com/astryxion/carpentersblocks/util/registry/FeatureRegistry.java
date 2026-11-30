package com.astryxion.carpentersblocks.util.registry;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.fabricmc.loader.api.FabricLoader;

public class FeatureRegistry {
   public static Spec SPEC;
   public static boolean enableCovers = true;
   public static boolean enableOverlays = true;
   public static boolean enableSideCovers = true;
   public static boolean enableDyeColors = true;
   public static boolean enableChiselDesigns = true;
   public static boolean enableTorchWeatherEffects = true;
   public static boolean enableOwnership = true;
   public static boolean enableIllumination = true;
   public static boolean enableRoutableFluids = false;
   public static boolean enableAlphaPanes = true;
   public static boolean enableRailSlopes = true;
   public static boolean enableGarageDoorVoidFill = true;
   public static boolean enableFreeStandingLadders = true;
   public static List<String> overlayItems = new ArrayList();
   public static List<String> coverExceptions = new ArrayList();
   public static int slopeSmoothness = 2;
   public static int multiBlockSizeLimit = 500;
   public static BooleanValue ENABLE_COVERS;
   public static BooleanValue ENABLE_OVERLAYS;
   public static BooleanValue ENABLE_SIDE_COVERS;
   public static BooleanValue ENABLE_DYE_COLORS;
   public static BooleanValue ENABLE_CHISEL_DESIGNS;
   public static BooleanValue ENABLE_FREE_STANDING_LADDERS;
   public static BooleanValue ENABLE_ROUTABLE_FLUIDS;
   public static BooleanValue ENABLE_ILLUMINATION;
   public static BooleanValue ENABLE_OWNERSHIP;
   public static IntValue SLOPE_SMOOTHNESS;
   public static IntValue MULTI_BLOCK_SIZE_LIMIT;
   public static BooleanValue ENABLE_TORCH_WEATHER_EFFECTS;
   public static BooleanValue ENABLE_ALPHA_PANES;
   public static BooleanValue ENABLE_RAIL_SLOPES;
   public static BooleanValue ENABLE_GARAGE_DOOR_VOID_FILL;
   public static ConfigValue<List<? extends String>> OVERLAY_ITEMS;
   public static ConfigValue<List<? extends String>> COVER_EXCEPTIONS;

   public static void preInit(Builder config) {
      config.push("features");
      ENABLE_COVERS = config.define("Enable Covers", enableCovers);
      ENABLE_OVERLAYS = config.define("Enable Overlays", enableOverlays);
      ENABLE_SIDE_COVERS = config.define("Enable Side Covers", enableSideCovers);
      ENABLE_DYE_COLORS = config.define("Enable Dye Colors", enableDyeColors);
      ENABLE_CHISEL_DESIGNS = config.define("Enable Chisel Designs", enableChiselDesigns);
      ENABLE_FREE_STANDING_LADDERS = config.define("Enable Freestanding Ladders", enableFreeStandingLadders);
      ENABLE_ROUTABLE_FLUIDS = config.comment("When enabled, unobstructed stationary fluid adjacent to block will render in the block space.\nNote: when enabled, you may experience noticeable chunk update lag spikes.").define("Routable Fluids", enableRoutableFluids);
      ENABLE_ILLUMINATION = config.comment("This will enable players to cover blocks with glowstone dust to make them illuminate.").define("Enable Illumination", enableIllumination);
      ENABLE_OWNERSHIP = config.comment("This will prevent players besides you and server operators from editing your objects.\nNote: this does not protect objects against destruction (intentional), and may allow activation if appropriate. Also, the Carpenter's Safe is not affected by this.").define("Enable Ownership", enableOwnership);
      SLOPE_SMOOTHNESS = config.comment("This controls the smoothness of the slope faces.\nNote: smoothness of 2 is similar to stairs, while a value above 25 is generally fluid.").defineInRange("Smoothness", slopeSmoothness, 1, Integer.MAX_VALUE);
      MULTI_BLOCK_SIZE_LIMIT = config.comment("This controls how many blocks can be connected as a single entity.\nNote: only applies to Garage Doors.").defineInRange("MultiBlock Size Limit", multiBlockSizeLimit, 1, Integer.MAX_VALUE);
      ENABLE_TORCH_WEATHER_EFFECTS = config.comment("This controls whether torches extinguish themselves when exposed to rain or snow.").define("Enable Torch Weather Effects", enableTorchWeatherEffects);
      ENABLE_ALPHA_PANES = config.comment("This controls whether panes (used in doors, hatches, and other blocks) should render on alpha pass.\nThis is needed to allow translucent window glass, for instance.").define("Enable Pane Alpha Rendering", enableAlphaPanes);
      ENABLE_RAIL_SLOPES = config.comment("This allows Carpenter's Blocks with solid top faces to create slopes above them when a sloping rail is above the block.").define("Enable Rail Slope Fill", enableRailSlopes);
      ENABLE_GARAGE_DOOR_VOID_FILL = config.comment("This allows garage doors to automatically fill in gaps when barriers beneath doors are destroyed.").define("Enable Garage Door Void Autofill", enableGarageDoorVoidFill);
      OVERLAY_ITEMS = config.comment("This maps items to overlays.\nItems are prefixed with display names (en_US only).\nOverlay suffixes are :grass, :snow, :web, :vine, :hay, :mycelium").defineList("Overlay Definitions", Arrays.asList("Seeds:grass", "Snowball:snow", "String:web", "Vines:vine", "Wheat:hay", "Mushroom:mycelium"), (o) -> o instanceof String);
      COVER_EXCEPTIONS = config.comment("This allows restricted blocks to be used as covers.\nAdd your own by supplying the display name for the block (en_US only).").defineList("Cover Exceptions", Arrays.asList("Silverwood Planks", "Greatwood Planks", "Thatch"), (o) -> o instanceof String);
      config.pop();
   }

   public static void apply() {
      enableCovers = ENABLE_COVERS.get();
      enableOverlays = ENABLE_OVERLAYS.get();
      enableSideCovers = ENABLE_SIDE_COVERS.get();
      enableDyeColors = ENABLE_DYE_COLORS.get();
      enableChiselDesigns = ENABLE_CHISEL_DESIGNS.get();
      enableFreeStandingLadders = ENABLE_FREE_STANDING_LADDERS.get();
      enableRoutableFluids = ENABLE_ROUTABLE_FLUIDS.get();
      enableIllumination = ENABLE_ILLUMINATION.get();
      enableOwnership = ENABLE_OWNERSHIP.get();
      slopeSmoothness = SLOPE_SMOOTHNESS.get();
      multiBlockSizeLimit = MULTI_BLOCK_SIZE_LIMIT.get();
      enableTorchWeatherEffects = ENABLE_TORCH_WEATHER_EFFECTS.get();
      enableAlphaPanes = ENABLE_ALPHA_PANES.get();
      enableRailSlopes = ENABLE_RAIL_SLOPES.get();
      enableGarageDoorVoidFill = ENABLE_GARAGE_DOOR_VOID_FILL.get();
      overlayItems.clear();

      for(String item : OVERLAY_ITEMS.get()) {
         overlayItems.add(item);
      }

      coverExceptions.clear();

      for(String item : COVER_EXCEPTIONS.get()) {
         coverExceptions.add(item);
      }

   }

   public static final class BooleanValue {
      boolean value;
      BooleanValue(boolean value) {
         this.value = value;
      }
      public boolean get() {
         return this.value;
      }
   }

   public static final class IntValue {
      int value;
      IntValue(int value) {
         this.value = value;
      }
      public int get() {
         return this.value;
      }
   }

   public static final class DoubleValue {
      double value;
      DoubleValue(double value) {
         this.value = value;
      }
      public double get() {
         return this.value;
      }
   }

   public static final class ConfigValue<T> {
      T value;
      ConfigValue(T value) {
         this.value = value;
      }
      public T get() {
         return this.value;
      }
   }

   public static final class Spec {
   }

   public static final class Builder {
      private final Map<String, Object> values = new LinkedHashMap<>();
      private final Map<String, Object> defaults = new LinkedHashMap<>();

      public Builder push(String name) {
         return this;
      }

      public Builder pop() {
         return this;
      }

      public Builder comment(String comment) {
         return this;
      }

      public BooleanValue define(String name, boolean def) {
         this.defaults.put(name, def);
         BooleanValue value = new BooleanValue(def);
         this.values.put(name, value);
         return value;
      }

      public IntValue defineInRange(String name, int def, int min, int max) {
         this.defaults.put(name, def);
         IntValue value = new IntValue(def);
         this.values.put(name, value);
         return value;
      }

      public DoubleValue defineInRange(String name, double def, double min, double max) {
         this.defaults.put(name, def);
         DoubleValue value = new DoubleValue(def);
         this.values.put(name, value);
         return value;
      }

      public ConfigValue<List<? extends String>> defineList(String name, List<String> def, Predicate<Object> validator) {
         this.defaults.put(name, new ArrayList<>(def));
         ConfigValue<List<? extends String>> value = new ConfigValue<>(new ArrayList<>(def));
         this.values.put(name, value);
         return value;
      }

      public Spec build() {
         Path path = FabricLoader.getInstance().getConfigDir().resolve("carpentersblocks-common.json");
         try {
            if (Files.exists(path)) {
               JsonObject json = new Gson().fromJson(Files.readString(path), JsonObject.class);
               if (json != null) {
                  for(Map.Entry<String, Object> entry : this.values.entrySet()) {
                     if (!json.has(entry.getKey())) {
                        continue;
                     }
                     Object holder = entry.getValue();
                     if (holder instanceof BooleanValue) {
                        ((BooleanValue)holder).value = json.get(entry.getKey()).getAsBoolean();
                     } else if (holder instanceof IntValue) {
                        ((IntValue)holder).value = json.get(entry.getKey()).getAsInt();
                     } else if (holder instanceof DoubleValue) {
                        ((DoubleValue)holder).value = json.get(entry.getKey()).getAsDouble();
                     } else if (holder instanceof ConfigValue) {
                        JsonArray arr = json.getAsJsonArray(entry.getKey());
                        List<String> list = new ArrayList<>();
                        arr.forEach((el) -> list.add(el.getAsString()));
                        ((ConfigValue<List<? extends String>>)holder).value = list;
                     }
                  }
               }
            } else {
               JsonObject json = new JsonObject();
               for(Map.Entry<String, Object> entry : this.defaults.entrySet()) {
                  Object def = entry.getValue();
                  if (def instanceof Boolean) {
                     json.addProperty(entry.getKey(), (Boolean)def);
                  } else if (def instanceof Integer) {
                     json.addProperty(entry.getKey(), (Integer)def);
                  } else if (def instanceof Double) {
                     json.addProperty(entry.getKey(), (Double)def);
                  } else if (def instanceof List) {
                     JsonArray arr = new JsonArray();
                     for(Object o : (List<?>)def) {
                        arr.add(String.valueOf(o));
                     }
                     json.add(entry.getKey(), arr);
                  }
               }
               Files.createDirectories(path.getParent());
               Files.writeString(path, new GsonBuilder().setPrettyPrinting().create().toJson(json));
            }
         } catch (Exception e) {
            // keep defaults
         }
         return new Spec();
      }
   }
}

