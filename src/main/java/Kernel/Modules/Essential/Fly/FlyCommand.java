package Kernel.Modules.Essential.Fly;

import Kernel.Core.Utilities.Messages;
import com.destroystokyo.paper.event.player.PlayerReadyArrowEvent;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FlyCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender player, Command command, String label, String [] args) {

        if (!(player instanceof Player)) {
            player.sendMessage("Only players can execute this command!");
            return true;
        }

        if (!player.hasPermission("kernel.fly.use")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (((Player) player).getAllowFlight()) {
            ((Player) player).setAllowFlight(false);
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Flying disabled!");
        } else {
            ((Player) player).setAllowFlight(true);
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Flying enabled!");
        }
        return true;
    }
}
