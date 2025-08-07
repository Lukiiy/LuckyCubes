package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ColorableArmorMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.EquippableComponent;

import java.util.Random;

public class CoolItems implements Consequence {
    private final Random random;
    private final ItemStack[] items = {shrinkingShovel(), weirdFern(), jumpBoots(), antiGravityLeggings(), kbResistantLeather(), reachRod()};

    public CoolItems(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "coolItems";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawnParticle(Particle.SMOKE, context.location(), 16, .5, .5, .5, 0);
        context.world().playSound(context.location(), Sound.BLOCK_FIRE_EXTINGUISH, 1, 1);
        context.world().dropItemNaturally(context.location(), items[random.nextInt(items.length)]);
    }

    // Items
    private static ItemStack shrinkingShovel() {
        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "shrink_shovel");
        ItemStack item = ItemStack.of(Material.GOLDEN_SHOVEL);
        ItemMeta meta = item.getItemMeta();

        meta.addAttributeModifier(Attribute.SCALE, new AttributeModifier(key, -.25, AttributeModifier.Operation.MULTIPLY_SCALAR_1, EquipmentSlotGroup.MAINHAND));
        meta.addAttributeModifier(Attribute.ATTACK_SPEED, new AttributeModifier(key, 0.125, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));

        meta.itemName(Component.text("Shrinking Shovel"));
        meta.setRarity(ItemRarity.EPIC);

        meta.addEnchant(Enchantment.UNBREAKING, 3, false);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES);

        item.setItemMeta(meta);
        return item;
    }

    private static ItemStack weirdFern() {
        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "weird_fern");
        ItemStack item = ItemStack.of(Material.PAPER);
        ItemMeta meta = item.getItemMeta();

        meta.setItemModel(NamespacedKey.minecraft("fern"));
        meta.addAttributeModifier(Attribute.ATTACK_SPEED, new AttributeModifier(key, 4, AttributeModifier.Operation.MULTIPLY_SCALAR_1, EquipmentSlotGroup.MAINHAND));
        meta.addAttributeModifier(Attribute.ARMOR_TOUGHNESS, new AttributeModifier(key, -.5, AttributeModifier.Operation.MULTIPLY_SCALAR_1, EquipmentSlotGroup.MAINHAND));
        meta.addAttributeModifier(Attribute.ATTACK_SPEED, new AttributeModifier(new NamespacedKey(LuckyCubes.getInstance(), "weird_fern_2"), -4, AttributeModifier.Operation.MULTIPLY_SCALAR_1, EquipmentSlotGroup.OFFHAND));
        meta.addAttributeModifier(Attribute.GRAVITY, new AttributeModifier(key, 0.125, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.HAND));
        meta.addAttributeModifier(Attribute.STEP_HEIGHT, new AttributeModifier(key, 0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));

        meta.itemName(Component.text("weird fern"));
        meta.setRarity(ItemRarity.UNCOMMON);

        meta.setEnchantmentGlintOverride(true);
        meta.setEnchantable(3);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES);

        EquippableComponent eqippable = meta.getEquippable();
        eqippable.setSwappable(true);
        eqippable.setSlot(EquipmentSlot.LEGS);
        eqippable.setEquipSound(Sound.ENTITY_GHAST_SHOOT);

        meta.setEquippable(eqippable);

        item.setItemMeta(meta);
        return item;
    }

    public ItemStack jumpBoots() {
        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "jump_boots");
        ItemStack item = ItemStack.of(Material.LEATHER_BOOTS);
        ColorableArmorMeta meta = (ColorableArmorMeta) item.getItemMeta();

        meta.setColor(Color.fromRGB(123, 181, 56));

        meta.addAttributeModifier(Attribute.JUMP_STRENGTH, new AttributeModifier(key, 2, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.FEET));
        meta.addAttributeModifier(Attribute.SAFE_FALL_DISTANCE, new AttributeModifier(key, 2, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.FEET));

        meta.itemName(Component.text("Leaping Boots"));
        meta.setRarity(ItemRarity.EPIC);

        item.setItemMeta(meta);
        return item;
    }

    public ItemStack antiGravityLeggings() {
        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "antigrav_leggings");
        ItemStack item = ItemStack.of(Material.CHAINMAIL_LEGGINGS);
        ItemMeta meta = item.getItemMeta();

        meta.addAttributeModifier(Attribute.GRAVITY, new AttributeModifier(key, -0.02, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.LEGS));
        meta.addAttributeModifier(Attribute.SAFE_FALL_DISTANCE, new AttributeModifier(key, 2, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.LEGS));

        meta.addEnchant(Enchantment.UNBREAKING, 1, false);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);

        meta.setEnchantable(1);
        meta.setRarity(ItemRarity.EPIC);

        item.setItemMeta(meta);
        return item;
    }

    public ItemStack kbResistantLeather() {
        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "kbresist_leather");
        ItemStack item = ItemStack.of(Material.LEATHER);
        ItemMeta meta = item.getItemMeta();

        meta.addAttributeModifier(Attribute.KNOCKBACK_RESISTANCE, new AttributeModifier(key, 100, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.OFFHAND));
        meta.addAttributeModifier(Attribute.EXPLOSION_KNOCKBACK_RESISTANCE, new AttributeModifier(key, 100, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.OFFHAND));

        meta.itemName(Component.text("Boingless Leather"));
        meta.setRarity(ItemRarity.EPIC);

        item.setItemMeta(meta);
        return item;
    }

    public ItemStack reachRod() {
        NamespacedKey key = new NamespacedKey(LuckyCubes.getInstance(), "reach_rod");
        ItemStack item = ItemStack.of(Material.PAPER);
        ItemMeta meta = item.getItemMeta();

        meta.setItemModel(NamespacedKey.minecraft("breeze_rod"));
        meta.addAttributeModifier(Attribute.ENTITY_INTERACTION_RANGE, new AttributeModifier(key, 1.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        meta.addAttributeModifier(Attribute.BLOCK_INTERACTION_RANGE, new AttributeModifier(key, 2, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));

        meta.itemName(Component.text("Long Rod"));
        meta.setRarity(ItemRarity.RARE);

        item.setItemMeta(meta);
        return item;
    }

}
