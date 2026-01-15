package com.ben.test1.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class CommandFoodlist extends CommandBase{
    private final HashMap<UUID,Long> cooldown= new HashMap<>();
    public CommandFoodlist(JavaPlugin plugin) {
        super(plugin, "foods");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {


        List<String> foods = plugin.getConfig().getStringList("foods");
        String foodmessage = plugin.getConfig().getString("fav-food-message");
        long foodCd = plugin.getConfig().getLong("food-cd");
        sender.sendMessage(ChatColor.translateAlternateColorCodes('&',foodmessage));
        if(sender instanceof Player){
            Player p = (Player) sender;
            if(!cooldown.containsKey(p.getUniqueId()) || System.currentTimeMillis() >= cooldown.get(p.getUniqueId())){
                for (String f : foods){
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&',"&a- " + f));
                }
                ((Player) sender).setFoodLevel(20);
                cooldown.put(p.getUniqueId(), System.currentTimeMillis() + (foodCd * 1000));
            }else{
                double remaining = (double) ((cooldown.get(p.getUniqueId()) - System.currentTimeMillis()) /1000.0) ;
                p.sendMessage("Cooldown in " + String.format("%.2f",remaining) + " seconds");
            }

        }
        return true;
    }
}
