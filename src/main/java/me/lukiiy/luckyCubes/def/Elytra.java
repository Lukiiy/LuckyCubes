package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

public class Elytra implements Consequence {
    @Override
    public String id() {
        return "elytra";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), elytra());
    }

    private ItemStack elytra() {
        ItemStack item = ItemStack.of(Material.ELYTRA);
        Damageable meta = (Damageable) item.getItemMeta();

        if (meta.hasMaxDamage()) meta.setMaxDamage(50);

        item.setItemMeta(meta);
        return item;
    }
}
