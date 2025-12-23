package Kernel.Modules.Essential.Fix;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class FixModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public FixModule(JavaPlugin plugin) {

        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "fix";
    }

    @Override
    public void enable() {
        plugin.getCommand("fix").setExecutor(new FixCommand());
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
