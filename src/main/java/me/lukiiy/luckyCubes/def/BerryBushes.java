package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;

public class BerryBushes implements Consequence {
    @Override
    public String id() {
        return "berryBush";
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                Block berry = context.world().getBlockAt(context.location().clone().add(x, 0, z));
                berry.setType(Material.SWEET_BERRY_BUSH, false);

                Ageable ageable = (Ageable) berry;
                ageable.setAge(ageable.getMaximumAge());
            }
        }
    }
}
