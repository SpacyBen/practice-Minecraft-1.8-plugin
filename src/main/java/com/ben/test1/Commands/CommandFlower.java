package com.ben.test1.Commands;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class CommandFlower extends CommandBase {
    public CommandFlower(JavaPlugin plugin) {
        super(plugin, "flower");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(sender instanceof Player){
            Player p = (Player) sender;
            ItemStack flower = new ItemStack(Material.YELLOW_FLOWER,2);
            ItemMeta flowerMeta = flower.getItemMeta();
            flowerMeta.setDisplayName(ChatColor.YELLOW + "Flower");
            List<String> flowerLore = new ArrayList<>();
            flowerLore.add(ChatColor.WHITE + "Flowers for you");
            flowerLore.add(ChatColor.WHITE + ":)");
            flowerMeta.setLore(flowerLore);
            flower.setItemMeta(flowerMeta);
            p.getInventory().addItem(flower);
        }
        return true;
    }
}
