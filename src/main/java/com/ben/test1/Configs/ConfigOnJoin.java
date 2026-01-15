package com.ben.test1.Configs;

import com.ben.test1.main;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class ConfigOnJoin implements Listener {
    private final main plugin;
    public ConfigOnJoin(main plugin){

        this.plugin = plugin;
    }

    @EventHandler
    public void onJoinMessage(PlayerJoinEvent e){

        String joinmess = plugin.getConfig().getString("join-message");
        String welcome = plugin.getConfig().getString("welcome-message");
        String nowelcome = plugin.getConfig().getString("joined-message");
        Player p = e.getPlayer();
        if(p.isOp()){
            e.setJoinMessage(null);
            return;
        }

        if(joinmess != null){
            if(!p.hasPlayedBefore()){

                Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&',welcome));
            }else{
                Bukkit.broadcastMessage(ChatColor.translateAlternateColorCodes('&',nowelcome));
            }
            joinmess = joinmess.replace("%player%", e.getPlayer().getDisplayName());
            e.setJoinMessage(ChatColor.translateAlternateColorCodes('&',joinmess));

        }


    }
}
