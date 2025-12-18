package Kernel.Core.Utilities;

import Kernel.Modules.Chat.Utilities.ChatConfig;
import Kernel.Main.MainPlugin;
import Kernel.Modules.Chat.Utilities.LagConfig;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public class Messages {

    /* =========================
       Kernel / Global messages
       ========================= */

    public static String prefix;
    public static String permissionMessage;
    public static String reloadMessage;

    /* =========================
       Chat module messages
       ========================= */

    public static String alertMessage;
    public static String broadcastPrefix;

    public static String helpBroadcastMessage;
    public static String helpChatManagerMessage;
    public static String helpChatFilterMessage;
    public static String helpMessage;

    /* =========================
       Lag messages
       ========================= */

    public static String clearlagPrefix;

    /* =========================
       Loaders
       ========================= */

    // Load messages from config.yml
    public static void loadKernel(MainPlugin plugin) {

        prefix = color(plugin.getConfig().getString("messages.prefix"));
        permissionMessage = color(plugin.getConfig().getString("messages.permissionMessage"));
        alertMessage = color(plugin.getConfig().getString("messages.alertMessage"));
        reloadMessage = color(plugin.getConfig().getString("messages.reloadMessage"));
    }

    // Load messages from chat.yml
    public static void loadChat(ChatConfig chatConfig) {

        broadcastPrefix = color(chatConfig.get().getString("messages.broadcastPrefix"));

        helpBroadcastMessage = color(chatConfig.get().getString("messages.helpBroadcastMessage"));
        helpChatManagerMessage = color(chatConfig.get().getString("messages.helpChatManagerMessage"));
        helpChatFilterMessage = color(chatConfig.get().getString("messages.helpChatFilterMessage"));
        helpMessage = color(chatConfig.get().getString("messages.helpMessage"));
    }

    // Load messageges from lag.yml
    public static void loadLag(LagConfig lagConfig) {
        clearlagPrefix = color(lagConfig.get().getString("messages.clearlagPrefix"));
    }

    /* =========================
       Utils
       ========================= */

    private static String color(String msg) {
        return msg == null ? "" : ChatColor.translateAlternateColorCodes('&', msg);
    }

    public static void reloadMessages(MainPlugin plugin) {
        plugin.reloadConfig();

        ChatConfig chatConfig = new ChatConfig(plugin);
        chatConfig.reload();

        LagConfig lagConfig = new LagConfig(plugin);
        lagConfig.reload();

        loadKernel(plugin);
        loadChat(chatConfig);
        loadLag(lagConfig);
    }
}
