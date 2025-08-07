package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;
import org.bukkit.inventory.ItemStack;

public class BrewingThing implements Consequence {
    @Override
    public String id() {
        return "brewingThing";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location().add(0, 1, 0), FallingBlock.class, f -> {
            f.setBlockData(Material.BREWING_STAND.createBlockData());
            f.setCancelDrop(false);
            f.setDropItem(true);
        });

        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.BLAZE_POWDER, 2));
    }
}
