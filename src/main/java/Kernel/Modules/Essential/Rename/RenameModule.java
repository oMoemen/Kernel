package Kernel.Modules.Essential.Rename;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class RenameModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public RenameModule(JavaPlugin plugin) {

        this.plugin = plugin;
    }


    @Override
    public String getName() {
        return "rename";
    }

    @Override
    public void enable() {
        plugin.getCommand("rename").setExecutor(new RenameCommand());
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
