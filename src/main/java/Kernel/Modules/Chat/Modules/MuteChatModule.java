package Kernel.Modules.Chat.Modules;

import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Commands.MuteChatCommand;
import Kernel.Modules.Chat.Listeners.MuteChatListener;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class MuteChatModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;
    private final MuteChatListener muteChatListener;

    public MuteChatModule(JavaPlugin plugin) {

        this.plugin = plugin;
        this.muteChatListener = new MuteChatListener();
    }

    @Override
    public String getName() {
        return "mutechat";
    }

    @Override
    public void enable() {
        PluginCommand command = plugin.getCommand("mutechat");

        if (command == null) {
            plugin.getLogger().warning("Mute Chat command is missing in plugin.yml");
            return;
        }

        command.setExecutor(new MuteChatCommand());
        Bukkit.getPluginManager().registerEvents(muteChatListener, plugin);
        plugin.getLogger().info("Mute Chat module enabled");
        enabled = true;
    }

    @Override
    public void disable() {
        plugin.getLogger().info("Mute Chat module disabled");
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
