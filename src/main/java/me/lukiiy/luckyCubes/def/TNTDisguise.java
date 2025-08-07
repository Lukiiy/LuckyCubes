package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.TNTPrimed;

public class TNTDisguise implements Consequence {
    @Override
    public String id() {
        return "tntDisguise";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), TNTPrimed.class, tnt -> {
            tnt.setBlockData(context.block().getRelative(BlockFace.DOWN).getBlockData());
            tnt.setFuseTicks(120);
            tnt.setSilent(true);

            if (context.player() != null) tnt.setSource(context.player());
        });
    }
}
