package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Zombie;

public class GiantEncounter implements Consequence {
    private final NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "giant");

    @Override
    public String id() {
        return "giantEncounter";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public double weight() {
        return 0.5;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Zombie.class, z -> {
            Consequence.applyModifier(z, Attribute.SCALE, new AttributeModifier(key, 5, AttributeModifier.Operation.ADD_NUMBER));
            Consequence.applyModifier(z, Attribute.JUMP_STRENGTH, new AttributeModifier(key, .3, AttributeModifier.Operation.ADD_NUMBER));
            Consequence.applyModifier(z, Attribute.ATTACK_DAMAGE, new AttributeModifier(key, 7, AttributeModifier.Operation.ADD_NUMBER));
            Consequence.applyModifier(z, Attribute.MAX_HEALTH, new AttributeModifier(key, 30, AttributeModifier.Operation.ADD_NUMBER));

            z.customName(Component.translatable("player.minecraft.giant", "Giant"));
            z.setCustomNameVisible(false);
        });
    }
}
