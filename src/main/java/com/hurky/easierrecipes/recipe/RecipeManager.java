package com.hurky.easierrecipes.recipe;

import com.hurky.easierrecipes.EasierRecipesPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Recipe;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;

/**
 * Manages caching vanilla recipes, registering/unregistering custom recipes,
 * and synchronizing recipes in players' recipe books.
 */
public class RecipeManager {

    private final EasierRecipesPlugin plugin;
    private final Map<NamespacedKey, Recipe> vanillaCache = new HashMap<>();

    public RecipeManager(EasierRecipesPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Finds and caches vanilla recipes that might be replaced by the plugin.
     * Must be called during plugin startup before removing any vanilla recipes.
     */
    public void cacheVanillaRecipes() {
        vanillaCache.clear();
        Iterator<Recipe> it = Bukkit.recipeIterator();

        while (it.hasNext()) {
            Recipe recipe = it.next();
            if (recipe instanceof Keyed keyed) {
                NamespacedKey key = keyed.getKey();
                for (RecipeType type : RecipeType.values()) {
                    if (type.replacesVanilla() && type.getVanillaKey() != null && type.getVanillaKey().equals(key)) {
                        vanillaCache.put(key, recipe);
                        plugin.getLogger().info("Cached vanilla recipe: " + key);
                    }
                }
            }
        }
    }

    /**
     * Initializes all recipes based on current configuration.
     */
    public void applyAllFromConfig() {
        for (RecipeType type : RecipeType.values()) {
            boolean enabled = plugin.getPluginConfig().isRecipeEnabled(type.getConfigKey());
            applyRecipeState(type, enabled);
        }
    }

    /**
     * Applies the state (enabled or disabled) for a specific recipe type.
     *
     * @param type    the recipe type
     * @param enabled true to enable custom recipe, false to restore vanilla recipe
     */
    public void applyRecipeState(RecipeType type, boolean enabled) {
        NamespacedKey customKey = type.getCustomKey(plugin);

        try {
            if (enabled) {
                // If this recipe replaces a vanilla one, remove vanilla first
                if (type.replacesVanilla() && type.getVanillaKey() != null) {
                    Bukkit.removeRecipe(type.getVanillaKey());
                }

                // Remove custom if it was already registered, then add
                Bukkit.removeRecipe(customKey);
                Bukkit.addRecipe(type.createRecipe(plugin));
            } else {
                // Remove custom recipe
                Bukkit.removeRecipe(customKey);

                // If this replaced a vanilla recipe, restore vanilla from cache
                if (type.replacesVanilla() && type.getVanillaKey() != null) {
                    Recipe vanillaRecipe = vanillaCache.get(type.getVanillaKey());
                    if (vanillaRecipe != null) {
                        Bukkit.removeRecipe(type.getVanillaKey());
                        Bukkit.addRecipe(vanillaRecipe);
                    }
                }
            }
        } catch (Exception e) {
            plugin.getLogger().log(Level.WARNING, "Failed to update recipe " + type.name() + ": " + e.getMessage(), e);
        }

        // Update recipe books for all currently online players
        syncRecipeBookForOnlinePlayers(type, enabled);
    }

    /**
     * Synchronizes a recipe in the recipe books of all online players.
     */
    public void syncRecipeBookForOnlinePlayers(RecipeType type, boolean enabled) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            syncRecipeBook(player, type, enabled);
        }
    }

    /**
     * Synchronizes all active and inactive recipes in a player's recipe book (e.g. on join).
     */
    public void syncAllRecipes(Player player) {
        for (RecipeType type : RecipeType.values()) {
            boolean enabled = plugin.getPluginConfig().isRecipeEnabled(type.getConfigKey());
            syncRecipeBook(player, type, enabled);
        }
    }

    /**
     * Synchronizes a specific recipe for a specific player.
     */
    public void syncRecipeBook(Player player, RecipeType type, boolean enabled) {
        NamespacedKey customKey = type.getCustomKey(plugin);

        if (enabled) {
            player.discoverRecipe(customKey);
            if (type.replacesVanilla() && type.getVanillaKey() != null) {
                player.undiscoverRecipe(type.getVanillaKey());
            }
        } else {
            player.undiscoverRecipe(customKey);
            if (type.replacesVanilla() && type.getVanillaKey() != null) {
                player.discoverRecipe(type.getVanillaKey());
            }
        }
    }

    /**
     * Clean up when plugin is disabled: removes all custom recipes and restores vanilla recipes.
     */
    public void cleanup() {
        for (RecipeType type : RecipeType.values()) {
            try {
                // Remove custom recipe
                Bukkit.removeRecipe(type.getCustomKey(plugin));

                // Restore vanilla if replaced
                if (type.replacesVanilla() && type.getVanillaKey() != null) {
                    Recipe vanillaRecipe = vanillaCache.get(type.getVanillaKey());
                    if (vanillaRecipe != null) {
                        Bukkit.removeRecipe(type.getVanillaKey());
                        Bukkit.addRecipe(vanillaRecipe);
                    }
                }
            } catch (Exception e) {
                plugin.getLogger().log(Level.WARNING, "Error restoring recipe " + type.name() + " during shutdown: " + e.getMessage());
            }
        }
    }
}
