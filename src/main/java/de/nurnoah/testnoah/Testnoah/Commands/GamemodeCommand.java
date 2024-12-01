package de.nurnoah.testnoah.Testnoah.Commands;

import de.nurnoah.testnoah.Testnoah.Main;
import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;


import java.util.ArrayList;
import java.util.List;

public class GamemodeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            // Prüfen Sie, ob ein Spielername als Argument angegeben wurde
            if (args.length > 0) {

                switch (args[0]){
                    case "0":
                        player.setGameMode(GameMode.SURVIVAL);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Survival Mode");
                        break;
                    case "1":
                        player.setGameMode(GameMode.CREATIVE);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Creative Mode");
                        break;
                    case "2":
                        player.setGameMode(GameMode.ADVENTURE);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "ADVENTURE Mode");
                        break;
                    case "3":
                        player.setGameMode(GameMode.SPECTATOR);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "SPECTATOR Mode");
                        break;
                    case "s":
                        player.setGameMode(GameMode.SURVIVAL);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Survival Mode");
                        break;
                    case "c":
                        player.setGameMode(GameMode.CREATIVE);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Creative Mode");
                        break;
                    case "a":
                        player.setGameMode(GameMode.ADVENTURE);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "ADVENTURE Mode");
                        break;
                    case "spec":
                        player.setGameMode(GameMode.SPECTATOR);
                        sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "SPECTATOR Mode");
                        break;
                    default:
                        sender.sendMessage(ChatColor.RED + "Gamemode nicht gefunden");
                        break;

                }


                return true;
            } else {
                if (player.getGameMode().equals(GameMode.CREATIVE)){
                    player.setGameMode(GameMode.SURVIVAL);
                    sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Survival Mode");
                }else {
                    player.setGameMode(GameMode.CREATIVE);
                    sender.sendMessage(ChatColor.GREEN + "Du bist nun im " + ChatColor.DARK_GREEN + ChatColor.BOLD + "Creative Mode");
                }
                return true;
            }
        }
        return false;
    }
}
