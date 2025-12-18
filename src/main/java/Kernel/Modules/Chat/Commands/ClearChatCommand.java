package Kernel.Modules.Chat.Commands;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ClearChatCommand implements CommandExecutor {
    public boolean onCommand(CommandSender player, Command command, String label, String [] args) {

        if (!(player instanceof Player)) {
            Bukkit.broadcastMessage(Messages.prefix + ChatColor.GOLD + "Chat has been cleared by " + ChatColor.AQUA + "Console");
            return true;
        }

        if (!player.hasPermission("kernel.chat.clearchat")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        for (int i = 0; i < 200; i++) {
            Bukkit.broadcastMessage(" ");
        }
        Bukkit.broadcastMessage(Messages.prefix + ChatColor.GOLD + "Chat has been cleared by " + ChatColor.AQUA + player.getName());
        return true;
    }
}

