package com.ben.test1.Commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandDie extends CommandBase{

    public CommandDie(JavaPlugin plugin) {
        super(plugin, "die");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(!sender.hasPermission("die.use")){
            sender.sendMessage("You dont have permission");
            return true;
        }
        Player target;
        if(args.length == 0){

            if(!isplayer(sender)) {
                sender.sendMessage("Please use /die <player>");
                return true;
            }
            target = (Player) sender;
        }else{
            target = playername(args[0]);
            if(target == null){
                sender.sendMessage("Theres no player named: "+ args[0]);
                return true;
            }
        }
        target.setHealth(0.0);
        if(target.equals(sender)){
            sender.sendMessage("You just killed your self.");

        }else{
            sender.sendMessage("You killed: " + target.getName());
            target.sendMessage("You were killed by: " + sender.getName());
        }

        return true;
    }
}
