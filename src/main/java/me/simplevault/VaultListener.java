package me.simplevault;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.*;

public class VaultListener implements Listener {

    @EventHandler
    public void onRightClick(PlayerInteractEvent e) {
        if (!e.getAction().isRightClick()) return;

        Player p = e.getPlayer();
        ItemStack item = p.getInventory().getItemInMainHand();
        if (item == null || item.getType() == Material.AIR) return;

        if (item.getType().name().contains("SHULKER_BOX")) return;

        SimpleVaultPro.get().getVaultManager()
                .add(p.getUniqueId(), item.getType(), item.getAmount());

        p.getInventory().setItemInMainHand(null);
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!e.getView().getTitle().equals("Kho Của Bạn")) return;
        e.setCancelled(true);

        Player p = (Player) e.getWhoClicked();
        ItemStack item = e.getCurrentItem();
        if (item == null) return;

        Material mat = item.getType();
        int stored = SimpleVaultPro.get().getVaultManager().get(p.getUniqueId(), mat);

        if (e.isShiftClick()) {
            give(p, mat, stored);
            SimpleVaultPro.get().getVaultManager().remove(p.getUniqueId(), mat, stored);
        } else {
            int amount = Math.min(64, stored);
            give(p, mat, amount);
            SimpleVaultPro.get().getVaultManager().remove(p.getUniqueId(), mat, amount);
        }

        VaultGUI.open(p);
    }

    private void give(Player p, Material mat, int amount) {
        while (amount > 0) {
            int give = Math.min(64, amount);
            p.getInventory().addItem(new ItemStack(mat, give));
            amount -= give;
        }
    }
}
