package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Silverfish;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Objects;
import java.util.Random;

public class FuriousMobs implements Consequence, Listener {
    private final Random random;
    private final NamespacedKey key;
    private final EntityType[] mobs = {EntityType.COW, EntityType.SHEEP, EntityType.PIG};

    public FuriousMobs(Random random) {
        this.random = random;
        this.key = new NamespacedKey(LuckyCubes.getInstance(), id());
    }

    @Override
    public String id() {
        return "furiousMobs";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 4; i++) {
            Entity entity = context.world().spawn(context.location(), Objects.requireNonNull(mobs[random.nextInt(mobs.length)].getEntityClass()));
            if (!(entity instanceof LivingEntity livingEntity)) return;

            Silverfish controller = context.world().spawn(context.location(), Silverfish.class, s -> {
                s.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, PotionEffect.INFINITE_DURATION, 1, false, false));
                s.setPersistent(false);
                s.setSilent(true);
                s.setAggressive(true);
                s.setLootTable(null);
                s.customName(Component.translatable(livingEntity.getType().translationKey()));

                s.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);
                livingEntity.addPassenger(s);
            });

            livingEntity.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), (task) -> {
                if (!livingEntity.isValid()) controller.remove();
            }, controller::remove, 1L, 10L);
        }
    }

    @EventHandler
    public void noSilverfishDmg(EntityDamageByEntityEvent e) {
        if (!(e.getEntity() instanceof Silverfish) && !(e.getDamager() instanceof LivingEntity)) return;
        if (!e.getEntity().getPersistentDataContainer().has(key)) return;

        LivingEntity damager = (LivingEntity) e.getDamager();
        Entity vehicle = e.getEntity().getVehicle();

        if (vehicle == null) {
            e.getEntity().remove();
            return;
        }

        damager.attack(e.getEntity().getVehicle());
    }
}
