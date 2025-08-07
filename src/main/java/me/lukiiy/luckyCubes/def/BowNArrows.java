package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionType;

import java.util.Random;

public class BowNArrows implements Consequence {
    private final Random random;

    public BowNArrows(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "bowNArrows";
    }

    @Override
    public Type type() {
        return Consequence.super.type();
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.BOW));
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.ARROW, random.nextInt(8) + 1));
        for (int i = 0; i < 2; i++) context.world().dropItemNaturally(context.location(), randomTippedArrow());
        if (random.nextBoolean()) context.world().dropItemNaturally(context.location(), ItemStack.of(Material.SPECTRAL_ARROW, random.nextInt(4) + 1));
    }

    public ItemStack randomTippedArrow() {
        ItemStack item = ItemStack.of(Material.TIPPED_ARROW, random.nextInt(6) + 1);
        PotionMeta meta = (PotionMeta) item.getItemMeta();

        meta.setBasePotionType(PotionType.values()[random.nextInt(PotionType.values().length)]);

        item.setItemMeta(meta);
        return item;
    }

}
