package me.lukiiy.luckyCubes.def;

import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.TypedKey;
import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.WanderingTrader;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomTrader implements Consequence {
    private static final List<Material> PIECES = List.of(
            Material.DIAMOND_HELMET,
            Material.DIAMOND_CHESTPLATE,
            Material.DIAMOND_LEGGINGS,
            Material.DIAMOND_BOOTS,
            Material.IRON_HELMET,
            Material.IRON_CHESTPLATE,
            Material.IRON_LEGGINGS,
            Material.IRON_BOOTS
    );

    private static final List<Enchantment> ENCHANTS = List.of(
            Enchantment.PROJECTILE_PROTECTION,
            Enchantment.PROTECTION,
            Enchantment.BLAST_PROTECTION,
            Enchantment.THORNS,
            Enchantment.MENDING,
            Enchantment.UNBREAKING,
            Enchantment.FEATHER_FALLING,
            Enchantment.DEPTH_STRIDER,
            Enchantment.FIRE_PROTECTION,
            Enchantment.FROST_WALKER,
            Enchantment.BINDING_CURSE,
            Enchantment.VANISHING_CURSE
    );

    private final Random random;

    public RandomTrader(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "randomTrader";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        WanderingTrader trader = context.world().spawn(context.location(), WanderingTrader.class, t -> {
            t.setAdult();
            t.setPersistent(false);
            t.customName(Component.text("Lucky Trader").color(NamedTextColor.YELLOW).decorate(TextDecoration.BOLD));
            t.setCustomNameVisible(true);
            t.setRemoveWhenFarAway(true);
            t.setCanDrinkPotion(false);

            if (context.player() != null) t.setWanderingTowards(context.player().getLocation());
        });

        List<MerchantRecipe> trades = new ArrayList<>();
        for (int i = 0; i < random.nextInt(3, 5); i++) {
            MerchantRecipe recipe = new MerchantRecipe(item(), 999);
            recipe.addIngredient(new ItemStack(Material.DIAMOND, random.nextInt(16, 48)));

            trades.add(recipe);
        }

        trader.setRecipes(trades);
    }

    private ItemStack item() {
        ItemStack item = ItemStack.of(PIECES.get(random.nextInt(PIECES.size())));
        ItemMeta meta = item.getItemMeta();

        for (int i = 0; i < 4; i++) {
            Enchantment enchantment = ENCHANTS.get(random.nextInt(ENCHANTS.size()));
            if (enchantment.getSupportedItems().contains(RegistryKey.ITEM.typedKey(item.getType().key()))) meta.addEnchant(ENCHANTS.get(random.nextInt(ENCHANTS.size())), random.nextInt(enchantment.getMaxLevel() + 1) + 1, true);
        }
        item.setItemMeta(meta);

        return item;
    }
}
