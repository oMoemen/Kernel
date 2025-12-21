package Kernel.Modules.Lag.ClearLag;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ClearLagCommand implements CommandExecutor {
    public boolean onCommand(CommandSender player, Command command, String label, String [] args) {

        if (!player.hasPermission("kernel.clearlag.use")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length > 0) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/clearlag");
            return true;
        }

        int clearedAmount = ClearLagModule.clearLag();

        Bukkit.broadcastMessage(Messages.clearlagPrefix
                + ChatColor.YELLOW + "Succesfully cleared "
                + ChatColor.WHITE + clearedAmount
                + ChatColor.YELLOW + " dropped items!");
        return true;
    }
}
