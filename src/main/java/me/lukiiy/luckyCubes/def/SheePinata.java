package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.*;
import org.bukkit.entity.Sheep;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.Random;

public class SheePinata implements Consequence, Listener {
    private final NamespacedKey key;
    private final Random random;

    public SheePinata(Random random) {
        this.random = random;
        this.key = new NamespacedKey(LuckyCubes.getInstance(), id());
    }

    @Override
    public String id() {
        return "sheePinata";
    }

    @Override
    public void effect(ConsequenceContext context) {
        Sheep sheep = context.world().spawn(context.location(), Sheep.class, s -> {
            s.customName(Component.text("Piñata").color(NamedTextColor.LIGHT_PURPLE));
            s.setCustomNameVisible(true);
            s.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);
            s.setColor(DyeColor.LIGHT_BLUE);
            s.clearLootTable();
        });

        sheep.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), task -> {
            if (!sheep.isValid()) task.cancel();
        }, sheep::remove, 1L, 20L);
    }

    @EventHandler
    public void sheepBoom(EntityDeathEvent e) {
        if (!(e.getEntity() instanceof Sheep sheep)) return;
        if (!sheep.getPersistentDataContainer().has(key)) return;

        Location loc = sheep.getLocation();
        World world = sheep.getWorld();

        world.createExplosion(loc, .5f, false, false);

        for (int i = 0; i < 5; i++) {
            Material mat = switch (random.nextInt(4)) {
                case 0 -> Material.PUFFERFISH;
                case 1 -> Material.HONEY_BOTTLE;
                case 2 -> Material.DRIED_KELP;
                default -> Material.GLOW_BERRIES;
            };

            world.dropItemNaturally(loc, new ItemStack(mat, 1 + random.nextInt(2)));
        }
    }
}
