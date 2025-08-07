package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.block.structure.Mirror;
import org.bukkit.block.structure.StructureRotation;
import org.bukkit.structure.Structure;

import java.util.Random;

public class Well implements Consequence {
    final Structure structure;
    final Random random;

    public Well(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "well");
        this.random = random;
    }

    @Override
    public String id() {
        return "well";
    }

    @Override
    public void effect(ConsequenceContext context) {
        structure.place(context.location().add(-2, -1, -2), false, StructureRotation.NONE, Mirror.NONE, 0, 1, random);
    }
}
