package de.nurnoah.testnoah.Testnoah.listeners;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        String originalMessage = event.getDeathMessage();

        Player player = event.getEntity();
        var world = player.getWorld();

        // Donner-Effekt für die gesamte Welt
        world.strikeLightningEffect(player.getLocation()); // Blitz ohne Schaden
        for (Player onlinePlayer : world.getPlayers()) {
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1.0f, 1.0f); // Donnersound
        }

        int x = event.getEntity().getLocation().getBlockX();
        int y = event.getEntity().getLocation().getBlockY();
        int z = event.getEntity().getLocation().getBlockZ();

        // Formatieren der Todesnachricht
        if (originalMessage != null && !originalMessage.isEmpty()) {
            String[] words = originalMessage.split(" ", 2); // Nur erstes Wort und Rest trennen
            String formattedMessage = ChatColor.BOLD + words[0] + ChatColor.RESET; // Erstes Wort fett
            if (words.length > 1) {
                formattedMessage += " " + words[1]; // Rest der Nachricht hinzufügen
            }
            // Zusätzliche Informationen zur Position
            formattedMessage += ChatColor.RED + " bei " + x + ", " + y + ", " + z;

            // Aktualisierte Nachricht setzen
            event.setDeathMessage(ChatColor.DARK_RED + formattedMessage);
        }
    }
}
