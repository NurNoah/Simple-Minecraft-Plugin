package de.nurnoah.testnoah.Testnoah.listeners;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class Joinlistener implements Listener {

    @EventHandler
    public void onjoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        // Join-Nachricht setzen
        event.setJoinMessage(ChatColor.GOLD.toString() + ChatColor.BOLD + player.getName() + ChatColor.RESET + ChatColor.GOLD + " ist jetzt hier!");
        /*
        // Überprüfen, ob der Spieler das erste Mal beitritt
        if (!player.hasPlayedBefore()) {
            // Zielposition für neue Spieler (z. B. Spawn bei 100, 65, 100 in der Welt "world")
            Location spawnLocation = new Location(Bukkit.getWorld("world"), -82, 143, 33);

            // Spieler teleportieren
            player.teleport(spawnLocation);

            // Spieler in den Adventure-Modus versetzen
            player.setGameMode(GameMode.ADVENTURE);

            // Nachricht an den neuen Spieler
            player.sendMessage(ChatColor.GREEN + "Willkommen auf dem Server! Du wurdest an den Spawn teleportiert und in den Adventure-Modus versetzt.");
        }*/
    }
}
