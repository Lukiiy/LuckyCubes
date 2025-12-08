package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Sign;
import org.bukkit.block.sign.Side;
import org.bukkit.block.sign.SignSide;

public class GoldSign implements Consequence {
    @Override
    public String id() {
        return "goldSign";
    }

    @Override
    public void effect(ConsequenceContext context) {
        Block block = context.block();
        block.setType(Material.GOLD_BLOCK);

        Block signBlock = block.getRelative(BlockFace.UP);
        signBlock.setType(Material.OAK_SIGN);

        if (signBlock.getState() instanceof Sign sign) {
            SignSide front = sign.getSide(Side.FRONT);

            front.line(1, Component.text("A gold block!").color(NamedTextColor.GOLD));
            front.setGlowingText(true);

            sign.update(true);
            sign.setWaxed(true);
        }
    }
}
