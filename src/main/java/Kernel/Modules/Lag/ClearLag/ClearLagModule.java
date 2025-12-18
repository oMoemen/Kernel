package Kernel.Modules.Lag.ClearLag;

import Kernel.Core.Utilities.Messages;
import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Commands.BroadcastCommand;
import Kernel.Modules.Chat.Utilities.LagConfig;
import Kernel.Modules.Lag.ClearLag.Commands.ClearLagCommand;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class ClearLagModule implements Module {

    private final JavaPlugin plugin;
    private final LagConfig lagConfig;
    private BukkitTask task;
    private boolean enabled = false;
    private int intervalSeconds;

    public ClearLagModule(JavaPlugin plugin, LagConfig lagConfig) {
        this.plugin = plugin;
        this.lagConfig = lagConfig;

        this.intervalSeconds = lagConfig.getLagCooldown();
    }

    @Override
    public String getName() {
        return "clearlag";
    }

    @Override
    public void enable() {

        new BukkitRunnable() {
            int countdown = intervalSeconds;

            @Override
            public void run() {
                if (countdown == 30 || countdown == 10 || countdown == 5 && countdown > 0) {
                    Bukkit.broadcastMessage(Messages.clearlagPrefix + ChatColor.YELLOW + "Dropped items will be removed in " + ChatColor.WHITE + countdown + ChatColor.YELLOW + " seconds!");
                }

                if (countdown <= 0) {
                    int clearedAmount = ClearLagModule.clearLag();
                    countdown = intervalSeconds;
                    Bukkit.broadcastMessage(Messages.clearlagPrefix
                            + ChatColor.YELLOW + "Succesfully cleared "
                            + ChatColor.WHITE + clearedAmount
                            + ChatColor.YELLOW + " dropped items!");
                } else {
                    countdown--;
                }
            }
        }.runTaskTimer(plugin, 0L, 20L);
        PluginCommand command = plugin.getCommand("clearlag");
        command.setExecutor(new ClearLagCommand());
        plugin.getLogger().info("Clear Lag module enabled");
        enabled = true;
    }

    @Override
    public void disable() {
        plugin.getLogger().info("Clear Lag module enabled");
        enabled = false;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public static int clearLag() {

        int clearedItems = 0;

        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (entity instanceof Item) {
                    entity.remove();
                    clearedItems++;
                }
            }
        }
        return clearedItems;
    }
}
