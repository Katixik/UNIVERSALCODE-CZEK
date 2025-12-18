package commands;

import dev.rollczi.litecommands.annotations.argument.Arg;
import dev.rollczi.litecommands.annotations.command.Command;
import dev.rollczi.litecommands.annotations.context.Context;
import dev.rollczi.litecommands.annotations.execute.Execute;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import config.PluginConfig;
import utills.ItemBuilder;

import java.util.Map;
import java.util.UUID;

@Command(name = "czek")
public class CzekCommand {

    private final Economy econ;
    private final PluginConfig cfg;
    private final Plugin plugin;
    private final org.bukkit.NamespacedKey idKey;
    private final org.bukkit.NamespacedKey amountKey;

    public CzekCommand(Plugin plugin, Economy econ, PluginConfig cfg) {
        this.plugin = plugin;
        this.econ = econ;
        this.cfg = cfg;
        this.idKey = new org.bukkit.NamespacedKey(plugin, "czek_id");
        this.amountKey = new org.bukkit.NamespacedKey(plugin, "czek_kwota");
    }

    @Execute
    void onCzek(@Context Player p, @Arg double kwota) {

        if (Double.isNaN(kwota) || Double.isFinite(kwota) || kwota <= 0) {
            cfg.czek_zbyt_duza_kwota.send(p);
            return;

        }


        if (kwota < cfg.czek_minAmount) {
            cfg.czek_zbyt_duza_kwota.send(p, Map.of("AMOUNT", kwota));
            return;
        }

        if (kwota > cfg.czek_maxAmount) {
            cfg.czek_zbyt_duza_kwota.send(p, Map.of("AMOUNT", kwota));
            return;
        }

        if (econ.getBalance(p) < kwota) {
            cfg.czek_brak_srodkow.send(p, Map.of("AMOUNT", kwota));
            return;
        }

        econ.withdrawPlayer(p, kwota);

        String id = cfg.czek_idPrefix + UUID.randomUUID().toString().substring(0, 12);

        ItemStack czek = new ItemBuilder(Material.PAPER)
                .setName(cfg.czek_name, Map.of("AMOUNT", kwota, "ID", id))
                .setLore(cfg.czek_lore, Map.of(
                        "AMOUNT", kwota,
                        "ID", id,
                        "PLAYER", p.getName()

                ))
                .toItemStack();

        ItemMeta meta = czek.getItemMeta();
        if (meta != null) {
            PersistentDataContainer data = meta.getPersistentDataContainer();
            data.set(idKey, PersistentDataType.STRING, id);
            data.set(amountKey, PersistentDataType.DOUBLE, kwota);
            meta.setCustomModelData(cfg.czek_modeldata);
            czek.setItemMeta(meta);
        }

        Map<Integer, ItemStack> notStored = p.getInventory().addItem(czek);
        if (!notStored.isEmpty()) {
            p.getWorld().dropItemNaturally(p.getLocation(), czek);
        }

        cfg.czek_utworzony.send(p, Map.of("AMOUNT", kwota, "ID", id));
    }
}
