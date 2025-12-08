package me.lukiiy.luckyCubes;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.*;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class Listen implements Listener {
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void breakCube(BlockBreakEvent e) {
        Block b = e.getBlock();
        if (!LuckyCubes.getInstance().isLuckyCube(b)) return;

        e.setDropItems(false);
        e.setExpToDrop(0);
        LuckyCubes.getInstance().breakLuckyCube(b, e.getPlayer(), ConsequenceContext.TriggerReason.BLOCK);
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void placeCube(BlockPlaceEvent e) {
        ItemStack hand = e.getItemInHand();
        if (hand.getType() != LuckyCubes.getInstance().getBase() || !hand.getPersistentDataContainer().getOrDefault(LuckyCubes.KEY, PersistentDataType.BOOLEAN, false)) return;

        LuckyCubes.getInstance().placeLuckyCube(e.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void powerCube(BlockRedstoneEvent e) {
        if (e.getOldCurrent() == e.getNewCurrent()) return;
        if (e.getNewCurrent() <= 0) return;

        for (BlockFace face : BlockFace.values()) {
            Block neighbor = e.getBlock().getRelative(face);

            if (LuckyCubes.getInstance().isLuckyCube(neighbor)) LuckyCubes.getInstance().breakLuckyCube(neighbor, null, ConsequenceContext.TriggerReason.REDSTONE);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void explodeCube(BlockExplodeEvent e) {
        e.blockList().removeIf(LuckyCubes.getInstance()::isLuckyCube);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void entityExplodeCube(EntityExplodeEvent e) {
        e.blockList().removeIf(LuckyCubes.getInstance()::isLuckyCube);
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void moveCube(BlockPistonExtendEvent e) {
        e.getBlocks().stream().filter(LuckyCubes.getInstance()::isLuckyCube).map(b -> true).forEach(e::setCancelled);
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void moveCube(BlockPistonRetractEvent e) {
        e.getBlocks().stream().filter(LuckyCubes.getInstance()::isLuckyCube).map(b -> true).forEach(e::setCancelled);
    }
}
