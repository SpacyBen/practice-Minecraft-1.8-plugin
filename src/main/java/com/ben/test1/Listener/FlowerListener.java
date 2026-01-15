package com.ben.test1.Listener;


import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;


public class FlowerListener implements Listener {


    @EventHandler
    public void onFlowerClick(PlayerInteractEvent e){
        Player p = e.getPlayer();
        ItemStack item = p.getItemInHand();
        if (item == null) return;
        if(!item.hasItemMeta()) return;
        ItemMeta itemmeta = item.getItemMeta();
        Action a = e.getAction();
        PotionEffect potion = new PotionEffect(PotionEffectType.ABSORPTION,100,2);
        



        if(itemmeta.getDisplayName().equalsIgnoreCase(ChatColor.YELLOW + "Flower")){
            if(a == Action.LEFT_CLICK_AIR || a == Action.LEFT_CLICK_BLOCK){

                if(item.getAmount() == 1){
                    p.getInventory().removeItem(item);
                }else{
                    item.setAmount(item.getAmount() - 1);
                }

                p.addPotionEffect(potion);


            }



        }
    }
    @EventHandler
    public void onPlace(BlockPlaceEvent e){
        ItemStack i = e.getItemInHand();
        if(i.hasItemMeta() && i.getItemMeta().hasDisplayName()){
            ItemMeta meta = i.getItemMeta();
            if(meta.getDisplayName().equalsIgnoreCase(ChatColor.YELLOW + "Flower")){
                e.setCancelled(true);
                e.getPlayer().sendMessage(ChatColor.RED + "You cannot place this flower!");
            }
        }
    }
}
