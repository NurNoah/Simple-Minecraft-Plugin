package de.nurnoah.testnoah.Testnoah.listeners;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BackupManager {

    private final JavaPlugin plugin;

    public BackupManager(JavaPlugin plugin) {
        this.plugin = plugin;

        // Task für tägliche Backups starten
        startDailyBackupTask();
    }

    // Erstelle ein tägliches Backup
    private void startDailyBackupTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                createBackup();
            }
        }.runTaskTimer(plugin, getTimeUntilMidnight(), 20L * 60 * 60 * 24); // Täglich um Mitternacht
    }

    // Erstelle ein Backup
    private void createBackup() {
        String backupFolder = plugin.getDataFolder().getParent() + File.separator + "Backups";
        File backupDirectory = new File(backupFolder);
        if (!backupDirectory.exists()) {
            backupDirectory.mkdirs(); // Erstelle den Ordner, falls er noch nicht existiert
        }

        // Dateiname basierend auf dem aktuellen Datum
        String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        File backupFile = new File(backupDirectory, "backup_" + date + ".zip");

        // Hier ein Beispiel für das Erstellen des Backups:
        // - Sicherung des Weltordners, Serverdaten etc.
        // - (Diese Logik muss entsprechend dem Setup des Servers angepasst werden)
        // Das Beispiel erstellt nur eine leere Datei
        try {
            if (!backupFile.exists()) {
                backupFile.createNewFile(); // Erstelle das Backup
                plugin.getLogger().info("Backup erstellt: " + backupFile.getName());

                // Nachricht an den Ingame-Chat senden, dass ein Backup erstellt wurde
                Bukkit.broadcastMessage("§a[Backup] Ein neues Backup wurde erstellt: " + "backup_" + date + ".zip");
            }
        } catch (Exception e) {
            plugin.getLogger().warning("Fehler beim Erstellen des Backups: " + e.getMessage());
        }
    }

    // Berechnet die Zeit bis Mitternacht
    private long getTimeUntilMidnight() {
        Date now = new Date();
        long midnight = now.getTime() / 86400000L * 86400000L + 86400000L; // Mitternacht des nächsten Tages
        return midnight - now.getTime();
    }
}
