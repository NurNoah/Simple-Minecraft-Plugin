package de.nurnoah.testnoah.Testnoah.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;

public class ShowZitatCommand implements CommandExecutor {

    private static final String API_URL = "http://localhost:8000/api/zitate"; // Deine API-URL hier

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.YELLOW + "Dieser Befehl kann nur von einem Spieler verwendet werden.");
            return true;
        }

        if (args.length < 1) {
            sender.sendMessage(ChatColor.YELLOW + "Bitte benutze: /showzitat all oder /showzitat [id]");
            return true;
        }

        String endpoint;
        if (args[0].equalsIgnoreCase("all")) {
            endpoint = API_URL;
        } else {
            try {
                int id = Integer.parseInt(args[0]);
                endpoint = "http://localhost:8000/api/zitate/" + id;
            } catch (NumberFormatException e) {
                sender.sendMessage(ChatColor.YELLOW + "Die ID muss eine Zahl sein!");
                return true;
            }
        }

        try {
            // API-Request ausführen
            URL url = new URL(endpoint);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // Antwort lesen
            int status = connection.getResponseCode();
            if (status == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = in.readLine()) != null) {
                    response.append(line);
                }
                in.close();

                // JSON parsen
                JSONObject jsonResponse = new JSONObject(response.toString());

                if (args[0].equalsIgnoreCase("all")) {
                    // Alle Zitate ausgeben
                    JSONArray zitateArray = jsonResponse.getJSONArray("data");
                    if (zitateArray.length() > 0) {
                        for (int i = 0; i < zitateArray.length(); i++) {
                            JSONObject zitat = zitateArray.getJSONObject(i);

                            // Datum formatieren
                            long createdTimestamp = zitat.getLong("created");
                            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yy | HH:mm");
                            String formattedDate = sdf.format(new Date(createdTimestamp));

                            // Formatierte Nachricht erstellen
                            String formattedMessage = String.format(ChatColor.UNDERLINE + "%s:"+ ChatColor.AQUA + " \"%s\" " + ChatColor.DARK_GRAY +"#%d " + ChatColor.GRAY + "[%s]",
                                    zitat.getString("name"),
                                    zitat.getString("msg"),
                                    zitat.getInt("id"),
                                    formattedDate);
                            sender.sendMessage(ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "Zitat:");
                            sender.sendMessage(ChatColor.GREEN + formattedMessage);
                        }
                    } else {
                        sender.sendMessage(ChatColor.RED + "Es gibt keine Zitate.");
                    }
                } else {
                    // Einzelnes Zitat basierend auf der ID
                    JSONObject zitat = jsonResponse.getJSONObject("data");

                    // Datum formatieren
                    long createdTimestamp = zitat.getLong("created");
                    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yy | HH:mm");
                    String formattedDate = sdf.format(new Date(createdTimestamp));

                    // Formatierte Nachricht erstellen
                    String formattedMessage = String.format(ChatColor.UNDERLINE + "%s:"+ ChatColor.AQUA + " \"%s\" " + ChatColor.DARK_GRAY +"#%d " + ChatColor.GRAY + "[%s]",
                            zitat.getString("name"),
                            zitat.getString("msg"),
                            zitat.getInt("id"),
                            formattedDate);
                    sender.sendMessage(ChatColor.DARK_GREEN + "" + ChatColor.BOLD + "Zitat:");
                    sender.sendMessage(ChatColor.GREEN + formattedMessage);
                }

            } else {
                sender.sendMessage(ChatColor.RED + "Fehler beim Abrufen der Zitate. Status: " + status);
            }

        } catch (Exception e) {
            sender.sendMessage(ChatColor.RED + "Es ist ein Fehler aufgetreten: " + e.getMessage());
            e.printStackTrace();
        }

        return true;
    }
}
