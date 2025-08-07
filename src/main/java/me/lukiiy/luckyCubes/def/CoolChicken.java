package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.entity.Chicken;

public class CoolChicken implements Consequence {
    @Override
    public String id() {
        return "coolChicken";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Chicken.class, c -> {
            c.setEggLayTime(c.getEggLayTime() / 2);
            c.setIsChickenJockey(true);
            c.customName(Component.text("Cool Chicken").color(TextColor.color(0xFFEF42)).decorate(TextDecoration.BOLD));
        });
    }
}
