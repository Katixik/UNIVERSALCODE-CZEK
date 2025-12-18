package handlers;

import dev.rollczi.litecommands.cooldown.CooldownState;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import utills.ChatUtil;
import utills.TimeUtil;

import java.time.Duration;

public class CooldownHandler {

    public static String handleCooldown(CommandSender sender, CooldownState cooldownState) {
        Duration remainingDuration = cooldownState.getRemainingDuration();
        String formattedTime = TimeUtil.convertTime(remainingDuration.toMillis());

        if (sender instanceof Player player) {
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
        }

        return ChatUtil.fixColor("&#FF0000✘ &8| &cNastępny raz tej komende będziesz mógł użyć za &#FF0000" + formattedTime);
    }
}
