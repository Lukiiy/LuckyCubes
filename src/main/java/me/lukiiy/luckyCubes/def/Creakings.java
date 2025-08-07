package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.CreakingHeart;
import org.bukkit.entity.Creaking;
import org.bukkit.util.Vector;

public class Creakings implements Consequence {
    @Override
    public String id() {
        return "creakings";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        Location base = context.player() != null ? context.player().getLocation() : context.location();
        Vector behindDir = base.getDirection().normalize().multiply(-1);

        Consequence.getCircleEdge(base, 4).stream()
                .filter(loc -> {
                    Block b = loc.getBlock();
                    if (!b.isPassable()) return false;

                    return loc.clone().subtract(base).toVector().dot(behindDir) > 1;
                })
                .forEach(loc -> context.world().spawn(loc, Creaking.class, c -> {
                    AttributeInstance inst = c.getAttribute(Attribute.MAX_HEALTH);
                    if (inst != null) inst.setBaseValue(5);

                    if (context.player() != null) {
                        c.activate(context.player());
                        c.setTarget(context.player());
                    }
                }));
    }
}
