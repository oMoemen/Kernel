package Kernel.Modules.Moderation.Staff.Invsee;

import Kernel.Core.Utilities.Messages;
import com.mojang.brigadier.Message;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.lang.annotation.Target;

public class InvseeCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can execute this command");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.invsee")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/invsee <player>");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "This player is not online!");
            return true;
        }

        player.openInventory(target.getInventory());
        player.sendMessage(Messages.prefix
                + ChatColor.LIGHT_PURPLE + "Opening "
                + ChatColor.WHITE + target.getName() + "'s "
                + ChatColor.LIGHT_PURPLE + "inventory");
        return true;
    }
}
