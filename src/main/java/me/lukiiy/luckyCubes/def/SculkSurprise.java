package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Warden;

import java.util.concurrent.atomic.AtomicInteger;

public class SculkSurprise implements Consequence {
    @Override
    public String id() {
        return "sculkSurprise";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public double weight() {
        return 0.25;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.SCULK_SHRIEKER);

        Warden warden = (Warden) context.world().spawnEntity(context.location(), EntityType.WARDEN);
        if (context.player() != null) warden.setDisturbanceLocation(context.player().getLocation());

        AtomicInteger t = new AtomicInteger();

        warden.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), (task) -> {
            if (t.get() == 20) {
                context.world().spawnParticle(Particle.CLOUD, warden.getLocation(), 7, 0.25, 2, 0.25, 0.125);
                warden.remove();
                task.cancel();
            }

            AttributeInstance inst = warden.getAttribute(Attribute.SCALE);
            if (inst != null) inst.setBaseValue(inst.getBaseValue() - 0.025);

            t.getAndIncrement();
        }, null, 1L, 20L);
    }
}
