package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class KeepChunkLoad implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            World world = player.getWorld();
            Chunk chunk = world.getChunkAt(player.getLocation());
            chunk.load();
            world.setChunkForceLoaded(chunk.getX(), chunk.getZ(), true);
            sender.sendMessage(ChatColor.GREEN + "Chunk dauerhaft geladen.");
            return true;
        }
        return false;
    }
}
