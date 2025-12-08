package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.entity.Boat;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

import java.util.Random;

public class FloatBoat implements Consequence { // BLOAT! HA HA ha ! !!
    private final Random random;

    public FloatBoat(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "floatboat";
    }

    private static final EntityType[] BOATS = { EntityType.OAK_BOAT, EntityType.ACACIA_BOAT, EntityType.CHERRY_BOAT, EntityType.BIRCH_BOAT, EntityType.JUNGLE_BOAT, EntityType.DARK_OAK_BOAT, EntityType.MANGROVE_BOAT, EntityType.PALE_OAK_BOAT, EntityType.SPRUCE_BOAT };

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() == null) return;

        Player player = context.player();
        Location loc = context.location().clone().add(0, 5, 0);

        Boat boat = (Boat) context.world().spawnEntity(loc, BOATS[random.nextInt(BOATS.length) + 1]);

        boat.setGravity(false);
        boat.addPassenger(player);
    }
}
