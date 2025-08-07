package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.entity.Bat;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class TNTScare implements Consequence {
    @Override
    public String id() {
        return "tntAttack";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 7; i++) {
            Bat bat = context.world().spawn(context.location(), Bat.class, b -> {
                b.setPersistent(false);
                b.setSilent(true);
                b.setCollidable(false);
                b.setInvisible(true);
                b.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, PotionEffect.INFINITE_DURATION, 1, false, false));
            });

            TNTPrimed tnt = context.world().spawn(context.location(), TNTPrimed.class, t -> {
                t.setFuseTicks(80);
                t.setPersistent(false);
            });

            bat.addPassenger(tnt);

            bat.getScheduler().execute(LuckyCubes.getInstance(), () -> {
                bat.removePassenger(tnt);
                bat.remove();
            }, null, 100);
        }
    }
}
