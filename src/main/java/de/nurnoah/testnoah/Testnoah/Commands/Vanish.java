package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Vanish implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            player.setInvisible(!player.isInvisible());
            player.sendMessage(ChatColor.GREEN + "Unsichtbarkeit: " + ChatColor.DARK_GREEN + ChatColor.BOLD + (player.getAllowFlight() ? "Aktiviert" : "Deaktiviert"));
            return true;
        }
        return false;
    }
}
