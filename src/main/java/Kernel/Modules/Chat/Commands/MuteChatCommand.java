package Kernel.Modules.Chat.Commands;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MuteChatCommand implements CommandExecutor {

    public static boolean chatMuted = false;

    public void toggleMuteChat(Player player) {
        Bukkit.broadcastMessage(Messages.prefix + ChatColor.RED + "Chat has been " + (chatMuted ? "unmuted" : "muted") + " by " + ChatColor.AQUA + player.getName());
        chatMuted = !chatMuted;
    }

    @Override
    public boolean onCommand(CommandSender player, Command command, String label, String [] args) {

        if (!(player instanceof Player)) {
            Bukkit.broadcastMessage(Messages.prefix + ChatColor.RED + "Chat has been " + (chatMuted ? "unmuted" : "muted") + " by " + ChatColor.AQUA + "Console");
            chatMuted = !chatMuted;
            return true;
        }

        if (!player.hasPermission("kernel.chat.mutechat.admin")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        toggleMuteChat((Player) player);
        return true;
    }
}

