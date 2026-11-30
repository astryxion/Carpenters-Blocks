package com.astryxion.carpentersblocks.util.registry;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.level.block.Blocks;
public class RecipeRegistry {
   public static void register() {
      net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.SERVER_STARTING.register((server) -> {
         registerRecipes(server.getRecipeManager());
      });
      net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
         if (success) {
            registerRecipes(server.getRecipeManager());
         }
      });
   }
   private static void addRecipe(List<RecipeHolder<?>> recipes, String name, ItemStack result, Object... params) {
      Identifier regName = Identifier.fromNamespaceAndPath("carpentersblocks", name);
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

      recipes.add(new RecipeHolder<>(ResourceKey.create(Registries.RECIPE, regName), new ShapedRecipe(new Recipe.CommonInfo(true), new CraftingRecipe.CraftingBookInfo(CraftingBookCategory.MISC, ""), ShapedRecipePattern.of(keys, pattern), ItemStackTemplate.fromNonEmptyStack(result))));
   }

   private static Ingredient emptyIngredient() {
      return Ingredient.of(Items.STICK);
   }

   private static Ingredient ofTag(TagKey<Item> tag) {
      return Ingredient.of(BuiltInRegistries.ITEM.get(tag).map((holders) -> (HolderSet<Item>)holders).orElseGet(() -> HolderSet.direct(Items.STICK.builtInRegistryHolder())));
   }

   private static Ingredient toIngredient(Object value) {
      if (value instanceof ItemStack) {
         ItemStack stack = (ItemStack)value;
         if (stack.getItem() == Items.COAL) {
            return Ingredient.of(Items.COAL, Items.CHARCOAL);
         } else if (stack.getItem() == Blocks.WOOL.pick(net.minecraft.world.item.DyeColor.WHITE).asItem()) {
            return ofTag(ItemTags.WOOL);
         } else {
            return Ingredient.of(stack.getItem());
         }
      } else if (value instanceof String) {
         String ore = (String)value;
         if ("stickWood".equals(ore)) {
            return Ingredient.of(Items.STICK);
         } else if ("plankWood".equals(ore)) {
            return ofTag(ItemTags.PLANKS);
         } else if ("blockGlass".equals(ore)) {
            return ofTag(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.GLASS_BLOCKS);
         } else if ("dustRedstone".equals(ore)) {
            return ofTag(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.REDSTONE_DUSTS);
         } else if ("gemLapis".equals(ore)) {
            return ofTag(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.LAPIS_GEMS);
         } else if ("blockIron".equals(ore)) {
            return Ingredient.of(Blocks.IRON_BLOCK);
         } else if ("ingotIron".equals(ore)) {
            return ofTag(net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.IRON_INGOTS);
         } else {
            return emptyIngredient();
         }
      } else if (value instanceof net.minecraft.world.level.block.Block) {
         return Ingredient.of((net.minecraft.world.level.block.Block)value);
      } else {
         return emptyIngredient();
      }
   }

   public static void registerRecipes(net.minecraft.world.item.crafting.RecipeManager unused) {
      List<RecipeHolder<?>> added = new ArrayList();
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
         addRecipe(added, "carpenters_bed", new ItemStack(ItemRegistry.itemCarpentersBed, 1), "XXX", "YYY", 'X', new ItemStack(Blocks.WOOL.pick(net.minecraft.world.item.DyeColor.WHITE), 1), 'Y', BlockRegistry.blockCarpentersBlock);
      }

      injectIntoRecipeManager(unused, added);
   }

   private static void injectIntoRecipeManager(net.minecraft.world.item.crafting.RecipeManager manager, List<RecipeHolder<?>> added) {
      try {
         List<RecipeHolder<?>> all = new ArrayList();
         try {
            for(Object o : manager.getRecipes()) {
               if (o instanceof RecipeHolder) {
                  all.add((RecipeHolder<?>)o);
               }
            }
         } catch (Throwable t) {
            try {
               Object recipeMap = manager.getClass().getMethod("recipeMap").invoke(manager);
               for(Object o : (java.util.Collection)recipeMap.getClass().getMethod("values").invoke(recipeMap)) {
                  if (o instanceof RecipeHolder) {
                     all.add((RecipeHolder<?>)o);
                  }
               }
            } catch (Throwable t2) {
            }
         }

         boolean hadExisting = !all.isEmpty();
         java.util.Set<Object> existingIds = new java.util.HashSet();
         for(RecipeHolder<?> holder : all) {
            existingIds.add(holder.id());
         }
         List<RecipeHolder<?>> toAdd = new ArrayList();
         for(RecipeHolder<?> holder : added) {
            if (!existingIds.contains(holder.id())) {
               toAdd.add(holder);
            }
         }
         if (toAdd.isEmpty()) {
            return;
         }
         added = toAdd;
         if (hadExisting) {
            all.addAll(toAdd);
            try {
               manager.getClass().getMethod("replaceRecipes", Iterable.class).invoke(manager, all);
               return;
            } catch (NoSuchMethodException ignored) {
            }
         }

         try {
            Class<?> recipeMapClass = Class.forName("net.minecraft.world.item.crafting.RecipeMap");
            java.lang.reflect.Method create = recipeMapClass.getMethod("create", Iterable.class);
            Object created = create.invoke((Object)null, all);
            java.lang.invoke.MethodHandles.Lookup lookup = java.lang.invoke.MethodHandles.privateLookupIn(net.minecraft.world.item.crafting.RecipeManager.class, java.lang.invoke.MethodHandles.lookup());
            for(Field field : net.minecraft.world.item.crafting.RecipeManager.class.getDeclaredFields()) {
               if (recipeMapClass.isAssignableFrom(field.getType())) {
                  java.lang.invoke.VarHandle handle = lookup.findVarHandle(net.minecraft.world.item.crafting.RecipeManager.class, field.getName(), field.getType());
                  handle.set(manager, created);
                  return;
               }
            }
         } catch (Throwable t) {
         }

         Map<Object, Object> byName = null;
         Map<Object, Map<Object, Object>> recipesByType = null;
         for(Field field : net.minecraft.world.item.crafting.RecipeManager.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(manager);
            if (value instanceof Map) {
               Map<?, ?> map = (Map<?, ?>)value;
               if (!map.isEmpty()) {
                  Object firstKey = map.keySet().iterator().next();
                  Object firstVal = map.values().iterator().next();
                  if (firstKey instanceof RecipeType && firstVal instanceof Map) {
                     recipesByType = (Map<Object, Map<Object, Object>>)value;
                  } else if (firstVal instanceof RecipeHolder) {
                     byName = (Map<Object, Object>)value;
                  }
               }
            }
         }

         if (byName != null) {
            byName = new HashMap(byName);
            for(RecipeHolder<?> holder : added) {
               byName.put(holder.id(), holder);
            }
            for(Field field : net.minecraft.world.item.crafting.RecipeManager.class.getDeclaredFields()) {
               field.setAccessible(true);
               Object value = field.get(manager);
               if (value instanceof Map) {
                  Map<?, ?> map = (Map<?, ?>)value;
                  if (!map.isEmpty() && map.values().iterator().next() instanceof RecipeHolder && !(map.keySet().iterator().next() instanceof RecipeType)) {
                     field.set(manager, byName);
                  }
               }
            }
         }

         if (recipesByType != null) {
            recipesByType = new HashMap(recipesByType);
            Map<Object, Object> crafting = new HashMap((Map)recipesByType.getOrDefault(RecipeType.CRAFTING, new HashMap()));
            for(RecipeHolder<?> holder : added) {
               crafting.put(holder.id(), holder);
            }
            recipesByType.put(RecipeType.CRAFTING, crafting);
            for(Field field : net.minecraft.world.item.crafting.RecipeManager.class.getDeclaredFields()) {
               field.setAccessible(true);
               Object value = field.get(manager);
               if (value instanceof Map) {
                  Map<?, ?> map = (Map<?, ?>)value;
                  if (!map.isEmpty() && map.keySet().iterator().next() instanceof RecipeType) {
                     field.set(manager, recipesByType);
                  }
               }
            }
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
