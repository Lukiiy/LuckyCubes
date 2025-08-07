package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

public class RecoveryCompass implements Consequence {
    @Override
    public String id() {
        return "recoveryCompass";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.RECOVERY_COMPASS));
        context.world().playSound(context.location(), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1, 0);
    }
}
