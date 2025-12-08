package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.util.Vector;

import java.util.Random;

public class QuickBullets implements Consequence {
    private final Random random;

    public QuickBullets(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "quickBullets";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() == null) return;

        Player player = context.player();
        World world = context.world();
        Location loc = context.location();
        EntityType type = random.nextInt(3) == 0 ? EntityType.LLAMA_SPIT : EntityType.SHULKER_BULLET;

        for (int i = 0; i < 16; i++) {
            Projectile bullet = (Projectile) world.spawnEntity(loc, type);

            bullet.setVelocity(new Vector((random.nextDouble() - .5) * 1.5, 1.5, (random.nextDouble() - .5) * 1.5));
            if (bullet instanceof Mob mob) mob.setTarget(player);
        }
    }
}
