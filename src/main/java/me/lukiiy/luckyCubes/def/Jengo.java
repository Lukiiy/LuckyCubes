package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Husk;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Jengo implements Consequence {
    @Override
    public String id() {
        return "jengo";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Husk.class, z -> {
            z.customName(Component.text("Jengo").color(NamedTextColor.YELLOW).decorate(TextDecoration.BOLD));
            z.setCustomNameVisible(true);

            EntityEquipment equip = z.getEquipment();

            equip.setHelmet(make(ItemStack.of(Material.NETHERITE_HELMET)));
            equip.setChestplate(make(ItemStack.of(Material.NETHERITE_CHESTPLATE)));
            equip.setLeggings(make(ItemStack.of(Material.NETHERITE_LEGGINGS)));
            equip.setBoots(make(ItemStack.of(Material.NETHERITE_BOOTS)));
            equip.setItemInMainHand(make(ItemStack.of(Material.NETHERITE_SWORD)));

            equip.setHelmetDropChance(0);
            equip.setChestplateDropChance(0);
            equip.setLeggingsDropChance(0);
            equip.setBootsDropChance(0);
            equip.setItemInMainHandDropChance(0);
        });
    }

    private ItemStack make(ItemStack item) {
        ItemMeta meta = item.getItemMeta();

        meta.setUnbreakable(true);
        meta.addEnchant(Enchantment.PROTECTION, 5, true);
        meta.addEnchant(Enchantment.SHARPNESS, 3, true);
        meta.addEnchant(Enchantment.FIRE_ASPECT, 3, true);
        meta.addEnchant(Enchantment.RESPIRATION, 3, true);
        meta.addEnchant(Enchantment.KNOCKBACK, 4, true);
        meta.addEnchant(Enchantment.FEATHER_FALLING, 6, true);

        item.setItemMeta(meta);
        return item;
    }
}
