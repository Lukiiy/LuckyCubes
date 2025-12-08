package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.World;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class CoolParticle implements Consequence {
    private final Random random;

    public CoolParticle(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "coolParticle";
    }

    @Override
    public void effect(ConsequenceContext context) {
        Location loc = context.location().clone();
        World world = context.world();
        AtomicInteger time = new AtomicInteger(20);

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), loc, task -> {
            if (time.decrementAndGet() == 0) {
                task.cancel();
                world.spawnParticle(Particle.EXPLOSION, loc, 1);
                return;
            }

            for (int i = 0; i < 10; i++) {
                double angle = random.nextDouble() * Math.PI * 2;
                double radius = .5 + random.nextDouble() * 1.5;

                world.spawnParticle(Particle.FIREWORK, loc.clone().add(Math.cos(angle) * radius, random.nextDouble() * 2, Math.sin(angle) * radius), 0);
            }
        }, 1L, 2L);
    }
}
