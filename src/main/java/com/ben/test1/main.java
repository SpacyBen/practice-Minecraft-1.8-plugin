package com.ben.test1;



import com.ben.test1.Commands.*;

import com.ben.test1.Configs.ConfigOnJoin;
import com.ben.test1.Listener.*;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;


public class main extends JavaPlugin implements Listener {
    private XPbottleListener xpbottle;
    private  ShearSheepListener shear;

    @Override
    public void onEnable() {

        this.xpbottle = new XPbottleListener();
        this.shear = new ShearSheepListener();



        getLogger().info("Plugin started");
        getLogger().info("Plugin started");
        getLogger().info("Plugin started");
        getLogger().info("Plugin started");
        getLogger().info("Plugin started");
        getCommand("die").setExecutor(new CommandDie(this));
        getCommand("god-mode").setExecutor(new CommandGod(this));
        getCommand("repeat").setExecutor(new CommandRepeat(this));
        getCommand("setspawn").setExecutor(new CommandSetSpawn(this));
        getCommand("spawn").setExecutor(new CommandSpawn(this));
        getCommand("foods").setExecutor(new CommandFoodlist(this));
        getCommand("joinmessagechange").setExecutor(new CommandJoinMessageChange(this));
        getCommand("flower").setExecutor(new CommandFlower(this));
        getCommand("menu").setExecutor(new CommandMenu(this));
        getCommand("lb").setExecutor(new CommandLB(this));
        getCommand("fly").setExecutor(new CommandFly(this));
        getCommand("tpBow").setExecutor(new CommandBowTP(this));
        getServer().getPluginManager().registerEvents(this, this);
        getServer().getPluginManager().registerEvents(xpbottle, this);
        getServer().getPluginManager().registerEvents(shear, this);
        getServer().getPluginManager().registerEvents(new GodModeListener(), this);
        getServer().getPluginManager().registerEvents(new ConfigOnJoin(this), this);
        getServer().getPluginManager().registerEvents(new FlowerListener(),this);
        getServer().getPluginManager().registerEvents(new MenuListener(this),this);
        getServer().getPluginManager().registerEvents(new LBInventoryClose(), this);
        getServer().getPluginManager().registerEvents(new TPBowHit(this), this);
        saveDefaultConfig();
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin Ended");
        getLogger().info("Plugin Ended");
        getLogger().info("Plugin Ended");
        getLogger().info("Plugin Ended");

    }
//    @EventHandler
//    public void onPlayerJoin(PlayerJoinEvent event){
//        Player player = event.getPlayer();
//        if (player.hasPlayedBefore()){
//
//            player.sendMessage(ChatColor.YELLOW + "--Not New--");
//            event.setJoinMessage(ChatColor.YELLOW + player.getDisplayName() + " has Join");
//        }else{
//            player.sendMessage(ChatColor.YELLOW + "First timer");
//            event.setJoinMessage(ChatColor.YELLOW + player.getDisplayName() + " has Join");
//
//        }
//
//
//    }
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event){
        Player player = event.getPlayer();
        event.setQuitMessage(player.getDisplayName() + ChatColor.GREEN + "has Leave");
    }

//    @Override
//    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
//
//        if(command.getName().equalsIgnoreCase("die")){
//            if (sender instanceof Player){
//                Player p = (Player) sender;
//                p.setHealth(0.0);
//                p.sendMessage("You died");
//            } else if (sender instanceof ConsoleCommandSender) {
//                System.out.println("cant run it on console");
//            }else if (sender instanceof BlockCommandSender) {
//                System.out.println("cant run it on command block");
//
//            }
//        }
//
//
//        return true;
//    }
}