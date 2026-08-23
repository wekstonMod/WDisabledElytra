package net.Wekston.wElytra;

import net.Wekston.wElytra.Commands.WCommands;
import net.Wekston.wElytra.Events.EventsListener;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public final class WElytra extends JavaPlugin {
    public static final HashMap<UUID, String> players = new HashMap<>();
    FileConfiguration config;
    public static boolean ENABLED_ELYTRA;
    public static boolean ENABLED_FIREWORK;
    public static List<String> list_world;


    public static String SEND_RELOAD;
    public static String NO_PERMISSION;
    public static String SEND_WORLDS;
    public static String SEND_ELYTRA_OFF;
    public static String SEND_ELYTRA_ON;
    public static String SEND_FIREWORK_OFF;
    public static String SEND_FIREWORK_ON;
    public static String SEND_HELP;

    public void reloadConfigFile() {
        reloadConfig();
        config = getConfig();
        ENABLED_ELYTRA = config.getBoolean("enabled_elytra", true);
        ENABLED_FIREWORK = config.getBoolean("enabled_firework", false);
        list_world = (List<String>) config.getList("worlds", List.of("world", "world_nether"));


        SEND_RELOAD = config.getString("reload", "The configuration is &asuccesfully &freloaded");
        NO_PERMISSION = config.getString("no_permission", "You &cdon't have permission to do that");
        SEND_WORLDS = config.getString("send_worlds", "&fServer worlds: &a");
        SEND_ELYTRA_OFF = config.getString("elytra_off", "You have &cdisabled &fthe use of elytra");
        SEND_ELYTRA_ON = config.getString("elytra_on", "You have &aenabled &fthe use of elytra");
        SEND_FIREWORK_OFF = config.getString("firework_off", "You have &cdisabled &fthe use of firework in flight");
        SEND_FIREWORK_ON = config.getString("firework_on", "You have &aenabled &fthe use of firework in flight");
        SEND_HELP = config.getString("help", "Use: &a/welytra reload|set|worlds");

    }

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadConfig();
        getServer().getPluginManager().registerEvents(new EventsListener(), this);
        registerCommand("welytra", new WCommands(this));

        reloadConfigFile();

        getLogger().info("WElytra is enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("WElytra is disabled");
    }
}