package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Location;
import org.bukkit.block.structure.Mirror;
import org.bukkit.block.structure.StructureRotation;
import org.bukkit.structure.Structure;
import org.bukkit.util.BlockVector;

import java.util.Random;

public class PointedDripTrap implements Consequence {
    final Structure structure;
    final Random random;

    public PointedDripTrap(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "drip_cage");
        this.random = random;
    }

    @Override
    public String id() {
        return "pointedDripTrap";
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() != null) context.player().teleportAsync(context.block().getLocation().toCenterLocation().add(0, -.5, 0));

        BlockVector size = structure.getSize();
        int width = size.getBlockX();
        int depth = size.getBlockZ();
        Location origin = context.location().add((double) -width / 2, -1, (double) -depth / 2);

        structure.place(origin, false, StructureRotation.NONE, Mirror.NONE, 0, 1, random);
    }
}
