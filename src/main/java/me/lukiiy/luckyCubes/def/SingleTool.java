package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

import java.util.Random;

public class SingleTool implements Consequence {
    private final Random random;
    private final String[] base = {"golden", "diamond", "netherite"};
    private final String[] tool = {"pickaxe", "axe", "shovel"};
    private final Enchantment[] toolEnch = {Enchantment.EFFICIENCY, Enchantment.SILK_TOUCH};

    public SingleTool(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "singleTool";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        String b = base[random.nextInt(base.length)].toUpperCase();
        String t = tool[random.nextInt(tool.length)].toUpperCase();

        Material result = Material.matchMaterial(b + "_" + t);
        if (result != null) context.world().dropItemNaturally(context.location(), apply(ItemStack.of(result)));
        context.world().playSound(context.location(), Sound.ITEM_ARMOR_EQUIP_GENERIC, 1, 0);
    }

    private ItemStack apply(ItemStack item) {
        Damageable meta = (Damageable) item.getItemMeta();

        meta.setDamage(meta.getDamage() / 2);
        meta.customName(Component.text("The Lucky One!"));
        meta.addEnchant(toolEnch[random.nextInt(toolEnch.length)], random.nextInt(1) + 1, true);

        item.setItemMeta(meta);
        return item;
    }
}
