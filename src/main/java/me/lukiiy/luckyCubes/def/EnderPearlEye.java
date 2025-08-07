package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class EnderPearlEye implements Consequence {
    private final Random random;

    public EnderPearlEye(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "enderItems";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.ENDER_PEARL, random.nextInt(5) + 1));
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.ENDER_EYE, random.nextInt(5) + 1));
    }
}
