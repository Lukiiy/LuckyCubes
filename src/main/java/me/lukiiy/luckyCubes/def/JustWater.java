package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;

import java.util.Random;

public class JustWater implements Consequence {
    @Override
    public String id() {
        return "justWater";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.WATER);
        context.world().playSound(context.location(), Sound.ENTITY_GENERIC_SPLASH, 1, 1);
    }
}
