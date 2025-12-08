package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.structure.Mirror;
import org.bukkit.block.structure.StructureRotation;
import org.bukkit.structure.Structure;
import org.bukkit.util.BlockVector;

import java.util.Random;

public class LavaTrap implements Consequence {
    final Structure structure;
    final Random random;

    public LavaTrap(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "lava_cage");
        this.random = random;
    }

    @Override
    public String id() {
        return "lavaCage";
    }

    @Override
    public void effect(ConsequenceContext context) {
        BlockVector size = structure.getSize();

        int width = size.getBlockX();
        int height = size.getBlockY();
        int depth = size.getBlockZ();

        Location loc = context.player() == null ? context.location() : context.player().getLocation();
        Location origin = loc.add((double) -width / 2, -1, (double) -depth / 2);

        structure.place(origin, false, StructureRotation.NONE, Mirror.NONE, 0, 1, random);

        Block lava = context.world().getBlockAt(origin.getBlockX() + 1, origin.getBlockY() + height - 1, origin.getBlockZ() + 1);
        lava.setType(Material.LAVA);
    }
}
