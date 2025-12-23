package Kernel.Main;

import Kernel.Core.Utilities.ConfigManager;
import Kernel.Core.Utilities.Messages;
import Kernel.Main.Commands.KernelCommand;
import Kernel.Main.Modules.ModuleManager;
import Kernel.Modules.Chat.Modules.*;
import Kernel.Modules.Chat.Utilities.ChatConfig;
import Kernel.Modules.Chat.Utilities.EssentialsConfig;
import Kernel.Modules.Chat.Utilities.LagConfig;
import Kernel.Modules.Essential.Anvil.AnvilCommand;
import Kernel.Modules.Essential.Anvil.AnvilModule;
import Kernel.Modules.Essential.CraftingTable.CraftingTableModule;
import Kernel.Modules.Essential.EnderChest.EnderChestModule;
import Kernel.Modules.Essential.Fix.FixModule;
import Kernel.Modules.Essential.Fly.FlyModule;
import Kernel.Modules.Essential.Heal.HealModule;
import Kernel.Modules.Essential.Rename.RenameModule;
import Kernel.Modules.Essential.TPA.Utilties.TPAModule;
import Kernel.Modules.Lag.ClearLag.ClearLagModule;
import Kernel.Modules.Lag.SmartClearLag.SmartClearLagModule;
import Kernel.Modules.Moderation.Staff.Invsee.InvseeModule;
import Kernel.Modules.Moderation.Staff.StaffChat.StaffChatModule;
import Kernel.Modules.Moderation.Utilities.ModerationConfig;
import org.bukkit.plugin.java.JavaPlugin;

public final class MainPlugin extends JavaPlugin {

    private ModuleManager moduleManager;
    private LagConfig lagConfig;
    private ConfigManager configManager;
    private ChatConfig chatConfig;
    private ModerationConfig moderationConfig;
    private EssentialsConfig essentialsConfig;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        ConfigManager configManager = new ConfigManager(this);

        getCommand("kernel").setExecutor(new KernelCommand(configManager));

        this.chatConfig = new ChatConfig(this);
        this.lagConfig = new LagConfig(this);
        this.moderationConfig = new ModerationConfig(this);
        this.essentialsConfig = new EssentialsConfig(this);

        Messages.loadKernel(this);
        Messages.loadChat(new ChatConfig(this));
        Messages.loadLag(new LagConfig(this));
        Messages.loadModeration(new ModerationConfig(this));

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

        if (getConfig().getBoolean("modules.heal")) {
            moduleManager.register(new HealModule(this));
        }

        if (getConfig().getBoolean("modules.enderchest")) {
            moduleManager.register(new EnderChestModule(this));
        }

        if (getConfig().getBoolean("modules.staffchat")) {
            moduleManager.register(new StaffChatModule(this));
        }

        if (getConfig().getBoolean("modules.crafting-table")) {
            moduleManager.register(new CraftingTableModule(this));
        }

        if (getConfig().getBoolean("modules.anvil")) {
            moduleManager.register(new AnvilModule(this));
        }

        if (getConfig().getBoolean("modules.smart-clearlag")) {
            moduleManager.register(new SmartClearLagModule(this, lagConfig));
        }

        if (getConfig().getBoolean("modules.fix")) {
            moduleManager.register(new FixModule(this));
        }

        if (getConfig().getBoolean("modules.rename")) {
            moduleManager.register(new RenameModule(this));
        }

        if (getConfig().getBoolean("modules.invsee")) {
            moduleManager.register(new InvseeModule(this));
        }

        if (getConfig().getBoolean("modules.tpa")) {
            moduleManager.register(new TPAModule(this, essentialsConfig));
        }
    }
}
