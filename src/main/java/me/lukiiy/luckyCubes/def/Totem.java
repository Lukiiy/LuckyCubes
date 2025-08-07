package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class Totem implements Consequence {
    @Override
    public String id() {
        return "totem";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), new ItemStack(Material.TOTEM_OF_UNDYING));
    }
}
