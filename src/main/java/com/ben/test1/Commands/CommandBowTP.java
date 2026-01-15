package com.ben.test1.Commands;

import com.ben.test1.Utils;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class CommandBowTP extends CommandBase{
    public final Utils bowUtils;

    public CommandBowTP(JavaPlugin plugin) {
        super(plugin, "tpBow");
        this.bowUtils = new Utils(plugin);
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(sender instanceof Player){
            Player p = (Player) sender;
            ItemStack bowTP = bowUtils.bowUtils();
            p.getInventory().addItem(bowTP);
            p.getInventory().addItem(new ItemStack(Material.ARROW,1));
            p.sendMessage("You have given teleport bow");
        }
        return true;
    }
}
