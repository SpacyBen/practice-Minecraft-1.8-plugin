package com.ben.test1.Listener;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;


public class MenuListener implements Listener {
    private final JavaPlugin plugin;

    public MenuListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }


    @EventHandler
    public void onMenu(InventoryClickEvent e){

        if(e.getInventory().getTitle().equals(ChatColor.AQUA + "Menu")){
            e.setCancelled(true);
            Player p = (Player) e.getWhoClicked();
            if((e.getCurrentItem() == null) || (e.getCurrentItem().getType() == Material.AIR))return;
            if(!e.getClickedInventory().equals(e.getView().getTopInventory()))return;
            if(e.getClickedInventory() == null)return;

            PotionEffect potion = new PotionEffect(PotionEffectType.REGENERATION, 100 ,2);
            ItemStack ds = new ItemStack(Material.DIAMOND_SWORD);
            ItemMeta dsm = ds.getItemMeta();
            dsm.setDisplayName(ChatColor.DARK_PURPLE + "Mythical Diamond Sword");
            ds.setItemMeta(dsm);

            String world = plugin.getConfig().getString("spawn.world");

            switch(e.getCurrentItem().getType()){
                case BED:
                    p.addPotionEffect(potion);
                    p.sendMessage("You got Regeneration effect");
                    break;
                case POTION:
                    p.damage(2);
                    p.sendMessage("Damaged by menu");
                    break;
                case ENDER_PEARL:
                    if(world != null && Bukkit.getWorld(world) != null){
                        double x = plugin.getConfig().getDouble("spawn.x");
                        double y = plugin.getConfig().getDouble("spawn.y");
                        double z = plugin.getConfig().getDouble("spawn.z");
                        Location loc = new Location(Bukkit.getWorld(world), x, y, z);
                        p.teleport(loc);
                        p.sendMessage("You teleported at " + " " + x + " " + y  + " " + z);
                    }else{
                        p.sendMessage("No spawn point");
                    }

                    break;
                case TNT:
                    p.setHealth(0.0);
                    break;
                case DIAMOND_SWORD:
                    p.getInventory().addItem(ds);
                    p.sendMessage("You have been given a Diamond Sword");
                    break;
            }
        }
    }
}
