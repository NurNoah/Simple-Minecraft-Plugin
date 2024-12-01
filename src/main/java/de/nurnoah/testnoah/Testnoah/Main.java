package de.nurnoah.testnoah.Testnoah;

import de.nurnoah.testnoah.Testnoah.Commands.*;
import de.nurnoah.testnoah.Testnoah.listeners.DeathListener;
import de.nurnoah.testnoah.Testnoah.listeners.Joinlistener;
import de.nurnoah.testnoah.Testnoah.listeners.KeepChunksLoadedPlugin;
import de.nurnoah.testnoah.Testnoah.listeners.QuitListner;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private static Main instance;

    @Override
    public void onLoad() {
        instance = this;
    }

    @Override
    public void onEnable() {
        PluginManager pm = Bukkit.getPluginManager();

        pm.registerEvents(new Joinlistener(), this);
        pm.registerEvents(new QuitListner(), this);
        pm.registerEvents(new DeathListener(), this);
        pm.registerEvents(new KeepChunksLoadedPlugin(), this);

        getCommand("ping").setExecutor(new PingComment());
        getCommand("location").setExecutor(new LocationCommand());
        getCommand("day").setExecutor(new DayCommand());
        getCommand("sun").setExecutor(new SunCommand());
        getCommand("gm").setExecutor(new GamemodeCommand());
        getCommand("fly").setExecutor(new FlyCommand());
        getCommand("keeploadchunk").setExecutor(new KeepChunkLoad());
        getCommand("unloadchunk").setExecutor(new UnloadChunk());
        getCommand("chat").setExecutor(new Chatcommand());
        getCommand("vanish").setExecutor(new Vanish());
        getCommand("addzitat").setExecutor(new AddZitatCommand());
        getCommand("showzitat").setExecutor(new ShowZitatCommand());


    }
    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static Main getInstance() {
        return instance;
    }

    public static void setInstance(Main instance) {
        Main.instance = instance;
    }
}
