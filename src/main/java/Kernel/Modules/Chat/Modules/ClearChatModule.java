package Kernel.Modules.Chat.Modules;

import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Commands.ClearChatCommand;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class ClearChatModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public ClearChatModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "clearchat";
    }

    @Override
    public void enable() {
        PluginCommand command = plugin.getCommand("clearchat");

        if (command == null) {
            plugin.getLogger().warning("Clear Chat command is missing in plugin.yml");
            return;
        }

        command.setExecutor(new ClearChatCommand());
        plugin.getLogger().info("Clear Chat module enabled");
        enabled = true;
    }

    @Override
    public void disable() {
        plugin.getLogger().info("Clear Chat module disabled");
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
