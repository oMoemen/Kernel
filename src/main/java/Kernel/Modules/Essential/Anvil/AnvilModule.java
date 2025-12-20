package Kernel.Modules.Essential.Anvil;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class AnvilModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public AnvilModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "anvil";
    }

    @Override
    public void enable() {
        plugin.getCommand("anvil").setExecutor(new AnvilCommand());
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
