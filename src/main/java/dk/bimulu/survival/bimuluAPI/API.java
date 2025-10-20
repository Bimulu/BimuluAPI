package dk.bimulu.survival.bimuluAPI;

import dk.bimulu.survival.bimuluAPI.base.BimuluPlugin;
import dk.bimulu.survival.bimuluAPI.menu.MenuListener;
import dk.bimulu.survival.bimuluAPI.menu.MenuUtility;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;

public final class API extends BimuluPlugin {

    private static API api;
    private Plugin plugin;

    private static final HashMap<Player, MenuUtility> menuUtilityMap = new HashMap<>();

    @Override
    public void run() {
        api = this;
    }

    @Override
    public void stop() {

    }

    @Override
    public void loadListeners() {

    }

    @Override
    public void loadCommands() {

    }

    @Override
    public void setPlugin(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public Plugin getPlugin() {
        return plugin;
    }

    public static API getAPI() {
        return api;
    }

    @Override
    public void loadMenuManager(Plugin plugin) {
        loadListener(plugin, new MenuListener());
    }

    public static HashMap<Player, MenuUtility> getMenuUtilityMap() {
        return menuUtilityMap;
    }
}
