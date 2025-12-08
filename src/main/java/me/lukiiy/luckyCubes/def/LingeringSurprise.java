package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.AreaEffectCloudApplyEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionType;

import java.util.Random;

public class LingeringSurprise implements Consequence {
    private final Random random;
    private final NamespacedKey key;
    private final PotionType[] effects = {PotionType.HARMING, PotionType.INFESTED, PotionType.SLOWNESS, PotionType.WEAKNESS, PotionType.POISON, PotionType.OOZING, PotionType.WEAVING};

    public LingeringSurprise(Random random) {
        this.random = random;
        this.key = new NamespacedKey(LuckyCubes.getInstance(), id());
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
        World world = context.world();
        Location loc = context.location();
        float maxRadius = 6f + random.nextFloat() * 4f;

        AreaEffectCloud potion = world.spawn(loc, AreaEffectCloud.class, cloud -> {
            cloud.setBasePotionType(effects[random.nextInt(effects.length)]);
            cloud.setRadius(0.2f);
            cloud.setRadiusPerTick(0);
            cloud.setRadiusOnUse(0);
            cloud.setReapplicationDelay(300);
            cloud.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);
        });

        potion.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), task -> {
            if (!potion.isValid()) {
                task.cancel();
                return;
            }

            potion.setRadius(potion.getRadius() + .05f);

            if (potion.getRadius() >= maxRadius) {
                potion.remove();
                task.cancel();
            }
        }, null, 1L, 2L);
    }
}
