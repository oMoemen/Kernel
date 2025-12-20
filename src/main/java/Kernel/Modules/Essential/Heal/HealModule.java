package Kernel.Modules.Essential.Heal;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class HealModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public HealModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "heal";
    }

    @Override
    public void enable() {
        plugin.getCommand("heal").setExecutor(new HealCommand());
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
