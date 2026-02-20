package me.simplevault;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;

public class OreListener implements Listener {

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();
        if (p.getGameMode() != GameMode.SURVIVAL) return;

        Material type = e.getBlock().getType();
        if (!type.name().contains("ORE")) return;

        e.setDropItems(false);

        ItemStack tool = p.getInventory().getItemInMainHand();

        if (tool.containsEnchantment(Enchantment.SILK_TOUCH)) {
            SimpleVaultPro.get().getVaultManager().add(p.getUniqueId(), type, 1);
            return;
        }

        Collection<ItemStack> drops = e.getBlock().getDrops(tool);

        for (ItemStack drop : drops) {
            SimpleVaultPro.get().getVaultManager()
                    .add(p.getUniqueId(), drop.getType(), drop.getAmount());
        }
    }
}
