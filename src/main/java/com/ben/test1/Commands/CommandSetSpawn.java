package com.ben.test1.Commands;

import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandSetSpawn extends CommandBase{
    public CommandSetSpawn(JavaPlugin plugin) {
        super(plugin, "setspawn");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(isplayer(sender)){
            Player p = (Player) sender;
            Location loc = p.getLocation();
            plugin.getConfig().set("spawn.world", loc.getWorld().getName());
            plugin.getConfig().set("spawn.x", Double.valueOf(String.format("%.2f",loc.getX())));
            plugin.getConfig().set("spawn.y", Double.valueOf(String.format("%.2f", loc.getY())));
            plugin.getConfig().set("spawn.z", Double.valueOf(String.format("%.2f",loc.getZ())));
            plugin.saveConfig();
            double x = plugin.getConfig().getDouble("spawn.x");
            double y = plugin.getConfig().getDouble("spawn.x");
            double z = plugin.getConfig().getDouble("spawn.x");
            p.sendMessage("Location set to:" + " " + x + " " + y  + " " + z);

        }
        return true;
    }
}
