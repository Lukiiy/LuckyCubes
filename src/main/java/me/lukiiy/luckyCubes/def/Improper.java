package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.structure.Mirror;
import org.bukkit.block.structure.StructureRotation;
import org.bukkit.inventory.ItemStack;
import org.bukkit.structure.Structure;
import org.bukkit.util.BlockVector;

import java.util.Random;

public class Improper implements Consequence {
    final Structure structure;
    final Random random;

    public Improper(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "improper");
        this.random = random;
    }


    @Override
    public String id() {
        return "improper";
    }

    @Override
    public void effect(ConsequenceContext context) {
        BlockVector size = structure.getSize();

        int width = size.getBlockX();
        int depth = size.getBlockZ();

        Location origin = context.location().add((double) -width / 2, -1, (double) -depth / 2);

        structure.place(origin, false, StructureRotation.NONE, Mirror.NONE, 0, 1, random);
        context.world().dropItemNaturally(origin.add(0, 1, 0), ItemStack.of(Material.PAPER));
    }
}
