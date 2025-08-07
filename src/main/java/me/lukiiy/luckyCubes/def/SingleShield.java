package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

public class SingleShield implements Consequence {
    @Override
    public String id() {
        return "shield";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        ItemStack shield = ItemStack.of(Material.SHIELD);
        Damageable meta = (Damageable) shield.getItemMeta();

        meta.setDamage(meta.getMaxDamage() / 2);

        shield.setItemMeta(meta);

        context.world().dropItemNaturally(context.location(), shield);
        context.world().playSound(context.location(), Sound.ENTITY_CHICKEN_EGG, 1, 1);
    }
}
