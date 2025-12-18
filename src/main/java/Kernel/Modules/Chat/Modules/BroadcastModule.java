package Kernel.Modules.Chat.Modules;

import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Commands.BroadcastCommand;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class BroadcastModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public BroadcastModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "broadcast";
    }

    @Override
    public void enable() {
        PluginCommand command = plugin.getCommand("broadcast");

        if (command == null) {
            plugin.getLogger().warning("Broadcast command is missing in plugin.yml");
            return;
        }

        command.setExecutor(new BroadcastCommand());
        plugin.getLogger().info("Broadcast module enabled");
        enabled = true;
    }

    @Override
    public void disable() {
        plugin.getLogger().info("Broadcast module disabled");
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
