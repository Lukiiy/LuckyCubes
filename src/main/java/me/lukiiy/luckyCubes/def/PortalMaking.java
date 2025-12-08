package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PortalMaking implements Consequence {
    @Override
    public String id() {
        return "portalMakin";
    }

    @Override
    public void effect(ConsequenceContext context) {
        World world = context.world();
        Location loc = context.location().clone();

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), loc, task -> {
            Block[] frame = getPortalFrame(world, loc);
            int placed = 0;

            for (Block b : frame) {
                if (!b.getType().isEmpty()) continue;

                b.setType(Material.OBSIDIAN);
                placed++;
                if (placed >= 2) break;
            }

            if (Arrays.stream(frame).allMatch(b -> b.getType() == Material.OBSIDIAN)) task.cancel();
        }, 1L, 10L);
    }

    private Block[] getPortalFrame(World w, Location loc) {
        List<Block> blocks = new ArrayList<>();

        int x = loc.getBlockX();
        int y = loc.getBlockY();
        int z = loc.getBlockZ();

        for (int yy = 0; yy < 5; yy++) {
            blocks.add(w.getBlockAt(x, y + yy, z));
            blocks.add(w.getBlockAt(x + 3, y + yy, z));
        }

        for (int xx = 0; xx < 4; xx++) {
            blocks.add(w.getBlockAt(x + xx, y, z));
            blocks.add(w.getBlockAt(x + xx, y + 4, z));
        }

        return blocks.toArray(new Block[0]);
    }
}
