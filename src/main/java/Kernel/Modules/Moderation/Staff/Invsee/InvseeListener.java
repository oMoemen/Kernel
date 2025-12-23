package Kernel.Modules.Moderation.Staff.Invsee;

import Kernel.Core.Utilities.Messages;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InvseeListener implements Listener {
    @EventHandler
    public void onInvseeClick(InventoryClickEvent event) {

        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }

        if (!(event.getInventory().getHolder() instanceof Player)) {
            return;
        }

        Player viewer = (Player) event.getWhoClicked();
        Player owner = (Player) event.getInventory().getHolder();

        if (!viewer.equals(owner)) {

            if (!viewer.hasPermission("kernel.invsee.admin")) {
                viewer.sendMessage(Messages.prefix + ChatColor.RED + "You aren't allowed to make changes to other player's inventories");
                return;
            }

        }
    }
}
