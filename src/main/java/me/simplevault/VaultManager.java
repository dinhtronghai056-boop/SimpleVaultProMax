package me.simplevault;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class VaultManager {

    private final File file;
    private final FileConfiguration config;

    public VaultManager(SimpleVaultPro plugin) {
        file = new File(plugin.getDataFolder(), "data.yml");
        if (!file.exists()) plugin.saveResource("data.yml", false);
        config = YamlConfiguration.loadConfiguration(file);
    }

    public void add(UUID uuid, Material mat, int amount) {
        String path = uuid + "." + mat.name();
        int current = config.getInt(path);
        config.set(path, current + amount);
        save();
    }

    public void remove(UUID uuid, Material mat, int amount) {
        String path = uuid + "." + mat.name();
        int current = config.getInt(path);
        int newAmount = Math.max(0, current - amount);
        config.set(path, newAmount);
        save();
    }

    public int get(UUID uuid, Material mat) {
        return config.getInt(uuid + "." + mat.name());
    }

    public Map<Material, Integer> getAll(UUID uuid) {
        Map<Material, Integer> map = new HashMap<>();
        if (!config.contains(uuid.toString())) return map;

        for (String key : config.getConfigurationSection(uuid.toString()).getKeys(false)) {
            map.put(Material.valueOf(key), config.getInt(uuid + "." + key));
        }
        return map;
    }

    private void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
