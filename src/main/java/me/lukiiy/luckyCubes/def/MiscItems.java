package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class MiscItems implements Consequence {
    private final Material[] items = {Material.SADDLE, Material.HORSE_SPAWN_EGG, Material.GOLDEN_HORSE_ARMOR, Material.DIAMOND_HORSE_ARMOR, Material.LEATHER_HORSE_ARMOR, Material.IRON_HORSE_ARMOR, Material.BIRCH_BOAT, Material.JUNGLE_BOAT, Material.OAK_BOAT};
    private final Random random;

    public MiscItems(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "miscItems";
    }

    @Override
    public double weight() {
        return 1.25;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < random.nextInt(2) + 1; i++) {
            context.world().dropItemNaturally(context.location(), ItemStack.of(items[random.nextInt(items.length)], random.nextInt(2, 4)));
        }
    }
}
