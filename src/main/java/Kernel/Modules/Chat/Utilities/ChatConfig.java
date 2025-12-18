package Kernel.Modules.Chat.Utilities;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public class ChatConfig {

    private final File file;
    private FileConfiguration config;

    public ChatConfig(JavaPlugin plugin) {
        file = new File(plugin.getDataFolder(), "chat.yml");

        if (!file.exists()) {
            plugin.saveResource("chat.yml", false);
        }

        config = YamlConfiguration.loadConfiguration(file);
    }

    public FileConfiguration get() {
        return config;
    }

    public void reload() {
        config = YamlConfiguration.loadConfiguration(file);
    }

    public int getChatCooldown() {
        return config.getInt("chat-cooldown", 1);
    }

    public void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
