package Kernel.Modules.Essential.Fly;

import Kernel.Core.Utilities.Messages;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FlySpeedCommand implements CommandExecutor {

    float speed;

    private boolean isNumber(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this commands!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.fly.flyspeed")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length != 1) {
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "You current fly speed: " + ChatColor.WHITE + player.getFlySpeed());
            return true;
        }

        try {
            speed = Float.parseFloat(args[0]);
        } catch (NumberFormatException e) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/flyspeed <number>");
            return true;
        }

        if (speed < 1 || speed > 10) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "Fly speed must be between " + ChatColor.WHITE + "1-10");
            return true;
        }

        float flySpeed = speed / 10.0f;
        player.setFlySpeed(flySpeed);
        player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Your fly speed has been set to " + ChatColor.WHITE + speed);
        return true;
    }
}
