package com.ben.test1.Commands;

import com.ben.test1.Data;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;


public class CommandLB extends CommandBase{


    public CommandLB(JavaPlugin plugin) {
        super(plugin, "lb");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {


        if (sender instanceof Player){
            Player p = (Player) sender;
            Inventory inv = Bukkit.createInventory(p, 9,ChatColor.DARK_PURPLE + "LootBag");
            ItemStack[] saved = Data.LOOT_BAGS.get(p.getUniqueId());
            if(saved != null){
                inv.setContents(saved);
            }
            p.openInventory(inv);
        }
        return true;
    }
}
