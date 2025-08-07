package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Sheep;

public class JebSheep implements Consequence {
    @Override
    public String id() {
        return "jebSheep";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Sheep.class, s -> s.customName(Component.text("jeb_")));
    }
}
