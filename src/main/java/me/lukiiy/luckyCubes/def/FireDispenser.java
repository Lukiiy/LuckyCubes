package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Dispenser;
import org.bukkit.block.data.Directional;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import java.util.concurrent.atomic.AtomicInteger;

public class FireDispenser implements Consequence {
    @Override
    public String id() {
        return "fireDispenser";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.DISPENSER);

        Dispenser dispenser = (Dispenser) context.block().getState();

        AtomicInteger count = new AtomicInteger(5);
        dispenser.getInventory().addItem(ItemStack.of(Material.FIRE_CHARGE, count.get()));

        Bukkit.getRegionScheduler().execute(LuckyCubes.getInstance(), context.location(), () -> {
            if (context.player() != null) Consequence.faceBlockToEntity(dispenser.getBlock(), context.player());
        });

        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), context.location(), (task) -> {
            if (count.get() == 0) task.cancel();

            dispenser.dispense();
            count.getAndDecrement();
        }, 1L, 10L);
    }

}
