package events;

import config.PluginConfig;
import data.CzekData;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import pl.katix.Main;

import java.util.Map;

public class CzekEvents implements Listener {

    private final Main plugin;
    private final Economy economy;
    private final CzekData czekData;
    private final PluginConfig config;
    private final NamespacedKey idKey;
    private final NamespacedKey amountKey;

    public CzekEvents(Main plugin, Economy economy, CzekData czekData, PluginConfig config) {
        this.plugin = plugin;
        this.economy = economy;
        this.czekData = czekData;
        this.config = config;
        this.idKey = new NamespacedKey(plugin, "czek_id");
        this.amountKey = new NamespacedKey(plugin, "czek_kwota");
    }

    @EventHandler
    public void onCzekUse(PlayerInteractEvent e) {
        ItemStack item = e.getItem();
        if (item == null || item.getType() != Material.PAPER) return;
        if (!item.hasItemMeta()) return;

        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        PersistentDataContainer data = meta.getPersistentDataContainer();
        String id = data.get(idKey, PersistentDataType.STRING);
        Double kwota = data.get(amountKey, PersistentDataType.DOUBLE);
        if (id == null || kwota == null) return;

        Player p = e.getPlayer();


        economy.depositPlayer(p, kwota);

        czekData.addUsed(id);

        item.setAmount(0);

        config.czek_wyplacony.send(p, Map.of("PLAYER", p.getName(), "AMOUNT", kwota));

        e.setCancelled(true);
    }
}
