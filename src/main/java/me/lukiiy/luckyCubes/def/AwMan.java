package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.entity.Creeper;

public class AwMan implements Consequence {
    @Override
    public String id() {
        return "awMan";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Creeper.class, c -> c.setPowered(true));
    }
}
