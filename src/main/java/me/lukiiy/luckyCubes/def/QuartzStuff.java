package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.title.Title;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.trim.TrimMaterial;

import java.util.Random;

public class QuartzStuff implements Consequence {
    private final Material[] items = {Material.QUARTZ, Material.QUARTZ_BLOCK, Material.QUARTZ_BRICKS, Material.QUARTZ_PILLAR, Material.QUARTZ_SLAB, Material.QUARTZ_STAIRS, Material.NETHER_QUARTZ_ORE};
    private final Random random;

    public QuartzStuff(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "quartzStuff";
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < random.nextInt(6) + 1; i++) context.world().dropItemNaturally(context.location(), ItemStack.of(items[random.nextInt(items.length)], (random.nextInt(3) + 1) * 3));
        if (context.player() != null) context.player().showTitle(Title.title(Component.empty(), Component.text("Who doesn't like quartz?").color(TrimMaterial.QUARTZ.description().color()).decorate(TextDecoration.ITALIC)));
    }
}
