package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class OreTower implements Consequence {
    private final Random random;
    private final Material[] ores = {Material.GOLD_BLOCK, Material.DIAMOND_BLOCK, Material.EMERALD_BLOCK, Material.ANCIENT_DEBRIS, Material.LAPIS_BLOCK};

    public OreTower(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "oreTower";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        Location location = context.location();
        AtomicInteger x = new AtomicInteger();
        int max = random.nextInt(10) + 1;
        Material ore = ores[random.nextInt(ores.length)];

        for (int i = 0; i < max; i++) context.world().getBlockAt(location.blockX(), location.blockY() + max, location.blockZ()).setType(Material.AIR);

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), location, (task) -> {
            if (x.get() == max) task.cancel();

            context.world().spawn(location.clone().toCenterLocation().add(0, x.get(), 0), FallingBlock.class, f -> {
                f.setCancelDrop(false);
                f.setDropItem(true);
                f.setDamagePerBlock(3);
                f.setHurtEntities(true);
                f.setBlockData(Material.STONE_BRICKS.createBlockData());

                if (x.get() == max) f.setBlockData(ore.createBlockData());
            });

            x.getAndIncrement();
        }, 1L, 5L);
    }
}
