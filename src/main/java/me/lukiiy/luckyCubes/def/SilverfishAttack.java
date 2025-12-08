package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.Silverfish;
import org.bukkit.util.Vector;

import java.util.Random;

public class SilverfishAttack implements Consequence {
    private final Random random;

    public SilverfishAttack(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "silverFishAttack";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 6; i++) {
            context.world().spawn(context.location(), Silverfish.class, fish -> {
                Vector vel = fish.getVelocity();
                vel.setX(random.nextDouble(-0.5, 0.5));
                vel.setY(random.nextDouble(-0.5, 0.5));
                vel.setZ(random.nextDouble(-0.5, 0.5));

                fish.setVelocity(vel);
            });
        }
    }
}
