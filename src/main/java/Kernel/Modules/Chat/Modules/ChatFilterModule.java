package Kernel.Modules.Chat.Modules;

import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Commands.ChatFilterCommand;
import Kernel.Modules.Chat.Listeners.ChatFilterListener;
import Kernel.Modules.Chat.Utilities.ChatFilterStorage;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatFilterModule implements Module {

    private final JavaPlugin plugin;
    private final ChatFilterStorage storage;
    private boolean enabled = false;

    public ChatFilterModule(JavaPlugin plugin) {
        this.plugin = plugin;
        this.storage = new ChatFilterStorage(plugin.getDataFolder());
    }

    @Override
    public String getName() {
        return "chatfilter";
    }

    @Override
    public void enable() {
        PluginCommand command = plugin.getCommand("chatfilter");
        if (command == null) return;
        Bukkit.getPluginManager().registerEvents(new ChatFilterListener(storage), plugin);

        command.setExecutor(new ChatFilterCommand(storage));
        enabled = true;
        plugin.getLogger().info("Chat Filter module enabled");
    }

    @Override
    public void disable() {
        enabled = false;
        plugin.getLogger().info("Chat Filter module disabled");

    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
