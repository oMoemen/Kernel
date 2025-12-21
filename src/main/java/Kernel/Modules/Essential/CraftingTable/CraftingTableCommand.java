package Kernel.Modules.Essential.CraftingTable;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public class CraftingTableCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("You can only execute this command as a player");
            return true;
        }

        Player player = (Player) sender;

        if (args.length != 0) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/craft");
            return true;
        }

        if (!player.hasPermission("kernel.craftingtable.use")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        player.sendMessage(Messages.prefix + ChatColor.GRAY + "Opening crafting table..");
        player.openWorkbench(null, true);
        return true;
    }
}
