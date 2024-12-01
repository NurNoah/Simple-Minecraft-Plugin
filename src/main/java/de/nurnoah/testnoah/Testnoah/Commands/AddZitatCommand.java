package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class AddZitatCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.YELLOW + "Dieser Befehl kann nur von einem Spieler verwendet werden.");
            return true;
        }

        if (args.length < 2) {
            sender.sendMessage(ChatColor.YELLOW + "Bitte benutze: /addzitat [Name] [Zitat]");
            return true;
        }

        String name = args[0];
        StringBuilder quoteBuilder = new StringBuilder();
        for (int i = 1; i < args.length; i++) {
            quoteBuilder.append(args[i]).append(" ");
        }
        String quote = quoteBuilder.toString().trim();

        // API-URL
        String apiUrl = "http://localhost:8000/api/zitate";

        try {
            // URL öffnen und konfigurieren
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            // JSON-Body erstellen
            String jsonBody = String.format("{\"name\":\"%s\",\"msg\":\"%s\"}", name, quote);

            // Daten senden
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonBody.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // API-Antwort prüfen
            int status = connection.getResponseCode();
            if (status == 200 || status == 201) {
                sender.sendMessage(ChatColor.GREEN + "Zitat erfolgreich hinzugefügt!");
            } else {
                sender.sendMessage(ChatColor.RED + "Fehler beim Hinzufügen des Zitats. Status: " + status);
            }

        } catch (Exception e) {
            sender.sendMessage(ChatColor.RED + "Es ist ein Fehler aufgetreten: " + e.getMessage());
            e.printStackTrace();
        }

        return true;
    }
}
