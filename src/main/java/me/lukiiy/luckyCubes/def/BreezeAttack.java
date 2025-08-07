package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.entity.Breeze;

public class BreezeAttack implements Consequence {
    @Override
    public String id() {
        return "breezeAttack";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Breeze.class, b -> {
            b.setTarget(context.player());
        });
    }
}
