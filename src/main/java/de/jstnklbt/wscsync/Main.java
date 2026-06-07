package de.jstnklbt.wscsync;

import de.jstnklbt.wscsync.api.managers.YamlManager;
import de.jstnklbt.wscsync.api.misc.DataFile;
import de.jstnklbt.wscsync.api.util.DataFileType;
import de.jstnklbt.wscsync.api.util.FileOptions;
import de.jstnklbt.wscsync.commands.SyncExecutor;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public class Main extends JavaPlugin {
    private String prefix;
    private static Main instance;
    private File mainFolder;

    public void onEnable() {
        loadConfig();

        String msg = ChatColor.translateAlternateColorCodes('&', getConfig().getString("Config.Prefix"));
        this.prefix = msg;
        instance = this;
        this.mainFolder = getDataFolder();

        getCommand("verify").setExecutor(new SyncExecutor(this));

        if (!this.mainFolder.exists()) {
            this.mainFolder.mkdir();
        }

        DataFile dataFile = new DataFile(DataFileType.YAMLFILE, "mysql.yml", this.mainFolder);
        YamlManager yamlManager = dataFile.getYamlManager();

        yamlManager.setOption(FileOptions.COPYDEFAULTS, Boolean.valueOf(true));
        yamlManager.setOption(FileOptions.HEADER, "MYSQL CONFIG");

        yamlManager.addDefault("MySQL.Hostname", "127.0.0.1");
        yamlManager.addDefault("MySQL.Port", Integer.valueOf(3306));
        yamlManager.addDefault("MySQL.Database", "");
        yamlManager.addDefault("MySQL.Username", "");
        yamlManager.addDefault("MySQL.Password", "");

        Bukkit.getConsoleSender().sendMessage(prefix + "§7Das §6Woltlab§7-§cSync§7-§ePlugin §7wurde erfolgreich §agestartet.");
    }

    @Override
    public void onDisable() {
        Bukkit.getConsoleSender().sendMessage(prefix + "§7Das §6Woltlab§7-§cSync§7-§ePlugin §7wurde erfolgreich §cbeendet.");
    }

    public String getPrefix() {
        return this.prefix;
    }

    public File getMainFolder() {
        return this.mainFolder;
    }

    public static Main getInstance() {
        return instance;
    }

    public void loadConfig() {
        getConfig().options().copyDefaults(true);
        saveConfig();
    }
}
