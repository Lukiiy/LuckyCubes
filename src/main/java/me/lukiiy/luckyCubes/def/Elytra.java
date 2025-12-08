package me.lukiiy.luckyCubes.def;

import io.papermc.paper.datacomponent.DataComponentBuilder;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Repairable;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.TypedKey;
import io.papermc.paper.registry.keys.ItemTypeKeys;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.set.RegistrySet;
import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemType;
import org.bukkit.inventory.meta.Damageable;

public class Elytra implements Consequence {
    @Override
    public String id() {
        return "elytra";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public double weight() {
        return 0.2;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().createExplosion(context.location(), .1f, false);
        context.world().dropItemNaturally(context.location(), elytra());
    }

    private ItemStack elytra() {
        ItemStack item = ItemStack.of(Material.ELYTRA);

        item.setData(DataComponentTypes.REPAIRABLE, Repairable.repairable(RegistrySet.keySet(RegistryKey.ITEM, TypedKey.create(RegistryKey.ITEM, ItemType.AIR.key()))));
        item.setData(DataComponentTypes.MAX_DAMAGE, 10);
        item.setData(DataComponentTypes.REPAIR_COST, 999);

        return item;
    }
}
