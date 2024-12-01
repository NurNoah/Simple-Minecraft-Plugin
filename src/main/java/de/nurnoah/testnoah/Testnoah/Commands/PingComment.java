package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PingComment implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;

            int ping = player.getPing();

            sender.sendMessage(ChatColor.GREEN + "Dein Ping ist: " + ChatColor.DARK_GREEN + ChatColor.BOLD + ping);
            return true;
        }
        return false;
    }
}
