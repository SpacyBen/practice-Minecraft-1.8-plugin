package com.ben.test1.Commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class CommandBase implements CommandExecutor {
    protected final JavaPlugin plugin;
    protected final String name;
    public CommandBase(JavaPlugin plugin, String name){
        this.plugin = plugin;
        this.name = name;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if(!(command.getName().equalsIgnoreCase(name))) return false;
        return run(sender,args);
    }

    public abstract boolean run(CommandSender sender, String[] args);
    protected boolean isplayer(CommandSender sender){
        if(! (sender instanceof Player)){
            sender.sendMessage("Only player can use this.");
            return false;
        }
        return true;

    }
    protected Player playername(String name){
        return Bukkit.getPlayer(name);
    }


}
