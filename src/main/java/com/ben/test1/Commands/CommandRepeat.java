package com.ben.test1.Commands;

import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandRepeat extends CommandBase{
    public CommandRepeat(JavaPlugin plugin) {
        super(plugin, "repeat");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(!sender.hasPermission("repeat.use")){
            sender.sendMessage("You dont have repeat permission.");
            return true;
        }
        if(args.length == 0){
            sender.sendMessage("/repeat <messages>");
        }else{
            StringBuilder b = new StringBuilder();
            for(String s : args){
                b.append(s);
                b.append(" ");
            }
            String message = b.toString();
            sender.sendMessage("Message: "+ message);

        }




        return true;
    }
}
