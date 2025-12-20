package Kernel.Core.Utilities;

import Kernel.Main.MainPlugin;
import Kernel.Modules.Chat.Utilities.ChatConfig;
import Kernel.Modules.Chat.Utilities.LagConfig;
import Kernel.Modules.Moderation.Utilities.ModerationConfig;
import org.bukkit.plugin.java.JavaPlugin;

public class ConfigManager {

    private final JavaPlugin plugin;
    private final ChatConfig chatConfig;
    private final LagConfig lagConfig;
    private final MainPlugin mainPlugin;
    private final ModerationConfig moderationConfig;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.chatConfig = new ChatConfig(plugin);
        this.lagConfig = new LagConfig(plugin);
        this.mainPlugin = (MainPlugin) plugin;
        this.moderationConfig = new ModerationConfig(plugin);
    }

    public void reloadAll() {
        plugin.reloadConfig();
        chatConfig.reload();
        lagConfig.reload();
        moderationConfig.reload();
        Messages.loadKernel((MainPlugin) plugin);
        Messages.loadChat(new ChatConfig(plugin));
        Messages.loadLag(new LagConfig(plugin));
        mainPlugin.loadModulesFromConfig();
    }

    public ChatConfig chat() {
        return chatConfig;
    }

    public LagConfig clearlag() {
        return lagConfig;
    }
}
