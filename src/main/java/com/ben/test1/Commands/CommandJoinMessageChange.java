package com.ben.test1.Commands;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandJoinMessageChange extends CommandBase{
    public CommandJoinMessageChange(JavaPlugin plugin) {
        super(plugin, "joinmessagechange");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(args.length > 0){
            StringBuilder builder = new StringBuilder();
            for(String mess : args){
                builder.append(mess);
                builder.append(" ");
            }

            plugin.getConfig().set("joined-message", builder.toString());
            sender.sendMessage("New Joined-message: " + builder);
            plugin.saveConfig();
        }else{
            sender.sendMessage(ChatColor.RED + "Please Provide a valid message.");
        }
        return true;
    }
}
