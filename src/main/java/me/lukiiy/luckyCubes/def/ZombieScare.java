package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class ZombieScare implements Consequence {
    private final Material[] helmets = {Material.AIR, Material.CHAINMAIL_HELMET, Material.GOLDEN_HELMET, Material.IRON_HELMET, Material.DIAMOND_HELMET};
    private final Material[] chestplates = {Material.AIR, Material.LEATHER_CHESTPLATE, Material.CHAINMAIL_CHESTPLATE, Material.GOLDEN_CHESTPLATE, Material.IRON_CHESTPLATE};
    private final Material[] leggings = {Material.AIR, Material.LEATHER_LEGGINGS, Material.GOLDEN_LEGGINGS, Material.IRON_LEGGINGS, Material.DIAMOND_LEGGINGS};
    private final Material[] boots = {Material.AIR, Material.LEATHER_BOOTS, Material.CHAINMAIL_BOOTS, Material.IRON_BOOTS, Material.DIAMOND_BOOTS};
    private final Random random;

    public ZombieScare(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "zombiescare";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location(), Zombie.class, z -> {
            z.setCanBreakDoors(true);

            EntityEquipment equip = z.getEquipment();

            equip.setHelmet(new ItemStack(helmets[random.nextInt(helmets.length)]), false);
            equip.setChestplate(new ItemStack(chestplates[random.nextInt(chestplates.length)]), false);
            equip.setLeggings(new ItemStack(leggings[random.nextInt(leggings.length)]), false);
            equip.setBoots(new ItemStack(boots[random.nextInt(boots.length)]), false);

            equip.setHelmetDropChance(1);
            equip.setChestplateDropChance(1);
            equip.setLeggingsDropChance(1);
            equip.setBootsDropChance(1);

            z.setTarget(context.player());
        });
    }
}
