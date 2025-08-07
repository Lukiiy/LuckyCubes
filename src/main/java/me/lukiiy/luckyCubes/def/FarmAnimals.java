package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.entity.EntityType;

import java.util.EnumSet;

public class FarmAnimals implements Consequence {
    private static final EnumSet<EntityType> types = EnumSet.of(EntityType.PIG, EntityType.CHICKEN, EntityType.COW, EntityType.SHEEP);

    @Override
    public String id() {
        return "farmAnimals";
    }

    @Override
    public void effect(ConsequenceContext context) {
        types.forEach(t -> context.world().spawnEntity(context.location(), t));
    }
}
