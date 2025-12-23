package Kernel.Modules.Essential.Fix;

import Kernel.Core.Utilities.Messages;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

public class FixCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can execute this command");
            return true;
        }

        if (!player.hasPermission("kernel.fix")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length == 0 || args[0].equalsIgnoreCase("hand")) {

            if (!player.hasPermission("kernel.fix.hand")) {
                player.sendMessage(Messages.permissionMessage);
                return true;
            }

            ItemStack item = player.getInventory().getItemInMainHand();
            if (item != null && item.getItemMeta() instanceof Damageable meta) {
                meta.setDamage(0);
                item.setItemMeta(meta);
                player.sendMessage(Messages.prefix + ChatColor.YELLOW + "Successfully repaired your held item!");
            } else {

                player.sendMessage(Messages.prefix + ChatColor.RED + "Please hold something in your hand to fix it.");
                return true;
            }
        }

        if (args[0].equalsIgnoreCase("all") || args[0].equalsIgnoreCase("*")) {

            if (!player.hasPermission("kernel.fix.all")) {
                player.sendMessage(Messages.permissionMessage);
                return true;
            }

            for (ItemStack item : player.getInventory().getContents()) {
                if (item == null) continue;

                if (item.getItemMeta() instanceof Damageable meta) {
                    meta.setDamage(0);
                    item.setItemMeta(meta);
                }
            }

            player.sendMessage(Messages.prefix + ChatColor.YELLOW + "Successfully repaired your whole inventory!");
            return true;
        }

        player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: /fix <hand|all>");
        return true;
    }
}
