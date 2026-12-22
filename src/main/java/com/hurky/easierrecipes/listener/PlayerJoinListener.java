package com.hurky.easierrecipes.listener;

import com.hurky.easierrecipes.EasierRecipesPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * Listens for players joining the server to update their recipe book discoveries.
 */
public class PlayerJoinListener implements Listener {

    private final EasierRecipesPlugin plugin;

    public PlayerJoinListener(EasierRecipesPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Unlock all enabled custom recipes and undiscover replaced vanilla recipes
        plugin.getRecipeManager().syncAllRecipes(event.getPlayer());
    }
}
