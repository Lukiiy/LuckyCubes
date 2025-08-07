package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.potion.PotionType;

import java.util.Random;

public class LingeringSurprise implements Consequence {
    private final Random random;
    private final PotionType[] effects = {PotionType.HARMING, PotionType.INFESTED, PotionType.SLOWNESS, PotionType.WEAKNESS, PotionType.POISON, PotionType.OOZING, PotionType.WEAVING};

    public LingeringSurprise(Random random) {
        this.random = random;
    }


    @Override
    public String id() {
        return "lingeringSurprise";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        AreaEffectCloud potion = context.world().spawn(context.location(), AreaEffectCloud.class, p -> {
            p.setBasePotionType(effects[random.nextInt(effects.length)]);
            p.setRadiusPerTick(.05f);
            p.setRadiusOnUse(0f);
        });

        potion.setRadius(0.2f);

        potion.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), (task) -> {
            if (potion.getRadius() >= 8f) {
                potion.remove();
                task.cancel();
            }
        }, null, 1, 10);
    }
}
