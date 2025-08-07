package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class ToolSet implements Consequence {
    private final Random random;
    private final String[] base = {"wooden", "stone", "iron", "golden", "diamond"};

    public ToolSet(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "toolSet";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        String b = base[random.nextInt(base.length)];

        context.world().dropItemNaturally(context.location(), ItemStack.of(get(b, "pickaxe")));
        context.world().dropItemNaturally(context.location(), ItemStack.of(get(b, "axe")));
        context.world().dropItemNaturally(context.location(), ItemStack.of(get(b, "shovel")));
        context.world().dropItemNaturally(context.location(), ItemStack.of(get(b, "hoe")));

        context.world().playSound(context.location(), Sound.ITEM_ARMOR_EQUIP_GENERIC, 1, 0);
        context.world().playSound(context.location(), Sound.ITEM_SHIELD_BLOCK, 1, 0);
    }

    private Material get(String base, String tool) {
        Material result = Material.matchMaterial(base.toUpperCase() + "_" + tool.toUpperCase());
        return result == null ? Material.AIR : result;
    }
}
