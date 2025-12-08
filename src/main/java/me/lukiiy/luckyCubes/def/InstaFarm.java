package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.Ageable;
import org.bukkit.block.data.type.Farmland;

import java.util.Random;

public class InstaFarm implements Consequence {
    private final Random random;

    public InstaFarm(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "instaFarm";
    }

    @Override
    public void effect(ConsequenceContext context) {
        World world = context.world();
        Location base = context.location().clone();
        Material plant = switch (random.nextInt(3)) {
            case 0 -> Material.WHEAT;
            case 1 -> Material.CARROTS;
            default -> Material.POTATOES;
        };

        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                Block block = world.getBlockAt(base.clone().add(x, 0, z));

                if (x == 0 && z == 0) {
                    block.setType(Material.WATER);
                    continue;
                }

                block.setType(Material.FARMLAND);

                Farmland data = (Farmland) block.getBlockData();
                data.setMoisture(data.getMaximumMoisture());
                block.setBlockData(data);

                Block crop = block.getRelative(BlockFace.UP);
                crop.setType(plant);
                if (crop.getBlockData() instanceof Ageable ageable) {
                    ageable.setAge(ageable.getMaximumAge());
                    crop.setBlockData(ageable);
                }
            }
        }
    }
}
