package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;

public class EnderChest implements Consequence {
    @Override
    public String id() {
        return "enderChest";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().getBlockAt(context.location()).setType(Material.ENDER_CHEST);
    }
}
