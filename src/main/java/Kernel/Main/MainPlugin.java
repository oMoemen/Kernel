package Kernel.Main;

import Kernel.Core.Utilities.ConfigManager;
import Kernel.Core.Utilities.Messages;
import Kernel.Main.Commands.KernelCommand;
import Kernel.Main.Modules.ModuleManager;
import Kernel.Modules.Chat.Modules.*;
import Kernel.Modules.Chat.Utilities.ChatConfig;
import Kernel.Modules.Chat.Utilities.LagConfig;
import Kernel.Modules.Essential.Fly.FlyModule;
import Kernel.Modules.Lag.ClearLag.ClearLagModule;
import org.bukkit.plugin.java.JavaPlugin;

public final class MainPlugin extends JavaPlugin {

    private ModuleManager moduleManager;
    private LagConfig lagConfig;
    private ConfigManager configManager;
    private ChatConfig chatConfig;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        ConfigManager configManager = new ConfigManager(this);

        getCommand("kernel").setExecutor(new KernelCommand(configManager));

        this.chatConfig = new ChatConfig(this);
        this.lagConfig = new LagConfig(this);

        Messages.loadKernel(this);
        Messages.loadChat(new ChatConfig(this));
        Messages.loadLag(new LagConfig(this));

        moduleManager = new ModuleManager();

        loadModulesFromConfig();

        moduleManager.enableAll();

        getLogger().info(Messages.prefix + "Kernel enabled");
    }

    @Override
    public void onDisable() {
        if (moduleManager != null) {
            moduleManager.disableAll();
        }

        getLogger().info(Messages.prefix + "Kernel disabled");
    }

    public void loadModulesFromConfig() {

        if (getConfig().getBoolean("modules.chat-filter")) {
            moduleManager.register(new ChatFilterModule(this));
        }

        if (getConfig().getBoolean("modules.mute-chat")) {
            moduleManager.register(new MuteChatModule(this));
        }

        if (getConfig().getBoolean("modules.clear-chat")) {
            moduleManager.register(new ClearChatModule(this));
        }

        if (getConfig().getBoolean("modules.broadcast")) {
            moduleManager.register(new BroadcastModule(this));
        }

        if (getConfig().getBoolean("modules.chat-cooldown")) {
            moduleManager.register(new ChatCooldownModule(this, configManager));
        }

        if (getConfig().getBoolean("modules.clear-lag")) {
            moduleManager.register(new ClearLagModule(this, lagConfig));
        }

        if (getConfig().getBoolean("modules.fly")) {
            moduleManager.register(new FlyModule(this));
        }
    }
}
