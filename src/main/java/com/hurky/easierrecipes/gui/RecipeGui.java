package com.hurky.easierrecipes.gui;

import com.hurky.easierrecipes.EasierRecipesPlugin;
import com.hurky.easierrecipes.recipe.RecipeType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles creation and updating of the 27-slot Easier Recipes configuration GUI.
 */
public class RecipeGui {

    public static final int GUI_SIZE = 27;
    public static final Component GUI_TITLE = Component.text("Easier Recipes", NamedTextColor.DARK_GRAY);

    private final EasierRecipesPlugin plugin;

    public RecipeGui(EasierRecipesPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Opens the recipe configuration GUI for the specified player.
     *
     * @param player the player to show the GUI to
     */
    public void open(Player player) {
        RecipeGuiHolder holder = new RecipeGuiHolder();
        Inventory inventory = Bukkit.createInventory(holder, GUI_SIZE, GUI_TITLE);
        holder.setInventory(inventory);

        // Fill background borders
        ItemStack borderPane = createBorderItem();
        for (int i = 0; i < GUI_SIZE; i++) {
            inventory.setItem(i, borderPane);
        }

        // Place recipe toggle items in slots 10 - 16
        for (RecipeType type : RecipeType.values()) {
            boolean enabled = plugin.getPluginConfig().isRecipeEnabled(type.getConfigKey());
            inventory.setItem(type.getGuiSlot(), createRecipeItem(type, enabled));
        }

        player.openInventory(inventory);
    }

    /**
     * Updates an individual recipe slot in the inventory.
     *
     * @param inventory the GUI inventory
     * @param type      the recipe type to update
     * @param enabled   the new state
     */
    public void updateSlot(Inventory inventory, RecipeType type, boolean enabled) {
        inventory.setItem(type.getGuiSlot(), createRecipeItem(type, enabled));
    }

    /**
     * Builds the ItemStack representation for a recipe button.
     *
     * @param type    the recipe type
     * @param enabled whether the recipe is currently active
     * @return formatted ItemStack
     */
    public ItemStack createRecipeItem(RecipeType type, boolean enabled) {
        ItemStack item = new ItemStack(type.getIcon(), 1);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }

        // Title: Gold Bold
        meta.displayName(Component.text(type.getDisplayName(), NamedTextColor.GOLD, TextDecoration.BOLD)
                .decoration(TextDecoration.ITALIC, false));

        List<Component> lore = new ArrayList<>();
        lore.add(Component.text("Recipe Toggle", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false));
        lore.add(Component.empty());

        if (enabled) {
            lore.add(Component.text("Status: ", NamedTextColor.GRAY)
                    .append(Component.text("✔ ENABLED", NamedTextColor.GREEN, TextDecoration.BOLD))
                    .decoration(TextDecoration.ITALIC, false));
        } else {
            lore.add(Component.text("Status: ", NamedTextColor.GRAY)
                    .append(Component.text("✖ DISABLED", NamedTextColor.RED, TextDecoration.BOLD))
                    .decoration(TextDecoration.ITALIC, false));
        }

        lore.add(Component.empty());
        for (Component desc : type.getRecipeDescription()) {
            lore.add(desc.decoration(TextDecoration.ITALIC, false));
        }
        lore.add(Component.empty());
        lore.add(Component.text("▶ Click to toggle", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false));

        meta.lore(lore);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        item.setItemMeta(meta);
        return item;
    }

    /**
     * Creates a decorative gray stained-glass pane filler item.
     */
    private ItemStack createBorderItem() {
        ItemStack pane = new ItemStack(Material.GRAY_STAINED_GLASS_PANE, 1);
        ItemMeta meta = pane.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.empty());
            pane.setItemMeta(meta);
        }
        return pane;
    }
}
