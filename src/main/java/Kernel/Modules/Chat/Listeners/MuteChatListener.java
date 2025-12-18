package Kernel.Modules.Chat.Listeners;

import Kernel.Modules.Chat.Commands.MuteChatCommand;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class MuteChatListener implements Listener {

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();

        if (MuteChatCommand.chatMuted) {
            if (!player.hasPermission("kernel.chat.mutechat.bypass")) {
                event.setCancelled(true);
                player.sendMessage(ChatColor.RED + "Sorry, chat is currently muted!");
            }
        }
    }
}

