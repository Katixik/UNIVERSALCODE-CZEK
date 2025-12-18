package data;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class CzekData {

    private final Plugin plugin;
    private final File file;
    private FileConfiguration config;
    private final Set<String> usedChecks = new HashSet<>();

    public CzekData(Plugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "data/used-checks.yml");
        load();
    }

    public void load() {
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            config = YamlConfiguration.loadConfiguration(file);

            if (config.isSet("used")) {
                usedChecks.addAll(config.getStringList("used"));
            }

            plugin.getLogger().info("Załadowano " + usedChecks.size() + " wykorzystanych czeków.");
        } catch (IOException e) {
            plugin.getLogger().severe("Nie udało się załadować pliku used-checks.yml!");
            e.printStackTrace();
        }
    }

    public void save() {
        try {
            config.set("used", usedChecks.toArray());
            config.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("Nie udało się zapisać pliku used-checks.yml!");
            e.printStackTrace();
        }
    }

    public boolean isUsed(String id) {
        return usedChecks.contains(id);
    }

    public void addUsed(String id) {
        usedChecks.add(id);
        save();
    }

    public Set<String> getUsedChecks() {
        return usedChecks;
    }
}
