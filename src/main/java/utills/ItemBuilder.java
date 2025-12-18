package utills;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ItemBuilder {

    private final ItemStack item;
    private final ItemMeta meta;

    public ItemBuilder(Material material) {
        this.item = new ItemStack(material);
        this.meta = item.getItemMeta();
    }

    public ItemBuilder setName(String name, Map<String, Object> placeholders) {
        this.meta.setDisplayName(ChatUtil.fixColor(name, placeholders));
        return this;
    }

    public ItemBuilder setLore(List<String> lore, Map<String, Object> placeholders) {
        List<String> newLore = new ArrayList<>();
        for (String line : lore) {
            newLore.add(ChatUtil.fixColor(line, placeholders));
        }
        this.meta.setLore(newLore);
        return this;
    }

    public <T, Z> ItemBuilder withKey(NamespacedKey key, PersistentDataType<T, Z> type, Z value) {
        PersistentDataContainer data = this.meta.getPersistentDataContainer();
        data.set(key, type, value);
        return this;
    }

    public ItemBuilder addFlags(ItemFlag... flags) {
        this.meta.addItemFlags(flags);
        return this;
    }

    public ItemBuilder fixColors() {
        return this;
    }

    public ItemStack toItemStack() {
        this.item.setItemMeta(this.meta);
        return this.item;
    }
}
