package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Witch;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class BatsNWitches implements Consequence {
    private final Random random;

    public BatsNWitches(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "batsNWitches";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        AtomicInteger x = new AtomicInteger();

        int max = random.nextInt(5, 15);
        int witchSpawn = random.nextInt(max) + 1;

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), context.location(), (task) -> {
            if (x.get() == max) task.cancel();

            Bat bat = context.world().spawn(context.location(), Bat.class);
            context.world().playSound(context.location(), Sound.ENTITY_BAT_TAKEOFF, 1, 1);

            if (x.get() == witchSpawn) {
                Witch witch = context.world().spawn(context.location(), Witch.class);
                witch.setTarget(context.player());
                bat.addPassenger(witch);
            }

            x.getAndIncrement();
        }, 1L, 2L);
    }
}
