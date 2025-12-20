package Kernel.Modules.Moderation.Staff.StaffChat;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.UUID;

public class StaffChatListener implements Listener {

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();
        String message = event.getMessage();

        UUID playerUUID = player.getUniqueId();

        if (StaffChatCommand.staffChatEnabled.contains(playerUUID)) {

            event.setCancelled(true);
            for (Player loopedPlayer : Bukkit.getOnlinePlayers()) {

                if (loopedPlayer.hasPermission("kernel.staff.staffchat")) {

                    loopedPlayer.sendMessage(Messages.staffChatPrefix + ChatColor.WHITE + message);
                }
            }
        }
    }
}
