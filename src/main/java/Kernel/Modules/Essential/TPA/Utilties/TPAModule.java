package Kernel.Modules.Essential.TPA.Utilties;

import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Utilities.EssentialsConfig;
import Kernel.Modules.Essential.TPA.Commands.TPACommand;
import Kernel.Modules.Essential.TPA.Commands.TPacceptCommand;
import Kernel.Modules.Essential.TPA.Commands.TPdenyCommand;
import Kernel.Modules.Essential.TPA.Listener.WarmUpListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class TPAModule implements Module {

    private final JavaPlugin plugin;
    private final EssentialsConfig essentialsConfig;
    private boolean enabled = false;

    public TPAModule(JavaPlugin plugin, EssentialsConfig essentialsConfig) {
        this.plugin = plugin;
        this.essentialsConfig = essentialsConfig;
    }

    @Override
    public String getName() {
        return "tpa";
    }

    @Override
    public void enable() {

        plugin.getCommand("tpa").setExecutor(new TPACommand());
        plugin.getCommand("tpaccept")
                .setExecutor(new TPacceptCommand(plugin, essentialsConfig));
        plugin.getCommand("tpdeny").setExecutor(new TPdenyCommand());

        Bukkit.getPluginManager().registerEvents(
                new WarmUpListener(),
                plugin
        );

        enabled = true;
    }

    @Override
    public void disable() {
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
