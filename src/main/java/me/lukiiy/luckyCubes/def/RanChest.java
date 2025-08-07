package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Chest;
import org.bukkit.block.data.Directional;
import org.bukkit.inventory.ItemStack;
import org.bukkit.loot.LootContext;
import org.bukkit.loot.LootTable;

import java.util.List;
import java.util.Random;

public class RanChest implements Consequence {
    private final Random random;
    private final String[] loots = {"abandoned_mineshaft", "bastion_bridge", "ancient_city_ice_box", "bastion_treasure", "ruined_portal", "desert_pyramid", "woodland_mansion"};

    public RanChest(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "ranChest";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.CHEST);
        Chest chest = (Chest) context.block().getState();

        LootTable loot = Bukkit.getLootTable(NamespacedKey.minecraft( "chests/" + loots[random.nextInt(loots.length)]));
        if (loot == null) return;

        List<ItemStack> items = loot.populateLoot(random, new LootContext.Builder(context.location()).luck((float) context.luckFactor()).build()).stream().toList();
        items.forEach(i -> chest.getSnapshotInventory().addItem(i));
        chest.update();

        Bukkit.getRegionScheduler().execute(LuckyCubes.getInstance(), context.location(), () -> {
            if (context.player() != null) Consequence.faceBlockToEntity(chest.getBlock(), context.player());
        });
    }
}
