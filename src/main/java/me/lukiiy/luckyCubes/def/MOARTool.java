package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.components.FoodComponent;
import org.bukkit.inventory.meta.components.ToolComponent;

public class MOARTool implements Consequence {
    @Override
    public String id() {
        return "moarTool";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItem(context.location(), tool(), drop -> {
            drop.customName(Component.text("A cool tool!"));
            drop.setCustomNameVisible(true);
        });
    }

    private static ItemStack tool() {
        ItemStack item = ItemStack.of(Material.PAPER);
        Damageable meta = (Damageable) item.getItemMeta();

        meta.setItemModel(NamespacedKey.minecraft("iron_hoe"));
        meta.customName(Component.text("MOAR Tool"));
        meta.setMaxStackSize(1);
        meta.setEnchantable(1);
        meta.setRarity(ItemRarity.UNCOMMON);
        meta.setEnchantmentGlintOverride(true);
        meta.setMaxDamage(20);
        meta.setDamage(1);

        ToolComponent toolComponent = meta.getTool();
        toolComponent.setDefaultMiningSpeed(7.5f);
        meta.setTool(toolComponent);

        FoodComponent foodComponent = meta.getFood();
        foodComponent.setCanAlwaysEat(true);
        foodComponent.setNutrition(3);
        meta.setFood(foodComponent);

        item.setItemMeta(meta);
        return item;
    }
}
