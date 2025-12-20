package Kernel.Modules.Chat.Listeners;

import Kernel.Modules.Chat.Commands.MuteChatCommand;
import Kernel.Modules.Moderation.Staff.StaffChat.StaffChatCommand;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.UUID;

public class MuteChatListener implements Listener {

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();

        UUID playerUUID = player.getUniqueId();

        if (MuteChatCommand.chatMuted) {
            if (!player.hasPermission("kernel.chat.mutechat.bypass")) {
                event.setCancelled(true);
                if (!StaffChatCommand.staffChatEnabled.contains(playerUUID)) {
                    player.sendMessage(ChatColor.RED + "Sorry, chat is currently muted!");
                }
            }
        }
    }
}

