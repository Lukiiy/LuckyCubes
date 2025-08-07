package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Enderman;

public class CakeDelivery implements Consequence {
    @Override
    public String id() {
        return "cakeDelivery";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Enderman.class, ender -> {
            ender.customName(Component.text("Cake Delivery Enderman!").color(TextColor.color(0xFFEF42)).decorate(TextDecoration.BOLD));

            ender.setCarriedBlock(Material.CAKE.createBlockData());
            ender.setScreaming(true);
            ender.setCanPickupItems(false);
        });
    }
}
