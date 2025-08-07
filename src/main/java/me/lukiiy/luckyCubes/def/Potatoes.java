package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class Potatoes implements Consequence {
    private final Random random;
    private final Material[] potatoes = {Material.POTATO, Material.POISONOUS_POTATO, Material.BAKED_POTATO};

    public Potatoes(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "potatoes";
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 4; i++) context.world().dropItemNaturally(context.location(), ItemStack.of(potatoes[random.nextInt(potatoes.length)], 10));
    }
}
