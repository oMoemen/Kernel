package Kernel.Modules.Moderation.Staff.StaffChat;

import Kernel.Core.Utilities.Messages;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class StaffChatCommand implements CommandExecutor {

    public static Set<UUID> staffChatEnabled = new HashSet<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can execute this command!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.staff.staffchat")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        UUID playerUUID = player.getUniqueId();

        if (staffChatEnabled.contains(playerUUID)) {
            staffChatEnabled.remove(playerUUID);
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Staff chat " + ChatColor.RED + "disabled!");
        } else {
            staffChatEnabled.add(playerUUID);
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Staff chat " + ChatColor.GREEN + "enabled!");
        }
        return true;
    }
}
