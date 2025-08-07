package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.BlockFace;

public class LavaSpill implements Consequence {
    @Override
    public String id() {
        return "lavaSpill";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.LAVA);
        context.block().getRelative(BlockFace.UP).setType(Material.LAVA);
        context.block().getRelative(BlockFace.DOWN).setType(Material.LAVA);
        context.block().getRelative(BlockFace.NORTH).setType(Material.LAVA);
        context.block().getRelative(BlockFace.SOUTH).setType(Material.LAVA);
        context.block().getRelative(BlockFace.EAST).setType(Material.LAVA);
        context.block().getRelative(BlockFace.WEST).setType(Material.LAVA);
        context.world().playSound(context.location(), Sound.BLOCK_LAVA_POP, 1, 1);
    }
}
