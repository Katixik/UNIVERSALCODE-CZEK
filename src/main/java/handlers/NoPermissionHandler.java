package handlers;

import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import utills.ChatUtil;

public class NoPermissionHandler {

    public static String handleNoPermission(CommandSender sender, String permission) {
        if (sender instanceof Player player) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
        }
        return ChatUtil.fixColor("&#FF0000✘ &8| &cNie posiadasz uprawnień &8(&#FF0000" + permission + "&8)");
    }
}
