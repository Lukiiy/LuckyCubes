package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;

import java.util.Random;

public class RandTeleport implements Consequence {
    private final Random random;

    public RandTeleport(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "randTp";
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() == null) return;

        Player player = context.player();
        Location base = context.location().clone().add(random.nextInt(17) - 8, random.nextInt(3) - 1, random.nextInt(17) - 8);

        base.setYaw(player.getYaw());
        base.setPitch(player.getPitch());
        player.teleportAsync(base);

        context.world().spawnParticle(Particle.PORTAL, base, 8);
    }
}
