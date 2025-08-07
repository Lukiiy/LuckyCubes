package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.entity.EnderSignal;
import org.bukkit.inventory.ItemStack;

public class YaSignal implements Consequence {
    @Override
    public String id() {
        return "yaSignal";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), EnderSignal.class, s -> {
            s.setTargetLocation(context.player() == null ? context.location().add(0, 16, 0) : context.player().getLocation().add(0, 1, 0));
            s.setDropItem(false);
            s.setItem(ItemStack.of(Material.END_CRYSTAL));
        });
    }
}
