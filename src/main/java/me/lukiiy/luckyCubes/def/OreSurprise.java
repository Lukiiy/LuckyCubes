package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Random;

public class OreSurprise implements Consequence {
    private final Material[] ores = {Material.IRON_INGOT, Material.COPPER_INGOT, Material.GOLD_INGOT, Material.DIAMOND, Material.EMERALD, Material.ANCIENT_DEBRIS};
    private final Random random;

    public OreSurprise(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "oreSurprise";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public double weight() {
        return 0.25;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawnParticle(Particle.HAPPY_VILLAGER, context.location(), 6, 0.25, 0.25, 0.25, 0);
        final int[] timer = {random.nextInt(2) + 1};

        new BukkitRunnable() {
            @Override
            public void run() {
                if (timer[0] == 0) this.cancel();
                context.world().dropItemNaturally(context.location(), new ItemStack(ores[random.nextInt(ores.length)], random.nextInt(1, 8)));
                timer[0]--;
            }
        }.runTaskTimer(LuckyCubes.getInstance(), 1L, 10L);
    }
}
