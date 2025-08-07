package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;

import java.util.Random;

public class Anvils implements Consequence {
    private final Material[] anvils = {Material.ANVIL, Material.DAMAGED_ANVIL, Material.CHIPPED_ANVIL};
    private final Random random;

    public Anvils(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "anvils";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        Location loc = context.player() == null ? context.location() : context.player().getLocation();

        context.world().playSound(loc, Sound.BLOCK_ANVIL_DESTROY, 0.75f, 1);
        int y = random.nextInt(5) + 3;

        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                Block anvil = context.world().getBlockAt(loc.clone().add(x, y, z));
                anvil.setType(anvils[random.nextInt(anvils.length)]);
            }
        }
    }
}
