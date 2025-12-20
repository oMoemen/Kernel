package Kernel.Modules.Essential.EnderChest;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class EnderChestCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can execute this command");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {

            if (!player.hasPermission("kernel.enderchest.use")) {
                player.sendMessage(Messages.permissionMessage);
                return true;
            }

            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Opening your ender chest..");
            player.openInventory(player.getEnderChest());
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "This player is not online!");
            return true;
        }

        if (!player.hasPermission("kernel.enderchest.admin")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        player.openInventory(target.getEnderChest());
        player.sendMessage(Messages.prefix
                + ChatColor.LIGHT_PURPLE
                + "Opening " + ChatColor.WHITE
                + target.getName() + "'s "
                + ChatColor.LIGHT_PURPLE + "ender chest");
        return true;
    }
}
