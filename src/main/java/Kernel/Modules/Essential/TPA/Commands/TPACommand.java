package Kernel.Modules.Essential.TPA.Commands;

import Kernel.Core.Utilities.Messages;
import Kernel.Modules.Essential.TPA.Utilties.TPAData;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.UUID;

public class TPACommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can execute this command!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.tpa.others")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length != 1) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/tpa <player>");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "This player is not online!");
            return true;
        }

        if (player.equals(target)) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "You can't teleport to yourself!");
            return true;
        }

        if (TPAData.tpaRequests.containsKey(target.getUniqueId())) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "This player already has a pending teleportation request!");
            return true;
        }

        TPAData.tpaRequests.put(target.getUniqueId(), player.getUniqueId());

        player.sendMessage(Messages.prefix + ChatColor.YELLOW + "You have sent a teleportation request to " + ChatColor.WHITE + target.getName());

        target.sendMessage(Messages.prefix
                + ChatColor.WHITE + player.getName()
                + ChatColor.YELLOW + " has sent you a teleport request! Please do "
                + ChatColor.LIGHT_PURPLE + "/tpaccept "
                + ChatColor.YELLOW + "to accept, do "
                + ChatColor.LIGHT_PURPLE + "/tpdeny "
                + ChatColor.YELLOW + "to deny!");

        Bukkit.getScheduler().runTaskLater(
                Bukkit.getPluginManager().getPlugin("Kernel"),
                () -> TPAData.tpaRequests.remove(target.getUniqueId()),
                20L * 60
        );

        return true;
    }
}
