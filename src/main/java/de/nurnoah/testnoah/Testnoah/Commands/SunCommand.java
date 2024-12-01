package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SunCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;

            player.getWorld().setStorm(false);
            sender.sendMessage(ChatColor.GREEN + "Wetter ist nun " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Sonnenschein");

            return true;
        }
        return false;
    }
}
