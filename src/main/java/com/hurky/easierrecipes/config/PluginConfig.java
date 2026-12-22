package com.hurky.easierrecipes.config;

import com.hurky.easierrecipes.EasierRecipesPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles loading, caching, and updating configuration values for Easier Recipes.
 */
public class PluginConfig {

    private final EasierRecipesPlugin plugin;
    private final Map<String, Boolean> recipeStates = new HashMap<>();

    private static final Component PREFIX = parseColors("&8[&6Easier Recipes&8] &7");
    private Component noPermissionMsg;
    private Component reloadedMsg;
    private Component onlyPlayersMsg;

    public PluginConfig(EasierRecipesPlugin plugin) {
        this.plugin = plugin;
        loadConfig();
    }

    /**
     * Loads or reloads the configuration from disk.
     */
    public void loadConfig() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        FileConfiguration config = plugin.getConfig();

        recipeStates.clear();
        if (config.isConfigurationSection("recipes")) {
            for (String key : config.getConfigurationSection("recipes").getKeys(false)) {
                recipeStates.put(key, config.getBoolean("recipes." + key));
            }
        }

        noPermissionMsg = parseColors(config.getString("messages.no-permission", "&cYou do not have permission to use this command."));
        reloadedMsg = parseColors(config.getString("messages.reloaded", "&aConfiguration reloaded and recipes updated successfully."));
        onlyPlayersMsg = parseColors(config.getString("messages.only-players", "&cThis command can only be used by players."));
    }

    /**
     * Checks if a specific recipe is enabled in configuration.
     *
     * @param configKey the key used in config.yml (e.g. "golden-apple")
     * @return true if enabled, false otherwise
     */
    public boolean isRecipeEnabled(String configKey) {
        return recipeStates.getOrDefault(configKey, false);
    }

    /**
     * Updates the status of a recipe in memory and saves it to disk.
     *
     * @param configKey the key used in config.yml
     * @param enabled   the new state
     */
    public void setRecipeEnabled(String configKey, boolean enabled) {
        recipeStates.put(configKey, enabled);
        plugin.getConfig().set("recipes." + configKey, enabled);
        plugin.saveConfig();
    }

    public Component getPrefix() {
        return PREFIX;
    }

    public Component getNoPermissionMsg() {
        return noPermissionMsg;
    }

    public Component getReloadedMsg() {
        return reloadedMsg;
    }

    public Component getOnlyPlayersMsg() {
        return onlyPlayersMsg;
    }

    public static Component parseColors(String legacyText) {
        if (legacyText == null) {
            return Component.empty();
        }
        return LegacyComponentSerializer.legacyAmpersand().deserialize(legacyText);
    }
}
