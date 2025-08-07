package me.lukiiy.luckyCubes;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attributable;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Directional;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.structure.Structure;
import org.bukkit.structure.StructureManager;
import org.bukkit.util.Vector;

import java.io.IOException;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Used to store effects to when a LuckyCube is broken.
 */
public interface Consequence {
    String id();

    default Type type() {
        return Type.NEUTRAL;
    }

    default double weight() {
        return 1;
    }

    void effect(ConsequenceContext context);

    enum Type {
        LUCKY,
        NEUTRAL,
        UNLUCKY
    }

    // UTILS
    static Structure structureRegisterAndGet(JavaPlugin plugin, String id) {
        NamespacedKey key = new NamespacedKey(plugin, id);
        StructureManager manager = Bukkit.getStructureManager();

        if (manager.getStructure(key) != null) return manager.getStructure(key);
        Structure structure = null;

        try {
            structure = manager.loadStructure(Objects.requireNonNull(plugin.getResource("structures/" + id + ".nbt")));
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (structure != null) manager.registerStructure(new NamespacedKey(plugin, id), structure);
        return structure;
    }

    static Set<Location> getCircleEdge(Location center, int radius) {
        int rSq = (int) Math.pow(radius, 2);

        return IntStream.rangeClosed(-radius, radius).boxed()
                .flatMap(x -> IntStream.rangeClosed(-radius, radius)
                        .mapToObj(z -> new int[]{x, z}))
                .filter(offset -> Math.abs(Math.pow(offset[0], 2) + Math.pow(offset[1], 2) - rSq) <= 1)
                .map(offset -> center.clone().add(offset[0], 0, offset[1]))
                .collect(Collectors.toSet());
    }

    static void applyModifier(Attributable entity, Attribute attribute, AttributeModifier modifier) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance != null) instance.addModifier(modifier);
    }

    static BlockFace getClosestFace(Vector direction) {
        BlockFace closest = BlockFace.NORTH;
        double closestDot = -Double.MAX_VALUE;

        for (BlockFace face : BlockFace.values()) {
            if (face == BlockFace.SELF) continue;
            Vector faceVec = new Vector(face.getModX(), face.getModY(), face.getModZ());
            double dot = direction.dot(faceVec);

            if (dot > closestDot) {
                closestDot = dot;
                closest = face;
            }
        }

        return closest;
    }

    static void faceBlockToEntity(Block block, Entity entity) {
        if (!(block.getBlockData() instanceof Directional directional)) return;

        Vector blockCenter = block.getLocation().toCenterLocation().toVector();
        Vector entityPos = entity.getLocation().toVector();
        Vector direction = entityPos.subtract(blockCenter).normalize();

        BlockFace closestFace = getClosestFace(direction);

        if (directional.getFaces().contains(closestFace)) {
            directional.setFacing(closestFace);
            block.setBlockData(directional);
        }
    }
}
