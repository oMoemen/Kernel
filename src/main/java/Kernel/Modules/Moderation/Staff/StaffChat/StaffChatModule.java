package Kernel.Modules.Moderation.Staff.StaffChat;

import Kernel.Core.Utilities.Module;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.plugin.java.JavaPlugin;

public class StaffChatModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;
    StaffChatListener staffChatListener;

    public StaffChatModule(JavaPlugin plugin) {
        this.plugin = plugin;
        this.staffChatListener = new StaffChatListener();
    }

    @Override
    public String getName() {
        return "staffchat";
    }

    @Override
    public void enable() {
        plugin.getCommand("staffchat").setExecutor(new StaffChatCommand());
        Bukkit.getPluginManager().registerEvents(staffChatListener, plugin);
        enabled = true;
    }

    @Override
    public void disable() {
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return false;
    }
}
