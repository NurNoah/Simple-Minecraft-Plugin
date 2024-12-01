package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FlyCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            // Flugmodus für den Spieler aktivieren/deaktivieren
            player.setAllowFlight(!player.getAllowFlight());
            player.sendMessage(ChatColor.GREEN + "Flugmodus: " + ChatColor.DARK_GREEN + ChatColor.BOLD + (player.getAllowFlight() ? "Aktiviert" : "Deaktiviert"));
            return true;
        }
        return false;
    }
}
