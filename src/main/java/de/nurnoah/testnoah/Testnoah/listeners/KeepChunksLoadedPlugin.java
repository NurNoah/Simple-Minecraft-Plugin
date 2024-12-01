package de.nurnoah.testnoah.Testnoah.listeners;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerLoadEvent;

import java.net.http.WebSocket;

public class KeepChunksLoadedPlugin implements Listener {

    @EventHandler
    public void onServerLoad(ServerLoadEvent event) {
        // Starte einen neuen Thread, der alle 10 Sekunden einen Chunk lädt
        new Thread(() -> {
            World world = Bukkit.getWorlds().get(0); // Verwende die erste Welt
            int x = 0;
            int z = 0;
            while (true) {
                // Lade den Chunk
                world.loadChunk(-2618, -334);
                // Erhöhe die Koordinaten
                x++;
                if (x >= world.getMaxHeight()) {
                    x = 0;
                    z++;
                }
                // Warte 10 Sekunden
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
