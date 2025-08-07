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

public class WaterTrap implements Consequence {
    final Structure structure;
    final Random random;

    public WaterTrap(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "water_trap");
        this.random = random;
    }

    @Override
    public String id() {
        return "waterTrap";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        BlockVector size = structure.getSize();

        int width = size.getBlockX();
        int depth = size.getBlockZ();

        Location origin = (context.player() == null ? context.location() : context.player().getLocation()).add(Math.floor(-width / 2), -1, Math.floor(-depth / 2));
        structure.place(origin, false, StructureRotation.NONE, Mirror.NONE, 0, 1, random);
    }
}
