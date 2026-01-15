package com.ben.test1.Listener;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class TPBowHit implements Listener {
    public final JavaPlugin plugin;

    public TPBowHit(JavaPlugin plugin) {
        this.plugin = plugin;

    }

    @EventHandler
    public void onBowTpHit(ProjectileHitEvent e){
        Player p = (Player) e.getEntity().getShooter();
        ItemStack arrowHit = p.getInventory().getItemInHand();
        if(arrowHit.getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.translateAlternateColorCodes('&',plugin.getConfig().getString("bow-name")))){
            Location loc = e.getEntity().getLocation();
            p.teleport(loc);
            p.sendMessage(ChatColor.translateAlternateColorCodes('&',plugin.getConfig().getString("bow-message")));
            e.getEntity().remove();
        }

    }
}
