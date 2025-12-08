package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class RandJockey implements Consequence {
    private final Random random;

    public RandJockey(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "randJockey";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        World world = context.world();
        Location loc = context.location();

        EntityType skelly = switch (random.nextInt(4)) {
            case 0 -> EntityType.WITHER_SKELETON;
            case 1 -> EntityType.STRAY;
            case 2 -> EntityType.BOGGED;
            default -> EntityType.SKELETON;
        };

        Monster spider = (Monster) world.spawnEntity(loc, random.nextBoolean() ? EntityType.SPIDER : EntityType.CAVE_SPIDER);
        Monster skeleton = (Monster) world.spawnEntity(loc, skelly);

        if (random.nextInt(4) == 0) skeleton.getEquipment().setHelmet(new ItemStack(Material.CARVED_PUMPKIN));
        spider.addPassenger(skeleton);
    }
}
