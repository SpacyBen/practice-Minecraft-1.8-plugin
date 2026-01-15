package com.ben.test1.Commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandSpawn extends CommandBase{

    public CommandSpawn(JavaPlugin plugin) {
        super(plugin, "spawn");
    }


    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(isplayer(sender)){

            Player p = (Player) sender;
            String worldname = plugin.getConfig().getString("spawn.world");

            if(worldname != null && Bukkit.getWorld(worldname) != null){
                double x = plugin.getConfig().getDouble("spawn.x");
                double y = plugin.getConfig().getDouble("spawn.y");
                double z = plugin.getConfig().getDouble("spawn.z");
                Location loc = new Location(Bukkit.getWorld(worldname), x,y,z);
                p.teleport(loc);
                p.sendMessage("You teleported at " + " " + x + " " + y  + " " + z);
            }else{
                p.sendMessage("You dont have spawn.");
            }

        }



        return true;
    }
}
