package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Snowball;
import org.bukkit.util.Vector;

import java.util.Random;

public class EggFountain implements Consequence {
    private final Random random;

    public EggFountain(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "eggFountains";
    }

    @Override
    public void effect(ConsequenceContext context) {
        World world = context.world();
        Location loc = context.location();

        for (int i = 0; i < 20; i++) {
            Egg sb = world.spawn(loc, Egg.class);

            sb.setVelocity(new Vector((random.nextDouble() - .5) * .5, random.nextDouble() * 1.5, (random.nextDouble() - .5) * .5));
        }
    }
}
