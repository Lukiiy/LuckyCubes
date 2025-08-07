package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.entity.AbstractWindCharge;
import org.bukkit.entity.WindCharge;

public class Windies implements Consequence {
    @Override
    public String id() {
        return "windCharge";
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 6; i++) {
            context.world().spawn(context.location(), WindCharge.class, AbstractWindCharge::explode);
        }
    }
}
