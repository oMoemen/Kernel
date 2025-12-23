package Kernel.Modules.Essential.CraftingTable;

import Kernel.Core.Utilities.Module;
import org.bukkit.plugin.java.JavaPlugin;

public class CraftingTableModule implements Module {

    private final JavaPlugin plugin;
    private boolean enabled = false;

    public CraftingTableModule(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "crafting-table";
    }

    @Override
    public void enable() {
        plugin.getCommand("craftingtable").setExecutor(new CraftingTableCommand());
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
