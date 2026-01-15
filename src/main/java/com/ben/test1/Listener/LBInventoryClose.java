package com.ben.test1.Listener;

import com.ben.test1.Data;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class LBInventoryClose implements Listener {
    @EventHandler
    public void onInventoryClose(InventoryCloseEvent e){
        Inventory inv = e.getInventory();
        if(inv.getTitle().equals(ChatColor.DARK_PURPLE + "LootBag")){
            ItemStack[] playerInv = inv.getContents();
            Data.LOOT_BAGS.put(e.getPlayer().getUniqueId(), playerInv);
        }
    }
    @EventHandler
    public void onDie(PlayerDeathEvent e){
        Player p = e.getEntity();
        ItemStack[] dieInv = Data.LOOT_BAGS.get(p.getUniqueId());
        if(dieInv != null){
            for (ItemStack item : dieInv){
                if (item != null){
                    p.getWorld().dropItemNaturally(p.getLocation(),item);
                }

            }
            Data.LOOT_BAGS.remove(p.getUniqueId());
        }
    }
    @EventHandler
    public void onQuit(PlayerQuitEvent e){
        Player p = e.getPlayer();
        ItemStack[] quitInv = Data.LOOT_BAGS.get(p.getUniqueId());
        if(quitInv != null){
            for (ItemStack itemquit : quitInv){
                if(itemquit != null){
                    p.getWorld().dropItemNaturally(p.getLocation(),itemquit);
                }
                Data.LOOT_BAGS.remove(p.getUniqueId());
            }
        }

    }
}
