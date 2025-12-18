package Kernel.Modules.Chat.Commands;

import Kernel.Core.Utilities.Messages;
import Kernel.Main.Modules.ModuleManager; // or wherever your ModuleManager is
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class BroadcastCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("kernel.chat.broadcast")) {
            sender.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(Messages.helpBroadcastMessage);
            return true;
        }

        String message = String.join(" ", args);
        message = ChatColor.translateAlternateColorCodes('&', message);

        Bukkit.broadcastMessage(Messages.broadcastPrefix + message);
        return true;
    }
}
