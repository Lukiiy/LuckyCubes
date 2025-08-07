package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class HoleTrap implements Consequence {
    private final Random random;

    public HoleTrap(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "holeTrap";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        Location origin = context.player() == null ? context.location() : context.player().getLocation();
        AtomicInteger y = new AtomicInteger(origin.getBlockY());
        int minY = Math.max(context.world().getMinHeight(), y.get() - 40);

        if (context.player() != null) context.player().sendMessage(Component.text("You better move.").color(TextColor.color(0xD8082D)));

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), origin, (task) -> {
            if (y.get() <= minY) {
                task.cancel();
                return;
            }

            for (int i = 0; i < 2; i++) {
                if (y.get() < minY) break;

                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        Location targetLoc = origin.clone().add(x, 0, z);
                        targetLoc.setY(y.get());
                        Block b = context.world().getBlockAt(targetLoc);

                        if (b.getType().getBlastResistance() > 49 || LuckyCubes.getInstance().hasLuckyCubeEntity(b) != null) continue;

                        if (random.nextBoolean()) b.breakNaturally(false);
                        else b.setType(Material.AIR);
                    }
                }

                y.getAndDecrement();
            }
        }, 10L, 2L);
    }
}
