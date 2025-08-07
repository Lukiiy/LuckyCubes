package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class Eggs implements Consequence {
    private final Random random;
    private final Material[] eggs = {Material.WITHER_SKELETON_SPAWN_EGG, Material.SKELETON_SPAWN_EGG, Material.ZOMBIE_SPAWN_EGG, Material.CHICKEN_SPAWN_EGG, Material.GHAST_SPAWN_EGG, Material.ZOMBIE_SPAWN_EGG, Material.SKELETON_HORSE_SPAWN_EGG, Material.ZOMBIE_HORSE_SPAWN_EGG, Material.PIG_SPAWN_EGG, Material.PIGLIN_BRUTE_SPAWN_EGG, Material.PIGLIN_SPAWN_EGG, Material.PIG_SPAWN_EGG};

    public Eggs(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "eggs";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), ItemStack.of(eggs[random.nextInt(eggs.length)], random.nextInt(4, 8)));
        context.world().playSound(context.location(), Sound.ENTITY_ZOMBIE_HURT, 1, 0);
    }
}
