package com.astryxion.carpentersblocks.util.registry;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.block.Blocks;
public class RecipeRegistry {
   public static void register() {
      net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.SERVER_STARTING.register((server) -> {
         registerRecipes(server.getRecipeManager());
      });
   }
   private static void addRecipe(List<Recipe<?>> recipes, String name, ItemStack result, Object... params) {
      ResourceLocation regName = new ResourceLocation("carpentersblocks", name);
      List<String> pattern = new ArrayList();
      Map<Character, Ingredient> keys = new HashMap();
      int i = 0;

      while(i < params.length && params[i] instanceof String) {
         pattern.add((String)params[i]);
         ++i;
      }

      while(i < params.length) {
         char key = (Character)params[i];
         Object value = params[i + 1];
         keys.put(key, toIngredient(value));
         i += 2;
      }

      int width = ((String)pattern.get(0)).length();
      int height = pattern.size();
      NonNullList<Ingredient> ingredients = NonNullList.withSize(width * height, Ingredient.EMPTY);

      for(int y = 0; y < height; ++y) {
         String row = (String)pattern.get(y);

         for(int x = 0; x < width; ++x) {
            char c = row.charAt(x);
            ingredients.set(x + y * width, c == ' ' ? Ingredient.EMPTY : (Ingredient)keys.getOrDefault(c, Ingredient.EMPTY));
         }
      }

      recipes.add(new ShapedRecipe(regName, "", CraftingBookCategory.MISC, width, height, ingredients, result));
   }

   private static Ingredient toIngredient(Object value) {
      if (value instanceof ItemStack) {
         ItemStack stack = (ItemStack)value;
         if (stack.getItem() == Items.COAL) {
            return Ingredient.of(Items.COAL, Items.CHARCOAL);
         } else if (stack.getItem() == Blocks.WHITE_WOOL.asItem()) {
            return Ingredient.of(ItemTags.WOOL);
         } else {
            return Ingredient.of(stack);
         }
      } else if (value instanceof String) {
         String ore = (String)value;
         if ("stickWood".equals(ore)) {
            return Ingredient.of(Items.STICK);
         } else if ("plankWood".equals(ore)) {
            return Ingredient.of(ItemTags.PLANKS);
         } else if ("blockGlass".equals(ore)) {
            return Ingredient.of(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.GLASS_BLOCKS);
         } else if ("dustRedstone".equals(ore)) {
            return Ingredient.of(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.REDSTONE_DUSTS);
         } else if ("gemLapis".equals(ore)) {
            return Ingredient.of(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.LAPIS);
         } else if ("blockIron".equals(ore)) {
            return Ingredient.of(Blocks.IRON_BLOCK);
         } else if ("ingotIron".equals(ore)) {
            return Ingredient.of(net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags.IRON_INGOTS);
         } else {
            return Ingredient.EMPTY;
         }
      } else if (value instanceof net.minecraft.world.level.block.Block) {
         return Ingredient.of((net.minecraft.world.level.block.Block)value);
      } else {
         return Ingredient.EMPTY;
      }
   }

