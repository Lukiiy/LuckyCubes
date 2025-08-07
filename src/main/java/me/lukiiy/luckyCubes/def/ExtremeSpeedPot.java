package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ExtremeSpeedPot implements Consequence {
    @Override
    public String id() {
        return "extremeSpeedPot";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        ItemStack pot = ItemStack.of(Material.SPLASH_POTION);
        PotionMeta meta = (PotionMeta) pot.getItemMeta();

        meta.displayName(Component.text("Potion of Ultra Speed"));
        meta.addCustomEffect(new PotionEffect(PotionEffectType.SPEED, 40, 150), true);

        pot.setItemMeta(meta);
        context.world().dropItemNaturally(context.location(), pot);
    }
}
