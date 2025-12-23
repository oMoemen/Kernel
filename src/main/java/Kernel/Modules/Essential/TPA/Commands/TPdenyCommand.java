package Kernel.Modules.Essential.TPA.Commands;

import Kernel.Core.Utilities.Messages;
import Kernel.Modules.Essential.TPA.Utilties.TPAData;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class TPdenyCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can execute this command.");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.tpa.deny")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        UUID requesterUUID = TPAData.tpaRequests.remove(player.getUniqueId());

        if (requesterUUID == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "You have no pending teleport requests.");
            return true;
        }

        Player requester = Bukkit.getPlayer(requesterUUID);

        player.sendMessage(Messages.prefix + ChatColor.YELLOW + "You denied the teleport request.");

        if (requester != null) {
            requester.sendMessage(Messages.prefix + ChatColor.RED +
                    player.getName() + " denied your teleport request.");
        }

        return true;
    }
}
