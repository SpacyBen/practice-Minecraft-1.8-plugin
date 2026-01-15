package com.ben.test1.Commands;

import com.ben.test1.Data;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;


public class CommandFly extends CommandBase{
    public CommandFly(JavaPlugin plugin) {
        super(plugin, "fly");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {

        Player p;
        if(args.length == 0 && sender instanceof Player){
            p = (Player) sender;
            if(Data.flies.contains(p)){
                p.setAllowFlight(false);
                p.sendMessage("Flight disabled");
                Data.flies.remove(p);
            }else{
                p.setAllowFlight(true);
                p.sendMessage("Flight enable");
                Data.flies.add(p);
            }
        }else{
            p = Bukkit.getPlayer(args[0]);
            if(Data.flies.contains(p)){
                p.setAllowFlight(false);
                p.sendMessage("You Disabled flight for " + p);
                Data.flies.remove(p);
            }else{
                p.setAllowFlight(true);
                p.sendMessage("You Enabled flight for " + p);
                Data.flies.add(p);
            }
        }
        return true;
    }
}
