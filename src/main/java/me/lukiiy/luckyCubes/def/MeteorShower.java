package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Fireball;
import org.bukkit.util.Vector;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MeteorShower implements Consequence {
    private final Random random;

    public MeteorShower(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "meteorShower";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() != null) context.player().sendMessage(Component.text("A meteor shower!! Take cover!").color(TextColor.color(0xFF4A25)));

        List<Location> spawnPoints = IntStream.rangeClosed(-8, 8).boxed()
                .flatMap(x -> IntStream.rangeClosed(-8, 8)
                        .mapToObj(z -> context.location().clone().add(x, random.nextInt(-4, 4) + 16, z)))
                .collect(Collectors.toCollection(ArrayList::new));

        Collections.shuffle(spawnPoints);
        spawnPoints = spawnPoints.subList(0, spawnPoints.size() / 2);

        final Iterator<Location> spawnIterator = spawnPoints.iterator();

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), context.location(), (task) -> {
            if (spawnIterator.hasNext()) {
                Location loc = spawnIterator.next();
                loc.getWorld().spawn(loc, Fireball.class, fb -> {
                    fb.setPersistent(false);
                    fb.setDirection(new Vector(0, -1, 0));
                    fb.setYield(1f);
                    fb.setIsIncendiary(false);
                });
            } else task.cancel();
        }, 1L, 5L);
    }
}
