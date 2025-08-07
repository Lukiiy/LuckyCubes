package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

public class PigRide implements Consequence {
    @Override
    public String id() {
        return "pigRide";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawnEntity(context.location(), EntityType.PIG);
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.CARROT_ON_A_STICK));
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.SADDLE));
    }
}
