package com.hurky.easierrecipes;

import com.hurky.easierrecipes.command.EasierRecipesCommand;
import com.hurky.easierrecipes.config.PluginConfig;
import com.hurky.easierrecipes.gui.RecipeGui;
import com.hurky.easierrecipes.listener.GuiListener;
import com.hurky.easierrecipes.listener.PlayerJoinListener;
import com.hurky.easierrecipes.recipe.RecipeManager;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * EasierRecipes - A Paper plugin that simplifies and modifies selected crafting recipes.
 */
public class EasierRecipesPlugin extends JavaPlugin {

    private PluginConfig pluginConfig;
    private RecipeManager recipeManager;
    private RecipeGui recipeGui;

    @Override
    public void onEnable() {
        // 1. Load configuration
        this.pluginConfig = new PluginConfig(this);

        // 2. Initialize Recipe Manager and cache vanilla recipes
        this.recipeManager = new RecipeManager(this);
        this.recipeManager.cacheVanillaRecipes();
        this.recipeManager.applyAllFromConfig();

        // 3. Initialize GUI
        this.recipeGui = new RecipeGui(this);

        // 4. Register event listeners
        getServer().getPluginManager().registerEvents(new GuiListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);

        // 5. Register command and tab completer
        PluginCommand command = getCommand("easierrecipes");
        if (command != null) {
            EasierRecipesCommand handler = new EasierRecipesCommand(this);
            command.setExecutor(handler);
            command.setTabCompleter(handler);
        }

        // 6. Discover recipes for any players already online (e.g. plugin reload)
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.recipeManager.syncAllRecipes(player);
        }

        getLogger().info("Easier Recipes has been successfully enabled!");
    }

    @Override
    public void onDisable() {
        // Restore vanilla recipes and unregister custom recipes
        if (this.recipeManager != null) {
            this.recipeManager.cleanup();
        }

        getLogger().info("Easier Recipes has been disabled. Vanilla recipes restored.");
    }

    public PluginConfig getPluginConfig() {
        return pluginConfig;
    }

    public RecipeManager getRecipeManager() {
        return recipeManager;
    }

    public RecipeGui getRecipeGui() {
        return recipeGui;
    }
}
