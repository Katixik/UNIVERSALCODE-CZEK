package commands;

import config.PluginConfig;
import dev.rollczi.litecommands.annotations.command.Command;
import dev.rollczi.litecommands.annotations.context.Context;
import dev.rollczi.litecommands.annotations.execute.Execute;
import eu.okaeri.commands.bukkit.annotation.Permission;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command(name = "adminczek")
@Permission("universalcode.czek.admin")
public class CzekReload {

    private final PluginConfig pluginConfig;

    public CzekReload(PluginConfig pluginConfig) {
        this.pluginConfig = pluginConfig;
    }

    @Execute(name = "reload")
    public void reload(@Context CommandSender sender) {

        try {
            pluginConfig.load();
            pluginConfig.reload.send(sender);
        } catch (Exception e) {
            pluginConfig.bladreload.send(sender);
            e.printStackTrace();
        }
    }
}