   public static void registerRecipes(net.minecraft.world.item.crafting.RecipeManager unused) {
      List<Recipe<?>> added = new ArrayList();
      addRecipe(added, "carpenters_block", new ItemStack(BlockRegistry.blockCarpentersBlock, 5), "XXX", "XYX", "XXX", 'X', "stickWood", 'Y', "plankWood");
      if (BlockRegistry.enableBarrier) {
         addRecipe(added, "carpenters_barrier", new ItemStack(BlockRegistry.blockCarpentersBarrier, 2), " Y ", "XYX", 'X', "stickWood", 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableButton) {
         addRecipe(added, "carpenters_button", new ItemStack(BlockRegistry.blockCarpentersButton, 1), "X", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableCollapsibleBlock) {
         addRecipe(added, "carpenters_collapsible_block", new ItemStack(BlockRegistry.blockCarpentersCollapsibleBlock, 9), "XXX", "XXX", "XXX", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableDaylightSensor) {
         addRecipe(added, "carpenters_daylight_sensor", new ItemStack(BlockRegistry.blockCarpentersDaylightSensor, 1), "WWW", "XYX", "ZZZ", 'W', "blockGlass", 'X', "dustRedstone", 'Y', "gemLapis", 'Z', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableFlowerPot) {
         addRecipe(added, "carpenters_flower_pot", new ItemStack(BlockRegistry.blockCarpentersFlowerPot, 1), "X X", " X ", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableGarageDoor) {
         addRecipe(added, "carpenters_garage_door", new ItemStack(BlockRegistry.blockCarpentersGarageDoor, 8), "XXX", "X X", "XXX", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableGate) {
         addRecipe(added, "carpenters_gate", new ItemStack(BlockRegistry.blockCarpentersGate, 1), "XYX", "XYX", 'X', "stickWood", 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableHatch) {
         addRecipe(added, "carpenters_hatch", new ItemStack(BlockRegistry.blockCarpentersHatch, 2), "XXX", "XXX", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableLadder) {
         addRecipe(added, "carpenters_ladder", new ItemStack(BlockRegistry.blockCarpentersLadder, 4), "X X", "XXX", "X X", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableLever) {
         addRecipe(added, "carpenters_lever", new ItemStack(BlockRegistry.blockCarpentersLever, 1), "X", "Y", 'X', "stickWood", 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enablePressurePlate) {
         addRecipe(added, "carpenters_pressure_plate", new ItemStack(BlockRegistry.blockCarpentersPressurePlate, 1), "XX", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableSafe) {
         addRecipe(added, "carpenters_safe", new ItemStack(BlockRegistry.blockCarpentersSafe, 1), "XXX", "XYX", "XZX", 'X', BlockRegistry.blockCarpentersBlock, 'Y', "blockIron", 'Z', "dustRedstone");
      }

      if (BlockRegistry.enableSlope) {
         addRecipe(added, "carpenters_slope", new ItemStack(BlockRegistry.blockCarpentersSlope, 6), "  X", " XY", "XYY", 'X', "stickWood", 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableStairs) {
         addRecipe(added, "carpenters_stairs", new ItemStack(BlockRegistry.blockCarpentersStairs, 4), "  X", " XX", "XXX", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableTorch) {
         addRecipe(added, "carpenters_torch", new ItemStack(BlockRegistry.blockCarpentersTorch, 8), "X", "Y", 'X', new ItemStack(Items.COAL, 1), 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (ItemRegistry.enableHammer) {
         addRecipe(added, "carpenters_hammer", new ItemStack(ItemRegistry.itemCarpentersHammer, 1), "XX ", " YX", " Y ", 'X', "ingotIron", 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (ItemRegistry.enableChisel) {
         addRecipe(added, "carpenters_chisel", new ItemStack(ItemRegistry.itemCarpentersChisel, 1), "X", "Y", 'X', "ingotIron", 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (ItemRegistry.enableTile) {
         addRecipe(added, "carpenters_tile", new ItemStack(ItemRegistry.itemCarpentersTile, 12), "XXX", "YYY", 'X', Blocks.TERRACOTTA, 'Y', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableDoor) {
         addRecipe(added, "carpenters_door", new ItemStack(ItemRegistry.itemCarpentersDoor, 1), "XX", "XX", "XX", 'X', BlockRegistry.blockCarpentersBlock);
      }

      if (BlockRegistry.enableBed) {
         addRecipe(added, "carpenters_bed", new ItemStack(ItemRegistry.itemCarpentersBed, 1), "XXX", "YYY", 'X', new ItemStack(Blocks.WHITE_WOOL, 1), 'Y', BlockRegistry.blockCarpentersBlock);
      }

      net.minecraft.world.item.crafting.RecipeManager manager = unused;

      try {
         Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> recipes = null;
         Map<ResourceLocation, Recipe<?>> byName = null;

         for(Field field : net.minecraft.world.item.crafting.RecipeManager.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(manager);
            if (value instanceof Map) {
               Map<?, ?> map = (Map<?, ?>)value;
               if (!map.isEmpty()) {
                  Object firstKey = map.keySet().iterator().next();
                  if (firstKey instanceof RecipeType) {
                     recipes = (Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>>)value;
                  } else if (firstKey instanceof ResourceLocation) {
                     byName = (Map<ResourceLocation, Recipe<?>>)value;
                  }
               } else if (recipes == null) {
                  recipes = (Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>>)value;
               } else if (byName == null) {
                  byName = (Map<ResourceLocation, Recipe<?>>)value;
               }
            }
         }

         if (recipes != null) {
            recipes = new HashMap(recipes);
            if (byName != null) {
               byName = new HashMap(byName);
            }

            Map<ResourceLocation, Recipe<?>> crafting = new HashMap((Map)recipes.getOrDefault(RecipeType.CRAFTING, new HashMap()));

            for(Recipe<?> recipe : added) {
               crafting.put(recipe.getId(), recipe);
               if (byName != null) {
                  byName.put(recipe.getId(), recipe);
               }
            }

            recipes.put(RecipeType.CRAFTING, crafting);

            for(Field field : net.minecraft.world.item.crafting.RecipeManager.class.getDeclaredFields()) {
               field.setAccessible(true);
               Object value = field.get(manager);
               if (value instanceof Map) {
                  Map<?, ?> map = (Map<?, ?>)value;
                  if (!map.isEmpty() && map.keySet().iterator().next() instanceof RecipeType) {
                     field.set(manager, recipes);
                  } else if (byName != null && (map.isEmpty() || map.keySet().iterator().next() instanceof ResourceLocation)) {
                     field.set(manager, byName);
                  }
               }
            }
         }
      } catch (Exception e) {
         e.printStackTrace();
      }

   }
}

