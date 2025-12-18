package Kernel.Main.Commands;

import Kernel.Core.Utilities.ConfigManager;
import Kernel.Core.Utilities.Messages;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class KernelCommand implements CommandExecutor {

    private final ConfigManager configManager;

    public KernelCommand(ConfigManager configManager) {
        this.configManager = configManager;
    }

    @Override
    public boolean onCommand (CommandSender player, Command command, String label, String [] args) {

        if (!player.hasPermission("kernel.use")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(Messages.helpMessage);
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {

            if (!player.hasPermission("kernel.reload")) {
                player.sendMessage(Messages.permissionMessage);
                return  true;
            }

            configManager.reloadAll();
            player.sendMessage(Messages.prefix + Messages.reloadMessage);
            return true;
        }

        player.sendMessage(Messages.helpMessage);
        return true;
    }
}