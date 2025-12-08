package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;

import java.util.List;
import java.util.Random;

public class Horses implements Consequence {
    private static final List<EntityType> HORSE_TYPES = List.of(
            EntityType.HORSE,
            EntityType.DONKEY,
            EntityType.MULE,
            EntityType.SKELETON_HORSE,
            EntityType.ZOMBIE_HORSE
    );

    private final Random random;

    public Horses(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "horses";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().playSound(context.location(), Sound.ENTITY_HORSE_AMBIENT, 1, 1);

        Consequence.getCircleEdge(context.location(), 3).stream().filter(loc -> {
            Block b = loc.getBlock();

            return b.isPassable();
        }).forEach(loc -> {
            if (random.nextBoolean()) return;

            context.world().spawnEntity(loc, HORSE_TYPES.get(random.nextInt(HORSE_TYPES.size())));
        });
    }
}
