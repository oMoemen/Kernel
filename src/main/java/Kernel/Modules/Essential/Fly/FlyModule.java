package Kernel.Modules.Essential.Fly;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class FlyModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public FlyModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "fly";
    }

    @Override
    public void enable() {
        plugin.getCommand("fly").setExecutor(new FlyCommand());
        plugin.getLogger().info("Fly module enabled");
        enabled = true;
    }

    @Override
    public void disable() {
        plugin.getLogger().info("Fly module disabled");
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return false;
    }
}
