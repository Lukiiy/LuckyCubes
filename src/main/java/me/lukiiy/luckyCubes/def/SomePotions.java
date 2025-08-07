package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionType;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class SomePotions implements Consequence {
    private final Material[] potionStyle = {Material.SPLASH_POTION, Material.POTION, Material.LINGERING_POTION};
    private final List<PotionType> potionTypes = Arrays.stream(PotionType.values()).filter(p -> p.isExtendable() || p.isUpgradeable()).collect(Collectors.toUnmodifiableList());

    private final Random rng;

    public SomePotions(Random random) {
        this.rng = random;
    }

    @Override
    public String id() {
        return "somePotions";
    }

    @Override
    public void effect(ConsequenceContext context) {
        for (int i = 0; i < 4; i++) {
            ItemStack potion = ItemStack.of(potionStyle[rng.nextInt(potionStyle.length)]);
            PotionMeta meta = (PotionMeta) potion.getItemMeta();

            meta.setBasePotionType(potionTypes.get(rng.nextInt(potionTypes.size())));
            potion.setItemMeta(meta);

            context.world().dropItemNaturally(context.location(), potion);
        }

        context.world().playSound(context.location(), Sound.ENTITY_SPLASH_POTION_BREAK, 1, 1);
    }
}
