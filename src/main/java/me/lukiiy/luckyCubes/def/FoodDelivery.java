package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class FoodDelivery implements Consequence {
    private final Material[] items = {Material.COOKED_BEEF, Material.COOKED_CHICKEN, Material.BEEF, Material.CARROT, Material.BREAD, Material.BEETROOT_SOUP, Material.BEETROOT, Material.CAKE};
    private final Random random;

    public FoodDelivery(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "foodDelivery";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public double weight() {
        return 1.25;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < random.nextInt(4) + 1; i++) {
            context.world().dropItemNaturally(context.location(), ItemStack.of(items[random.nextInt(items.length)], random.nextInt(2, 4)));
        }
    }
}
