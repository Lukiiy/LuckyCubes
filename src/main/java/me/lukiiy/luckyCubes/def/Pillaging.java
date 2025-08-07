package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.entity.EntityType;

public class Pillaging implements Consequence {
    @Override
    public String id() {
        return "pillaging";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 3; i++) context.world().spawnEntity(context.location(), EntityType.PILLAGER);
    }
}
