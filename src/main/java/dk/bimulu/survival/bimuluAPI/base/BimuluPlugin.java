package dk.bimulu.survival.bimuluAPI.base;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class BimuluPlugin extends JavaPlugin {

    public abstract void run();
    public abstract void stop();

    public abstract void loadListeners();
    public abstract void loadCommands();

    public abstract void setPlugin(Plugin plugin);
    public abstract Plugin getPlugin();

    @Override
    public void onEnable() {
        run();
    }

    @Override
    public void onDisable() {
        stop();
    }

    public void loadListener(Plugin plugin, Listener listener) {
        Bukkit.getPluginManager().registerEvents(listener, plugin);
    }

    public void loadMenuManager(Plugin plugin) {

    }
}
