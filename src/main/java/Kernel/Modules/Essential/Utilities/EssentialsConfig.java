package Kernel.Modules.Chat.Utilities;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public class EssentialsConfig {

    private final File file;
    private FileConfiguration config;

    public EssentialsConfig(JavaPlugin plugin) {
        file = new File(plugin.getDataFolder(), "essentials.yml");

        if (!file.exists()) {
            plugin.saveResource("essentials.yml", false);
        }

        config = YamlConfiguration.loadConfiguration(file);
    }

    public FileConfiguration get() {
        return config;
    }

    public void reload() {
        config = YamlConfiguration.loadConfiguration(file);
    }

    public int getWarmupTime() {
        return config.getInt("TPA.teleportWarmupTime", 3);
    }

    public void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
