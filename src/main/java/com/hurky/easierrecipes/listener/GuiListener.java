package com.hurky.easierrecipes.listener;

import com.hurky.easierrecipes.EasierRecipesPlugin;
import com.hurky.easierrecipes.gui.RecipeGuiHolder;
import com.hurky.easierrecipes.recipe.RecipeType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

/**
 * Listens for inventory click and drag events to protect the GUI
 * and handle recipe toggle interactions.
 */
public class GuiListener implements Listener {

    private final EasierRecipesPlugin plugin;

    public GuiListener(EasierRecipesPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof RecipeGuiHolder)) {
            return;
        }

        // Always cancel clicks inside or interacting with the Easier Recipes GUI
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        // Only handle clicks in the top inventory (the GUI itself)
        if (event.getClickedInventory() == null || event.getClickedInventory().getHolder() != event.getInventory().getHolder()) {
            return;
        }

        int slot = event.getSlot();
        RecipeType type = RecipeType.fromSlot(slot);
        if (type == null) {
            return;
        }

        // Toggle state
        boolean current = plugin.getPluginConfig().isRecipeEnabled(type.getConfigKey());
        boolean newState = !current;

        plugin.getPluginConfig().setRecipeEnabled(type.getConfigKey(), newState);
        plugin.getRecipeManager().applyRecipeState(type, newState);
        plugin.getRecipeGui().updateSlot(event.getInventory(), type, newState);

        // Feedback sound and chat message
        player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 0.6f, newState ? 1.2f : 0.8f);

        Component feedback = plugin.getPluginConfig().getPrefix()
                .append(Component.text(type.getDisplayName(), NamedTextColor.WHITE))
                .append(newState
                        ? Component.text(" has been enabled.", NamedTextColor.GREEN)
                        : Component.text(" has been disabled.", NamedTextColor.RED));
        player.sendMessage(feedback);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryDrag(InventoryDragEvent event) {
        if (event.getInventory().getHolder() instanceof RecipeGuiHolder) {
            event.setCancelled(true);
        }
    }
}
