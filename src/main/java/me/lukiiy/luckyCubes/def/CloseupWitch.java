package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.structure.Mirror;
import org.bukkit.block.structure.StructureRotation;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.structure.Structure;
import org.bukkit.util.BlockVector;

import java.util.Random;

public class CloseupWitch implements Consequence {
    final Structure structure;
    final Random random;

    public CloseupWitch(Random random) {
        this.structure = Consequence.structureRegisterAndGet(LuckyCubes.getInstance(), "closeup_cage");
        this.random = random;
    }

    @Override
    public String id() {
        return "closeupWitch";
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

        Location loc = context.player() == null ? context.location() : context.player().getLocation();
        Location origin = loc.add((double) -width / 2, -1, (double) -depth / 2);

        Location spawn = origin.add((double) width / 2, 0, (double) depth / 2);
        context.world().spawnEntity(spawn, EntityType.WITCH);
        context.world().dropItemNaturally(spawn, ItemStack.of(Material.WOODEN_SWORD));

        structure.place(origin, false, StructureRotation.NONE, Mirror.NONE, 0, 1, random);
    }
}
