package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.block.Block;
import org.bukkit.entity.Spider;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Random;

public class SpiderTrap implements Consequence {
    private final Random random;

    public SpiderTrap(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "spiderTrap";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() != null) {
            context.player().playSound(context.player(), Sound.AMBIENT_CAVE, 1, 1);
            context.player().addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 600, 1));
            if (random.nextBoolean()) context.player().addPotionEffect(new PotionEffect(PotionEffectType.POISON, 200, 1));
        }

        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), id());

        Consequence.getCircleEdge(context.location(), 4).stream().filter(loc -> {
            Block b = loc.getBlock();
            return b.isPassable();
        }).forEach(loc -> context.world().spawn(loc, Spider.class, s -> {
            s.setPersistent(false);
            Consequence.applyModifier(s, Attribute.MAX_HEALTH, new AttributeModifier(key, -5, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
            s.setTarget(context.player());
        }));
    }
}
