package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.TreeType;

import java.util.Random;

public class TreeSpawn implements Consequence {
    private final Random random;

    public TreeSpawn(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "treeSpawn";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().generateTree(context.location(), random, TreeType.values()[random.nextInt(TreeType.values().length)]);
    }
}
