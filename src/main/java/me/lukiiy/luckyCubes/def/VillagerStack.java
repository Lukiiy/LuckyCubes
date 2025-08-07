package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.VillagerCareerChangeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;

public class VillagerStack implements Consequence, Listener {
    private final NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "villagerStack");
    private final Random random;

    public VillagerStack(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "villagerStack";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().playSound(context.location(), Sound.ENTITY_VILLAGER_YES, 1, 1);
        context.world().dropItemNaturally(context.location(), ItemStack.of(Material.EMERALD, (random.nextInt(4) + 1)* 4));

        int count = random.nextInt(3, 8);

        AtomicReference<Villager> last = new AtomicReference<>();
        List<Villager.Profession> professions = Registry.VILLAGER_PROFESSION.stream().toList();
        List<Villager.Type> types = Registry.VILLAGER_TYPE.stream().toList();

        IntStream.range(0, count).forEach(i -> {
            Villager villager = context.world().spawn(context.location(), Villager.class, v -> {
                v.setAdult();

                v.setProfession(professions.get(random.nextInt(professions.size())));
                v.setVillagerType(types.get(random.nextInt(types.size())));

                v.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);

                if (last.get() != null) last.get().addPassenger(v);
            });

           last.set(villager);
        });
    }

    @EventHandler
    public void profession(VillagerCareerChangeEvent e) {
        if (e.getEntity().getPersistentDataContainer().has(key)) e.setCancelled(true);
    }
}
