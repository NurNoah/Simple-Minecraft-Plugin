package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class DayCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;

            player.getWorld().setTime(1000);
            sender.sendMessage(ChatColor.GREEN + "Es ist nun Wieder " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Tag");

            return true;
        }
        return false;
    }
}
