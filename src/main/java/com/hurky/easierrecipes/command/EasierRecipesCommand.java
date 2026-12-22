package com.hurky.easierrecipes.command;

import com.hurky.easierrecipes.EasierRecipesPlugin;
import net.kyori.adventure.text.Component;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Handles the /easierrecipes command (GUI opening & config reload).
 */
public class EasierRecipesCommand implements CommandExecutor, TabCompleter {

    private final EasierRecipesPlugin plugin;

    public EasierRecipesCommand(EasierRecipesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Component prefix = plugin.getPluginConfig().getPrefix();

        if (!sender.hasPermission("easierrecipes.admin")) {
            sender.sendMessage(prefix.append(plugin.getPluginConfig().getNoPermissionMsg()));
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            plugin.getPluginConfig().loadConfig();
            plugin.getRecipeManager().applyAllFromConfig();
            sender.sendMessage(prefix.append(plugin.getPluginConfig().getReloadedMsg()));
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(prefix.append(plugin.getPluginConfig().getOnlyPlayersMsg()));
            return true;
        }

        plugin.getRecipeGui().open(player);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("easierrecipes.admin")) {
            return Collections.emptyList();
        }

        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            if ("reload".startsWith(args[0].toLowerCase())) {
                completions.add("reload");
            }
            return completions;
        }

        return Collections.emptyList();
    }
}
