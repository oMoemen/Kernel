package Kernel.Modules.Essential.TPA.Listener;

import Kernel.Core.Utilities.Messages;
import Kernel.Modules.Essential.TPA.Utilties.TPAData;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.scheduler.BukkitTask;

public class WarmUpListener implements Listener {
    @EventHandler
    public void onMove(PlayerMoveEvent event) {

        Player player = event.getPlayer();

        if (event.getFrom().getBlockX() == event.getTo().getBlockX()
                && event.getFrom().getBlockY() == event.getTo().getBlockY()
                && event.getFrom().getBlockZ() == event.getTo().getBlockZ()) {
            return;
        }

        BukkitTask task =  TPAData.warmups.remove(player.getUniqueId());

        if (task != null) {
            task.cancel();
            player.sendMessage(Messages.prefix + ChatColor.RED + "Teleport cancelled because you moved.");
        }
    }
}
