package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class DyeExplosion implements Consequence {
    private final Material[] dyes = {Material.WHITE_DYE, Material.LIGHT_GRAY_DYE, Material.GRAY_DYE, Material.BLACK_DYE, Material.BROWN_DYE, Material.RED_DYE, Material.ORANGE_DYE, Material.YELLOW_DYE, Material.LIME_DYE, Material.GREEN_DYE, Material.CYAN_DYE, Material.LIGHT_BLUE_DYE, Material.BLUE_DYE, Material.PURPLE_DYE, Material.MAGENTA_DYE, Material.PINK_DYE};
    private final Random random;

    public DyeExplosion(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "dyeExplosion";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < random.nextInt(7) + 4; i++) {
            context.world().dropItemNaturally(context.location(), ItemStack.of(dyes[random.nextInt(dyes.length)], random.nextInt(16) + 16));
            context.world().spawnParticle(Particle.DUST, context.location(), 2, new Particle.DustOptions(Color.fromRGB(random.nextInt(256), random.nextInt(256), random.nextInt(256)), random.nextFloat(1f)));
        }

        context.world().playSound(context.location(), Sound.ENTITY_SPLASH_POTION_BREAK, 1, 1);
    }
}
