package Kernel.Modules.Essential.EnderChest;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class EnderChestModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public EnderChestModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "enderchest";
    }

    @Override
    public void enable() {
        plugin.getCommand("enderchest").setExecutor(new EnderChestCommand());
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
