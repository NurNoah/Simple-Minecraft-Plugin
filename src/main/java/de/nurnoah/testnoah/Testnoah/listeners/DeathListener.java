package de.nurnoah.testnoah.Testnoah.listeners;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class DeathListener implements Listener {
    @EventHandler
    public void onjoin(PlayerDeathEvent event){
        int x = event.getEntity().getLocation().getBlockX();
        int y = event.getEntity().getLocation().getBlockY();
        int z = event.getEntity().getLocation().getBlockZ();
        // Setzen Sie die Todesnachricht
        event.setDeathMessage(ChatColor.DARK_RED.toString() + ChatColor.BOLD + event.getEntity().getName() + ChatColor.RESET + ChatColor.DARK_RED + " ist gestorben bei " + x + ", " + y + ", " + z);

    }
}
