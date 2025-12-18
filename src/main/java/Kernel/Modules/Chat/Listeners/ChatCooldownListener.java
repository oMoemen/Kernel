package Kernel.Modules.Chat.Listeners;

import Kernel.Core.Utilities.ConfigManager;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.text.DecimalFormat;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ChatCooldownListener implements Listener {

    private final ConfigManager configManager;

    private final Map<UUID, Long> lastChatTimes = new ConcurrentHashMap<>();

    private static final DecimalFormat TIME_FORMAT = new DecimalFormat("0.0");

    public ChatCooldownListener(ConfigManager configManager) {
        this.configManager = configManager;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();

        if (player.hasPermission("kernel.chat.chatcooldown.bypass")) {
            return;
        }

        int cooldownSeconds = Math.max(1, configManager.chat().getChatCooldown());

        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();

        long lastTime = lastChatTimes.getOrDefault(uuid, 0L);
        long cooldownMillis = cooldownSeconds * 1000L;

        long elapsed = now - lastTime;

        if (elapsed < cooldownMillis) {

            double remainingSeconds =
                    (cooldownMillis - elapsed) / 1000.0;

            event.setCancelled(true);
            player.sendMessage(
                    ChatColor.RED + "You must wait "
                            + ChatColor.WHITE + TIME_FORMAT.format(remainingSeconds)
                            + ChatColor.RED + " seconds before chatting again!"
            );
            return;
        }

        lastChatTimes.put(uuid, now);
    }
}
