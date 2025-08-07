package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.ThrownExpBottle;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import java.util.concurrent.atomic.AtomicInteger;

public class EnchantingTable implements Consequence {
    @Override
    public String id() {
        return "enchantingTable";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.ENCHANTING_TABLE);
        Location entityLoc = context.location().add(0, 1, 0);

        context.world().dropItem(entityLoc, ItemStack.of(Material.LAPIS_LAZULI, 6));
        context.world().playSound(entityLoc, Sound.BLOCK_ENCHANTMENT_TABLE_USE, 1, 1);

        AtomicInteger x = new AtomicInteger();
        Bukkit.getRegionScheduler().runAtFixedRate(LuckyCubes.getInstance(), context.location(), (task) -> {
            if (x.get() == 4) task.cancel();

            context.world().spawn(entityLoc, ThrownExpBottle.class, e -> {
                Vector vel = e.getVelocity();
                vel.setY(1);
                e.setVelocity(vel);
            });

            x.getAndIncrement();
        }, 1L, 5L);
    }
}
