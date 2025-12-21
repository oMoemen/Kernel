package Kernel.Modules.Chat.Utilities;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public class LagConfig {

    private final File file;
    private FileConfiguration config;

    public LagConfig(JavaPlugin plugin) {
        file = new File(plugin.getDataFolder(), "lag.yml");

        if (!file.exists()) {
            plugin.saveResource("lag.yml", false);
        }

        config = YamlConfiguration.loadConfiguration(file);
    }

    public FileConfiguration get() {
        return config;
    }

    public void reload() {
        config = YamlConfiguration.loadConfiguration(file);
    }

    public int getLagCooldown() {
        return config.getInt("clearlag.intervalSeconds", 300);
    }
    public int getLagCheckCooldown() { return config.getInt("SmartClearLag.intervalSeconds", 60); }
    public int getEntityLimit() { return config.getInt("SmartClearLag.entityLimit", 100); }

    public void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
