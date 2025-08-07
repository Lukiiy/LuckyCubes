package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.util.Vector;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class ArrowShower implements Consequence {
    private final Random random;

    public ArrowShower(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "arrowShower";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        AtomicInteger x = new AtomicInteger();

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), context.location(), (task) -> {
            if (x.get() == 25) task.cancel();

            context.world().spawn(context.location().clone().add(random.nextDouble(-1, 1), 0, random.nextDouble(-1, 1)), Arrow.class, arrow -> {
                arrow.setHasLeftShooter(true);
                arrow.setPickupStatus(AbstractArrow.PickupStatus.CREATIVE_ONLY);
                arrow.setCritical(random.nextBoolean());
                arrow.setDamage(random.nextDouble(4, 8));
                arrow.setHasBeenShot(true);
                arrow.setHitSound(Sound.ENTITY_SKELETON_STEP);

                Vector vel = arrow.getVelocity();
                vel.setX(random.nextDouble(-0.5, 0.5));
                vel.setY(random.nextDouble(-0.5, 0.5));
                vel.setZ(random.nextDouble(-0.5, 0.5));

                arrow.setVelocity(vel);
            });

            x.getAndIncrement();
        }, 1L, 5L);

        if (context.player() != null) context.player().sendMessage(Component.text("Oh no!").color(NamedTextColor.RED));
    }
}
