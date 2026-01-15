package com.ben.test1.Commands;


import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommandMenu extends CommandBase{

    public CommandMenu(JavaPlugin plugin) {
        super(plugin, "menu");
    }

    @Override
    public boolean run(CommandSender sender, String[] args) {
        if(sender instanceof Player){
            Player p = (Player) sender;
            Inventory menu = Bukkit.createInventory(p,9, ChatColor.AQUA + "Menu");
            ItemStack heal = new ItemStack(Material.BED);
            ItemStack die = new ItemStack(Material.TNT);
            ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
            ItemStack pearl = new ItemStack(Material.ENDER_PEARL);
            ItemStack damage = new ItemStack(Material.POTION);

            ItemMeta damageMeta = damage.getItemMeta();
            damageMeta.setDisplayName("Damage");
            List<String>damageLore = new ArrayList<>(Arrays.asList(
                    "Damage you",
                    "by 1 heart"
            ));
            damageMeta.setLore(damageLore);
            damage.setItemMeta(damageMeta);


            ItemMeta healMeta = heal.getItemMeta();
            healMeta.setDisplayName("Heal");
            List<String>healLore = new ArrayList<>();
            healLore.add("Gives Potion of regeneration");
            healMeta.setLore(healLore);
            heal.setItemMeta(healMeta);


            ItemMeta dieMeta = die.getItemMeta();
            dieMeta.setDisplayName("Kill Your self");
            List<String>dieLore = new ArrayList<>();
            dieLore.add("Click this to kill your stupid self");
            dieMeta.setLore(dieLore);
            die.setItemMeta(dieMeta);

            ItemMeta swordMeta = sword.getItemMeta();
            swordMeta.setDisplayName("Get Sword");
            List<String>swordLore = new ArrayList<>();
            swordLore.add("Click this to get sword");
            swordMeta.setLore(swordLore);
            sword.setItemMeta(swordMeta);

            ItemMeta pearlMeta = pearl.getItemMeta();
            pearlMeta.setDisplayName("Spawn");
            List<String>pearlLore = new ArrayList<>();
            pearlLore.add("Click to teleport");
            pearlMeta.setLore(pearlLore);
            pearl.setItemMeta(pearlMeta);


            menu.setItem(0,heal);
            menu.setItem(1,pearl);
            menu.setItem(4,die);
            menu.setItem(8,sword);
            menu.setItem(2,damage);
            p.openInventory(menu);
        }
        return true;
    }
}
