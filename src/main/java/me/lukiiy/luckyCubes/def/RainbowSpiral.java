package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

public class RainbowSpiral implements Consequence {
    private static final Material[] COLORS = { Material.WHITE_TERRACOTTA, Material.ORANGE_TERRACOTTA, Material.MAGENTA_TERRACOTTA, Material.LIGHT_BLUE_TERRACOTTA, Material.YELLOW_TERRACOTTA, Material.LIME_TERRACOTTA, Material.PINK_TERRACOTTA, Material.GRAY_TERRACOTTA, Material.LIGHT_GRAY_TERRACOTTA, Material.CYAN_TERRACOTTA, Material.PURPLE_TERRACOTTA, Material.BLUE_TERRACOTTA, Material.BROWN_TERRACOTTA, Material.GREEN_TERRACOTTA, Material.RED_TERRACOTTA, Material.BLACK_TERRACOTTA };

    @Override
    public String id() {
        return "rainbowSpiral";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        Location loc = context.location().clone();
        World w = context.world();

        int x = loc.getBlockX(), y = loc.getBlockY(), z = loc.getBlockZ();
        int dir = 0;

        for (int i = 0; i < 16; i++) {
            w.getBlockAt(x, y++, z).setType(COLORS[i % COLORS.length]);

            if (i % 2 == 1) dir = (dir + 1) & 3; // rot every 2 blocks
            switch (dir) {
                case 0 -> x++;
                case 1 -> z++;
                case 2 -> x--;
                case 3 -> z--;
            }
        }

        Block last = w.getBlockAt(x, y, z);
        last.setType(Material.DIAMOND_BLOCK);

        w.strikeLightningEffect(last.getLocation());
    }
}
