package me.lukiiy.luckyCubes.def;

import io.papermc.paper.entity.LookAnchor;
import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class MiniMe implements Consequence {
    @Override
    public String id() {
        return "miniMe";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.world().spawn(context.location().add(0, -.5, 0), ArmorStand.class, a -> {
            a.setArms(true);
            a.setSmall(true);
            a.setBasePlate(false);
            a.setPersistent(false);
            a.setCanTick(false);

            a.customName(Component.text("Mini ").append(context.player() != null ? context.player().displayName() : Component.text("Me")));
            a.setCustomNameVisible(true);
            if (context.player() != null) a.lookAt(context.player().getEyeLocation().toCenter(), LookAnchor.EYES);

            a.setItem(EquipmentSlot.HEAD, head(context.player()));
            a.setItem(EquipmentSlot.CHEST, ItemStack.of(Material.LEATHER_CHESTPLATE));
            a.setItem(EquipmentSlot.LEGS, ItemStack.of(Material.LEATHER_LEGGINGS));
            a.setItem(EquipmentSlot.FEET, ItemStack.of(Material.LEATHER_BOOTS));
            a.setItem(EquipmentSlot.HAND, ItemStack.of(Material.STONE_PICKAXE));
        });
    }

    private static ItemStack head(Player p) {
        ItemStack item = ItemStack.of(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) item.getItemMeta();

        if (p != null) meta.setPlayerProfile(p.getPlayerProfile());

        item.setItemMeta(meta);
        return item;
    }
}
