package com.ben.test1.Commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandGod extends CommandBase{

    public CommandGod(JavaPlugin plugin) {
        super(plugin, "god-mode");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(!sender.hasPermission("god.use")){
            sender.sendMessage("You dont have God permission.");
            return true;
        }
        Player target;
        if(args.length == 0){

            if(!isplayer(sender)) {
                sender.sendMessage("please use /godmode <player>");
                return true;
            }
            target = (Player) sender;
        }else{
            target = playername(args[0]);
            if(target == null){
                sender.sendMessage("No player named " + args[0]);
                return true;
            }
        }
        boolean enabled;
        if(target.hasMetadata("is-god")){
            target.removeMetadata("is-god", plugin);
            target.sendMessage("God mode disabled");
            enabled = false;
        }else{
            target.setMetadata("is-god", new FixedMetadataValue(plugin,true));
            enabled = true;
            target.sendMessage("God mode enabled");
        }

        if (!target.equals(sender)) {
            if(enabled){
                sender.sendMessage("You enabled God mode for " + target.getName());
            }else{
                sender.sendMessage("You disabled God mode for " + target.getName());
            }

        }
        return true;
    }
}
