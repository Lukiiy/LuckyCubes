package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.entity.Blaze;

public class BlazeAttack implements Consequence {
    @Override
    public String id() {
        return "blazeAttack";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawnParticle(Particle.FLAME, context.location(), 12, 0.5, 1.5, 0.25, 0);
        context.world().spawn(context.location(), Blaze.class, b -> b.setLootTable(Bukkit.getLootTable(NamespacedKey.minecraft("entities/creeper"))));
    }
}
