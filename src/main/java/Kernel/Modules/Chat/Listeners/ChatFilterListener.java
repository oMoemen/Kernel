package Kernel.Modules.Chat.Listeners;

import Kernel.Core.Utilities.Messages;
import Kernel.Modules.Chat.Utilities.ChatFilterStorage;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.Locale;

public class ChatFilterListener implements Listener {

    private final ChatFilterStorage storage;

    public ChatFilterListener(ChatFilterStorage storage) {
        this.storage = storage;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();

        if (player.hasPermission("kernel.chat.chatfilter.bypass")) {
            return;
        }

        String originalMessage = event.getMessage();
        String normalizedMessage = normalize(originalMessage);

        for (String bannedWord : storage.listChatFilterWords()) {

            String normalizedBanned = normalize(bannedWord);
            if (normalizedBanned.isEmpty()) continue;

            if (normalizedMessage.contains(normalizedBanned)) {
                handleViolation(event, player, bannedWord);
                return;
            }
        }
    }

    private void handleViolation(AsyncPlayerChatEvent event, Player player, String bannedWord) {

        event.setCancelled(true);

        // Back to main thread for Bukkit API usage
        Bukkit.getScheduler().runTask(
                Bukkit.getPluginManager().getPlugins()[0],
                () -> {

                    player.sendMessage(ChatColor.RED + "You aren't allowed to say that word!");

                    String notifyMessage =
                            Messages.alertMessage +
                                    ChatColor.RED + "Player " +
                                    ChatColor.DARK_RED + player.getName() +
                                    ChatColor.RED + " tried to say " +
                                    ChatColor.WHITE + bannedWord;

                    for (Player staff : Bukkit.getOnlinePlayers()) {
                        if (staff.hasPermission("kernel.chat.chatfilter.notify")) {
                            staff.sendMessage(notifyMessage);
                        }
                    }
                }
        );
    }

    private String normalize(String input) {
        return input.toLowerCase(Locale.ENGLISH)
                .replace("0", "o")
                .replace("1", "i")
                .replace("@", "a")
                .replace("3", "e")
                .replace("4", "a")
                .replace("5", "s")
                .replace("7", "t")
                .replace("$", "s")
                .replace("!", "i")
                .replaceAll("[^a-z]", "");
    }
}
