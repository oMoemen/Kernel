package Kernel.Modules.Lag.SmartClearLag;

import Kernel.Core.Utilities.Messages;
import Kernel.Core.Utilities.Module;
import Kernel.Modules.Chat.Utilities.LagConfig;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class SmartClearLagModule implements Module {

    private final JavaPlugin plugin;
    private final LagConfig lagConfig;
    private BukkitTask task;
    private boolean enabled = false;
    private int intervalSeconds;
    private int entityLimit;

    public SmartClearLagModule(JavaPlugin plugin, LagConfig lagConfig) {
        this.plugin = plugin;
        this.lagConfig = lagConfig;

        this.intervalSeconds = lagConfig.getLagCheckCooldown();
        this.entityLimit = lagConfig.getEntityLimit();
    }

    @Override
    public String getName() {
        return "smart-clearlag";
    }

    @Override
    public void enable() {

        task = new BukkitRunnable() {

            @Override
            public void run() {

                int items = 0; // IMPORTANT: reset every run

                for (World world : Bukkit.getWorlds()) {
                    for (Entity entity : world.getEntities()) {
                        if (entity instanceof Item) {
                            items++;
                        }
                    }
                }

                if (items >= entityLimit) {
                    Bukkit.broadcastMessage(
                            Messages.clearlagPrefix + ChatColor.YELLOW +
                                    "Due to entities reaching the limit, dropped items will be removed in "
                                    + ChatColor.WHITE + "5" + ChatColor.YELLOW + " seconds!"
                    );

                    Bukkit.getScheduler().runTaskLater(plugin, () -> {
                        int clearedItems = clearLag();
                        Bukkit.broadcastMessage(
                                Messages.clearlagPrefix + ChatColor.YELLOW +
                                        "Successfully cleared " + ChatColor.WHITE +
                                        clearedItems + ChatColor.YELLOW + " dropped items!"
                        );
                    }, 5 * 20L);
                }
            }

        }.runTaskTimer(plugin, 0L, intervalSeconds * 20L);

        enabled = true;
    }

    @Override
    public void disable() {

    }

    @Override
    public boolean isEnabled() {
        return false;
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
