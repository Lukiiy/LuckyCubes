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
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CopperDock implements Consequence {
    final Structure structure;
    final Random random;

    public CopperDock(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "copper_dock");
        this.random = random;
    }

    @Override
    public String id() {
        return "copperDock";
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

        Stream<Block> blockStream = IntStream.range(0, width).boxed().flatMap(x ->
                IntStream.range(-1, height -1).boxed().flatMap(y ->
                        IntStream.range(0, depth).mapToObj(z ->
                                context.world().getBlockAt(origin.getBlockX() + x, origin.getBlockY() + y, origin.getBlockZ() + z)
                        )
                )
        );

        blockStream.filter(b -> b.getType() == Material.YELLOW_TERRACOTTA).forEach(b -> LuckyCubes.getInstance().placeLuckyCube(b));
    }
}
