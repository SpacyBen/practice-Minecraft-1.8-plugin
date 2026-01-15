package com.ben.test1;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ExpBottleEvent;


public class XPbottleListener implements Listener {
    @EventHandler
    public void onXpbottle(ExpBottleEvent event){

        event.getEntity().getWorld().createExplosion(event.getEntity().getLocation(), 0F);
        if (event.getEntity().getShooter() instanceof Player){
            Player shooter = (Player) event.getEntity().getShooter();
            shooter.sendMessage("you rename the entity");
        }
        event.setShowEffect(false);



    }
}
