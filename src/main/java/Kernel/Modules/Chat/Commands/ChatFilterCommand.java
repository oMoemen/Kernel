package Kernel.Modules.Chat.Commands;

import Kernel.Modules.Chat.Utilities.ChatFilterStorage;
import Kernel.Core.Utilities.Messages;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ChatFilterCommand implements CommandExecutor {

    private final ChatFilterStorage storage;

    public ChatFilterCommand(ChatFilterStorage storage) {
        this.storage = storage;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Kernel » Only players can use this command.");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("kernel.chat.chatfilter.admin")) {
            player.sendMessage(Messages.permissionMessage);
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(Messages.helpChatFilterMessage);
            return true;
        }

        if (args[0].equalsIgnoreCase("add")) {

            if (args.length < 2) {
                player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/chatfilter add " + ChatColor.YELLOW + "<word>");
                return true;
            }

            storage.addChatFilterWord(args[1], player);
            return true;
        }

        if (args[0].equalsIgnoreCase("remove") || args[0].equalsIgnoreCase("delete")) {

            if (args.length < 2) {
                player.sendMessage(Messages.prefix + ChatColor.RED + "Usage: " + ChatColor.LIGHT_PURPLE + "/chatfilter remove" + ChatColor.YELLOW + "<word>");
                return true;
            }

            storage.removeChatFilterWord(args[1], player);
            return true;
        }

        if (args[0].equalsIgnoreCase("list")) {
            player.sendMessage(Messages.prefix + ChatColor.LIGHT_PURPLE + "Chatfilter Words List: " +
                    ChatColor.GREEN + storage.listChatFilterWords().toString());
            return true;
        }

        player.sendMessage(Messages.helpChatFilterMessage);
        return true;
    }
}
