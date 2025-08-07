package me.lukiiy.luckyCubes;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record ConsequenceContext(@NotNull Location location, @NotNull Block block, @Nullable Player player, @NotNull TriggerReason trigger) {
    public @NotNull World world() {
        return location.getWorld() != null ? location.getWorld() : block.getWorld();
    }

    public double luckFactor() {
        if (player == null) return 0;
        return LuckyCubes.getLuckFactor(player);
    }

    public enum TriggerReason {
        BLOCK,
        ITEM,
        COMMAND,
        REDSTONE,
        CUSTOM
    }
}
