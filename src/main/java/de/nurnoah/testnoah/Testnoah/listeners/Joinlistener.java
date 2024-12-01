package de.nurnoah.testnoah.Testnoah.listeners;

import de.nurnoah.testnoah.Testnoah.Main;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.weather.WeatherChangeEvent;

import java.net.http.WebSocket;

public class Joinlistener implements Listener {

    @EventHandler
    public void onjoin(PlayerJoinEvent event){
        Player player = event.getPlayer();

        event.setJoinMessage(ChatColor.GOLD.toString() + ChatColor.BOLD + player.getName() + ChatColor.RESET + ChatColor.GOLD + " Ist Jetzt hier");
    }

}
