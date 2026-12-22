package com.hurky.easierrecipes.recipe;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.plugin.Plugin;

import java.util.List;

/**
 * Defines each customizable recipe, its GUI representation, and recipe construction logic.
 */
public enum RecipeType {

    GOLDEN_APPLE(
            "golden-apple",
            "Golden Apple",
            Material.GOLDEN_APPLE,
            10,
            "custom_golden_apple",
            NamespacedKey.minecraft("golden_apple"),
            true
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapedRecipe recipe = new ShapedRecipe(key, new ItemStack(Material.GOLDEN_APPLE, 1));
            recipe.shape(" G ", "GAG", " G ");
            recipe.setIngredient('G', Material.GOLD_INGOT);
            recipe.setIngredient('A', Material.APPLE);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Shape: ", NamedTextColor.GRAY).append(Component.text("Cross of 4 Gold Ingots", NamedTextColor.WHITE)),
                    Component.text("Center: ", NamedTextColor.GRAY).append(Component.text("1 Apple", NamedTextColor.WHITE)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("1 Golden Apple", NamedTextColor.WHITE))
            );
        }
    },

    COBWEB(
            "cobweb",
            "Cobweb",
            Material.COBWEB,
            11,
            "custom_cobweb",
            null,
            false
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapedRecipe recipe = new ShapedRecipe(key, new ItemStack(Material.COBWEB, 1));
            recipe.shape("S S", " S ", "S S");
            recipe.setIngredient('S', Material.STRING);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Shape: ", NamedTextColor.GRAY).append(Component.text("X-Pattern (5 Strings)", NamedTextColor.WHITE)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("1 Cobweb", NamedTextColor.WHITE)),
                    Component.text("Vanilla: ", NamedTextColor.GRAY).append(Component.text("None (New Recipe)", NamedTextColor.DARK_GRAY))
            );
        }
    },

    ANVIL(
            "anvil",
            "Anvil",
            Material.ANVIL,
            12,
            "custom_anvil",
            NamespacedKey.minecraft("anvil"),
            true
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapedRecipe recipe = new ShapedRecipe(key, new ItemStack(Material.ANVIL, 1));
            recipe.shape("EEE", " E ", "EEE");
            recipe.setIngredient('E', Material.IRON_INGOT);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Shape: ", NamedTextColor.GRAY).append(Component.text("I-Pattern (7 Iron Ingots)", NamedTextColor.WHITE)),
                    Component.text("Cost: ", NamedTextColor.GRAY).append(Component.text("7 Ingots ", NamedTextColor.WHITE)).append(Component.text("(instead of 31)", NamedTextColor.DARK_GRAY)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("1 Anvil", NamedTextColor.WHITE))
            );
        }
    },

    ENDER_CHEST(
            "ender-chest",
            "Ender Chest",
            Material.ENDER_CHEST,
            13,
            "custom_ender_chest",
            NamespacedKey.minecraft("ender_chest"),
            true
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapedRecipe recipe = new ShapedRecipe(key, new ItemStack(Material.ENDER_CHEST, 1));
            recipe.shape(" O ", "OPO", " O ");
            recipe.setIngredient('O', Material.OBSIDIAN);
            recipe.setIngredient('P', Material.ENDER_PEARL);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Shape: ", NamedTextColor.GRAY).append(Component.text("Cross of 4 Obsidian", NamedTextColor.WHITE)),
                    Component.text("Center: ", NamedTextColor.GRAY).append(Component.text("1 Ender Pearl ", NamedTextColor.WHITE)).append(Component.text("(no blaze powder)", NamedTextColor.DARK_GRAY)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("1 Ender Chest", NamedTextColor.WHITE))
            );
        }
    },

    NETHERITE_INGOT(
            "netherite-ingot",
            "Netherite Ingot",
            Material.NETHERITE_INGOT,
            14,
            "custom_netherite_ingot",
            NamespacedKey.minecraft("netherite_ingot"),
            true
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapelessRecipe recipe = new ShapelessRecipe(key, new ItemStack(Material.NETHERITE_INGOT, 1));
            recipe.addIngredient(2, Material.GOLD_INGOT);
            recipe.addIngredient(2, Material.NETHERITE_SCRAP);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Type: ", NamedTextColor.GRAY).append(Component.text("Shapeless", NamedTextColor.WHITE)),
                    Component.text("Ingredients: ", NamedTextColor.GRAY).append(Component.text("2 Gold Ingots + 2 Netherite Scrap", NamedTextColor.WHITE)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("1 Netherite Ingot", NamedTextColor.WHITE))
            );
        }
    },

    SHULKER(
            "shulker",
            "Shulker Box",
            Material.SHULKER_BOX,
            15,
            "custom_shulker_box",
            null,
            false // Vanilla shell+chest remains active
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapedRecipe recipe = new ShapedRecipe(key, new ItemStack(Material.SHULKER_BOX, 1));
            recipe.shape("DOD", "OCO", "DOD");
            recipe.setIngredient('D', Material.DIAMOND_BLOCK);
            recipe.setIngredient('O', Material.OBSIDIAN);
            recipe.setIngredient('C', Material.CHEST);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Shape: ", NamedTextColor.GRAY).append(Component.text("4 Diamond Blocks + 4 Obsidian", NamedTextColor.WHITE)),
                    Component.text("Center: ", NamedTextColor.GRAY).append(Component.text("1 Chest", NamedTextColor.WHITE)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("1 Shulker Box", NamedTextColor.WHITE)),
                    Component.text("Vanilla Recipe: ", NamedTextColor.GRAY).append(Component.text("Remains Active", NamedTextColor.GREEN))
            );
        }
    },

    WIND_CHARGES(
            "wind-charges",
            "Wind Charges",
            Material.WIND_CHARGE,
            16,
            "custom_wind_charges",
            NamespacedKey.minecraft("wind_charge"),
            true
    ) {
        @Override
        public Recipe createRecipe(Plugin plugin) {
            NamespacedKey key = new NamespacedKey(plugin, getCustomKeyName());
            ShapelessRecipe recipe = new ShapelessRecipe(key, new ItemStack(Material.WIND_CHARGE, 8));
            recipe.addIngredient(1, Material.BREEZE_ROD);
            return recipe;
        }

        @Override
        public List<Component> getRecipeDescription() {
            return List.of(
                    Component.text("Type: ", NamedTextColor.GRAY).append(Component.text("Shapeless", NamedTextColor.WHITE)),
                    Component.text("Ingredients: ", NamedTextColor.GRAY).append(Component.text("1 Breeze Rod", NamedTextColor.WHITE)),
                    Component.text("Result: ", NamedTextColor.GRAY).append(Component.text("8 Wind Charges ", NamedTextColor.WHITE)).append(Component.text("(vanilla: 4)", NamedTextColor.DARK_GRAY))
            );
        }
    };

    private final String configKey;
    private final String displayName;
    private final Material icon;
    private final int guiSlot;
    private final String customKeyName;
    private final NamespacedKey vanillaKey;
    private final boolean replacesVanilla;

    RecipeType(String configKey, String displayName, Material icon, int guiSlot,
               String customKeyName, NamespacedKey vanillaKey, boolean replacesVanilla) {
        this.configKey = configKey;
        this.displayName = displayName;
        this.icon = icon;
        this.guiSlot = guiSlot;
        this.customKeyName = customKeyName;
        this.vanillaKey = vanillaKey;
        this.replacesVanilla = replacesVanilla;
    }

    public String getConfigKey() {
        return configKey;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Material getIcon() {
        return icon;
    }

    public int getGuiSlot() {
        return guiSlot;
    }

    public String getCustomKeyName() {
        return customKeyName;
    }

    public NamespacedKey getCustomKey(Plugin plugin) {
        return new NamespacedKey(plugin, customKeyName);
    }

    public NamespacedKey getVanillaKey() {
        return vanillaKey;
    }

    public boolean replacesVanilla() {
        return replacesVanilla;
    }

    public abstract Recipe createRecipe(Plugin plugin);

    public abstract List<Component> getRecipeDescription();

    public static RecipeType fromSlot(int slot) {
        for (RecipeType type : values()) {
            if (type.guiSlot == slot) {
                return type;
            }
        }
        return null;
    }

    public static RecipeType fromConfigKey(String key) {
        for (RecipeType type : values()) {
            if (type.configKey.equalsIgnoreCase(key)) {
                return type;
            }
        }
        return null;
    }
}
