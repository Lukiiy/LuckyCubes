package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Slime;

import java.util.Random;

public class SlimeAttack implements Consequence {
    private final Random random;

    public SlimeAttack(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "slimeAttack";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        EntityType type = random.nextBoolean() ? EntityType.SLIME : EntityType.MAGMA_CUBE;

        context.world().spawn(context.location(), type.getEntityClass(), entity -> {
            if (!(entity instanceof Slime slime)) return;

            slime.setSize(random.nextInt(5, 8));
        });
    }
}
