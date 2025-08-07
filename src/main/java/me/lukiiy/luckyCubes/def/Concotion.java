package me.lukiiy.luckyCubes.def;

import io.papermc.paper.util.Tick;
import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;

import java.time.Duration;
import java.util.Random;

public class Concotion implements Consequence {
    private final PotionEffectType[] good = {
            PotionEffectType.SPEED,
            PotionEffectType.HASTE,
            PotionEffectType.STRENGTH,
            PotionEffectType.JUMP_BOOST,
            PotionEffectType.REGENERATION,
            PotionEffectType.FIRE_RESISTANCE,
            PotionEffectType.ABSORPTION,
            PotionEffectType.DOLPHINS_GRACE,
            PotionEffectType.HERO_OF_THE_VILLAGE
    };

    private final PotionEffectType[] bad = {
            PotionEffectType.SLOWNESS,
            PotionEffectType.MINING_FATIGUE,
            PotionEffectType.BLINDNESS,
            PotionEffectType.POISON,
            PotionEffectType.WITHER,
            PotionEffectType.LEVITATION
    };

    private final Random random;

    public Concotion(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "concotion";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().dropItemNaturally(context.location(), concotion());
    }

    private ItemStack concotion() {
        ItemStack item = ItemStack.of(Material.POTION);
        PotionMeta meta = (PotionMeta) item.getItemMeta();
        boolean positive = random.nextBoolean();

        meta.setBasePotionType(PotionType.AWKWARD);
        PotionEffectType[] pool = positive ? good : bad;

        for (int i = 0; i < random.nextInt(3) + 2; i++) {
            PotionEffectType effectType = pool[random.nextInt(pool.length)];

            int duration = random.nextInt(30) + 30;
            if (!positive) duration /= 2;

            meta.addCustomEffect(new PotionEffect(effectType, Tick.tick().fromDuration(Duration.ofSeconds(duration)), random.nextInt(3) + 1), true);
        }

        meta.setColor(Color.fromRGB(random.nextInt(256), random.nextInt(256), random.nextInt(256)));
        meta.itemName(Component.text("Concotion"));
        meta.setRarity(ItemRarity.values()[ItemRarity.values().length - 1]);

        item.setItemMeta(meta);
        return item;
    }
}
