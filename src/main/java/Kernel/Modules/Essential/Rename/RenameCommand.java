package Kernel.Modules.Essential.Rename;

import Kernel.Core.Utilities.Messages;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class RenameCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("only players can execute this command!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.rename.use")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length < 1) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: /rename <name>");
            return true;
        }

        ItemStack item = player.getInventory().getItemInMainHand();

        if (item == null || item.getType().isAir()) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "You must be holding an item!");
            return true;
        }

        ItemMeta meta = item.getItemMeta();

        if (meta == null) {
            return true;
        }

        String name = String.join(" ", args);
        name = ChatColor.translateAlternateColorCodes('&', name);

        meta.setDisplayName(name);
        item.setItemMeta(meta);

        player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "You item has been renamed to " + name);
        player.updateInventory();

        return true;
    }
}
