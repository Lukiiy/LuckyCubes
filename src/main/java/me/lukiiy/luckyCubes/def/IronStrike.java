package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;

public class IronStrike implements Consequence {
    @Override
    public String id() {
        return "ironStrike";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().strikeLightning(context.location());
        context.block().setType(Material.IRON_BLOCK);
    }
}
