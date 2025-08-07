package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;
import org.bukkit.util.Vector;

import java.util.Random;

public class FireExplosion implements Consequence {
    private final Random random;

    public FireExplosion(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "fireExplosion";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 10; i++) {
            context.world().spawn(context.location(), FallingBlock.class, f -> {
                f.setBlockData(Material.FIRE.createBlockData());

                Vector vel = f.getVelocity();
                vel.setX(random.nextDouble(-0.75, 0.75));
                vel.setY(random.nextDouble(-0.75, 0.75));
                vel.setZ(random.nextDouble(-0.75, 0.75));
                f.setVelocity(vel);

               f.setCancelDrop(false);
               f.setDropItem(false);
            });
        }
    }
}
