package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class LowOre implements Consequence {
    private final Random random;

    public LowOre(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "lowOre";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), ItemStack.of(random.nextBoolean() ? Material.RAW_IRON : Material.IRON_INGOT, random.nextInt(8) + 1));
        context.world().dropItemNaturally(context.location(), ItemStack.of(random.nextBoolean() ? Material.RAW_COPPER : Material.COPPER_INGOT, random.nextInt(8) + 1));
        context.world().dropItemNaturally(context.location(), ItemStack.of(random.nextBoolean() ? Material.RAW_GOLD : Material.GOLD_INGOT, random.nextInt(8) + 1));
        context.world().playSound(context.location(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1, 2);
    }
}
