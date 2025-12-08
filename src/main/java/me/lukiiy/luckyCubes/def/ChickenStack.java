package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class ChickenStack implements Consequence {
    @Override
    public String id() {
        return "chickenStack";
    }

    @Override
    public void effect(ConsequenceContext context) {
        World world = context.world();
        Location loc = context.location();
        Entity current = world.spawnEntity(loc, EntityType.CHICKEN);

        for (int i = 0; i < 4; i++) {
            Entity next = world.spawnEntity(loc, EntityType.CHICKEN);

            current.addPassenger(next);
            current = next;
        }
    }
}
