package Kernel.Modules.Essential.Heal;

import Kernel.Core.Utilities.Messages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HealCommand implements CommandExecutor {

    public static void healPlayer(Player player) {
        player.setHealth(player.getMaxHealth());
        player.setSaturation(20);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command in the console!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.heal.use")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length == 0) {
            healPlayer(player);
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "You have been healed!");
            return true;
        }

        if (args[0].equalsIgnoreCase("*") || args[0].equalsIgnoreCase("all")) {
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "All players have been healed!");
            for (Player loopedPlayer : Bukkit.getOnlinePlayers()) {
                healPlayer(loopedPlayer);
                loopedPlayer.sendMessage(ChatColor.LIGHT_PURPLE + "You have been healed!");
                return true;
            }
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "This player is not online!");
            return true;
        }

        player.sendMessage(Messages.prefix + ChatColor.AQUA + target.getName() + ChatColor.LIGHT_PURPLE + "has been healed!");
        target.sendMessage(ChatColor.LIGHT_PURPLE + "You have been healed!");
        healPlayer(target);
        return true;
    }
}
