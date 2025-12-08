package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class WaterClutch implements Consequence {
    @Override
    public String id() {
        return "waterClutch";
    }

    @Override
    public Type type() {
        return Type.UNLUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() == null) return;

        Player player = context.player();
        Location base = context.location();
        World world = context.world();
        int highestClear = -1;

        for (int i = 1; i <= 32; i++) {
            if (world.getBlockAt(base.clone().add(0, i, 0)).getType().isAir()) highestClear = i;
            else break;
        }

        if (highestClear < 4) {
            player.sendMessage(Component.text("You don't even have space to do a water clutch right now... So get nothing instead.").color(NamedTextColor.RED));
            return;
        }

        Location loc = base.clone().add(.5, highestClear, .5);
        loc.setPitch(180);

        player.teleportAsync(loc);
        player.getInventory().addItem(new ItemStack(Material.WATER_BUCKET));
        player.sendMessage(Component.text("Good luck!").color(NamedTextColor.DARK_AQUA));
    }
}
