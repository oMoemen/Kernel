package Kernel.Modules.Essential.TPA.Commands;

import Kernel.Core.Utilities.Messages;
import Kernel.Modules.Chat.Utilities.EssentialsConfig;
import Kernel.Modules.Essential.TPA.Utilties.TPAData;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.UUID;

public class TPacceptCommand implements CommandExecutor {

    public final JavaPlugin plugin;
    public final EssentialsConfig essentialsConfig;
    private final int warmupTime;

    public TPacceptCommand(JavaPlugin plugin, EssentialsConfig essentialsConfig) {
        this.plugin = plugin;
        this.essentialsConfig = essentialsConfig;

        this.warmupTime = essentialsConfig.getWarmupTime();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can execute this command.");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.tpa.accept")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        UUID requesterUUID = TPAData.tpaRequests.remove(player.getUniqueId());

        if (requesterUUID == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "You have no pending teleport requests.");
            return true;
        }

        Player requester = Bukkit.getPlayer(requesterUUID);

        if (requester == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "That player is no longer online.");
            return true;
        }

        requester.sendMessage(Messages.prefix + ChatColor.YELLOW +
                "Teleporting in " + ChatColor.WHITE + warmupTime + ChatColor.YELLOW + " seconds. Do not move.");

        player.sendMessage(Messages.prefix + ChatColor.YELLOW +
                "Teleport request accepted.");

        BukkitTask task = Bukkit.getScheduler().runTaskLater(
                Bukkit.getPluginManager().getPlugin("Kernel"),
                () -> {
                    requester.teleport(player.getLocation());
                    requester.sendMessage(Messages.prefix + ChatColor.YELLOW + "You have been teleported!");
                    TPAData.warmups.remove(requester.getUniqueId());
                },
                20L * warmupTime
        );

        TPAData.warmups.put(requester.getUniqueId(), task);

        return true;
    }
}
