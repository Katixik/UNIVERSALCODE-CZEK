package pl.katix;

import commands.CzekCommand;
import commands.CzekReload;
import config.PluginConfig;
import data.CzekData;
import events.CzekEvents;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import dev.rollczi.litecommands.LiteCommands;
import dev.rollczi.litecommands.bukkit.LiteBukkitFactory;
import dev.rollczi.litecommands.message.LiteMessages;
import eu.okaeri.injector.annotation.Inject;
import eu.okaeri.platform.bukkit.OkaeriBukkitPlugin;
import eu.okaeri.platform.core.annotation.Register;
import eu.okaeri.platform.core.plan.ExecutionPhase;
import eu.okaeri.platform.core.plan.Planned;
import handlers.CooldownHandler;
import handlers.InvalidUsageCmdHandler;
import handlers.NoPermissionHandler;

import java.util.Set;

@Register(PluginConfig.class)
public class Main extends OkaeriBukkitPlugin {

    @Inject
    private PluginConfig config;

    private LiteCommands<CommandSender> liteCommands;
    private Economy economy;
    private CzekData czekData;

    @Planned(ExecutionPhase.PRE_SETUP)
    void preSetup() {}

    @Planned(ExecutionPhase.STARTUP)
    void startUp() {
        if (!setupEconomy()) {
            getLogger().info("Vault nie został znaleziony. Plugin wyłączony!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        this.czekData = new CzekData(this);

        NamespacedKey czekKey = new NamespacedKey(this, "czek_id");

        liteCommands = LiteBukkitFactory.builder("core", this)
                .commands(
                        new CzekCommand(this, economy, config),
                        new CzekReload(config)
                )
                .invalidUsage(new InvalidUsageCmdHandler())
                .message(LiteMessages.MISSING_PERMISSIONS, (invocation, permission) ->
                        NoPermissionHandler.handleNoPermission(invocation.sender(), permission.asJoinedText()))
                .message(LiteMessages.COMMAND_COOLDOWN, (invocation, cooldownState) ->
                        CooldownHandler.handleCooldown(invocation.sender(), cooldownState))
                .build();

        Bukkit.getPluginManager().registerEvents(new CzekEvents(this, economy, czekData, config), this);

        getLogger().info("Plugin UniversalCzek został włączony!");
    }

    @Planned(ExecutionPhase.SHUTDOWN)
    void shutdown() {
        if (czekData != null) {
            czekData.save();
            getLogger().info("Zapisano dane czeków przy wyłączaniu pluginu.");
        }
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;
        var rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        economy = rsp.getProvider();
        return economy != null;
    }

    public Economy getEconomy() {
        return economy;
    }

    public CzekData getCzekData() {
        return czekData;
    }
}
