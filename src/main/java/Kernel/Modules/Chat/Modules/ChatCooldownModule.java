package Kernel.Modules.Chat.Modules;

import Kernel.Core.Utilities.ConfigManager;
import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Listeners.ChatCooldownListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatCooldownModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;
    private ChatCooldownListener chatCooldownListener;
    private final ConfigManager configManager;

    public ChatCooldownModule(JavaPlugin plugin, ConfigManager configManager) {
        this.plugin = plugin;

        this.configManager = configManager;

        this.chatCooldownListener = new ChatCooldownListener(configManager);
    }

    @Override
    public String getName() {
        return "chatcooldown";
    }

    @Override
    public void enable() {

        Bukkit.getPluginManager().registerEvents(chatCooldownListener, plugin);
        plugin.getLogger().info("Chat Cooldown module enabled");
        enabled = true;
    }

    @Override
    public void disable() {

        plugin.getLogger().info("Chat Cooldown module disabled");
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
