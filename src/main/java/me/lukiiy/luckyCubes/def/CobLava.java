package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.BlockDisplay;

import java.util.concurrent.atomic.AtomicInteger;

public class CobLava implements Consequence {
    @Override
    public String id() {
        return "cobLava";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        Block block = context.player() != null ? context.player().getLocation().getBlock() : context.block();
        Block under = block.getRelative(BlockFace.DOWN);

        context.world().spawn(under.getLocation(), BlockDisplay.class, e -> {
            e.setBlock(under.getBlockData());
            e.setPersistent(false);

            AtomicInteger timer = new AtomicInteger(15);

            e.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), task -> {
                if (timer.get() < 1) {
                    task.cancel();
                    e.remove();
                    return;
                }

                timer.getAndDecrement();
            }, null, 1L, 20L);
        });

        block.setType(Material.COBWEB);
        under.setType(Material.LAVA);
    }
}
