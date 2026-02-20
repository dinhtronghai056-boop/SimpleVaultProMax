package me.simplevault;

import org.bukkit.plugin.java.JavaPlugin;

public class SimpleVaultPro extends JavaPlugin {

    private static SimpleVaultPro instance;
    private VaultManager vaultManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        vaultManager = new VaultManager(this);

        getCommand("kho").setExecutor((sender, command, label, args) -> {
            if (!(sender instanceof org.bukkit.entity.Player player)) return true;
            if (!player.hasPermission("kho.use")) return true;

            VaultGUI.open(player);
            return true;
        });

        getServer().getPluginManager().registerEvents(new VaultListener(), this);
        getServer().getPluginManager().registerEvents(new OreListener(), this);
    }

    public static SimpleVaultPro get() {
        return instance;
    }

    public VaultManager getVaultManager() {
        return vaultManager;
    }
}
