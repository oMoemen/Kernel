package Kernel.Modules.Moderation.Utilities;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public class ModerationConfig {

    private final File file;
    private FileConfiguration config;

    public ModerationConfig(JavaPlugin plugin) {
        file = new File(plugin.getDataFolder(), "moderation.yml");

        if (!file.exists()) {
            plugin.saveResource("moderation.yml", false);
        }

        config = YamlConfiguration.loadConfiguration(file);
    }

    public FileConfiguration get() {
        return config;
    }

    public void reload() {
        config = YamlConfiguration.loadConfiguration(file);
    }

    public void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}