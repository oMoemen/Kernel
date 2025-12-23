package Kernel.Modules.Moderation.Staff.Invsee;

import Kernel.Core.Utilities.Module;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class InvseeModule implements Module {

    private final JavaPlugin plugin;
    private InvseeListener invseeListener;
    private boolean enabled = false;

    public InvseeModule(JavaPlugin plugin) {
        this.plugin = plugin;

        this.invseeListener = new InvseeListener();
    }

    @Override
    public String getName() {
        return "invsee";
    }

    @Override
    public void enable() {
        plugin.getCommand("invsee").setExecutor(new InvseeCommand());
        Bukkit.getPluginManager().registerEvents(invseeListener, plugin);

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
