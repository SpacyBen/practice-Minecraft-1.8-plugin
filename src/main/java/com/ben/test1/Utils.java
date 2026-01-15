package com.ben.test1;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Utils {
    public final JavaPlugin plugin;

    public Utils(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public ItemStack bowUtils(){


        ItemStack bow = new ItemStack(Material.BOW,1);
        ItemMeta bowMeta = bow.getItemMeta();
        bowMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',plugin.getConfig().getString("bow-name")));
        List<String>bowLore = new ArrayList<>(Arrays.asList(
                "Shoot to teleport",
                "by ben"
        ));
        bowMeta.setLore(bowLore);
        bow.setItemMeta(bowMeta);
        bow.addEnchantment(Enchantment.ARROW_INFINITE,1);

        return bow;
    }
}
