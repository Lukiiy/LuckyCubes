package me.lukiiy.luckyCubes;

import me.lukiiy.luckyCubes.def.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.Display;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public final class LuckyCubes extends JavaPlugin implements Listener {
    private final Map<String, Consequence> consequences = new HashMap<>();
    public static NamespacedKey KEY;
    private Random random;

    @Override
    public void onEnable() {
        random = ThreadLocalRandom.current();
        KEY = new NamespacedKey(this, "cube");

        getServer().getPluginManager().registerEvents(this, this);

        registerConsequence(new Anvils(random));
        registerConsequence(new ArrowShower(random));
        registerConsequence(new AwMan());
        registerConsequence(new BatsNWitches(random));
        registerConsequence(new BerryBushes());
        registerConsequence(new BigZombie());
        registerConsequence(new BlazeAttack());
        registerConsequence(new BowNArrows(random));
        registerConsequence(new BrewingThing());
        registerConsequence(new Anvils(random));
        registerConsequence(new Concotion(random));
        registerConsequence(new CoolItems(random));
        registerConsequence(new Creakings());
        registerConsequence(new DyeExplosion(random));
        registerConsequence(new Eggs(random));
        registerConsequence(new EnchantingTable());
        registerConsequence(new EnderPearlEye(random));
        registerConsequence(new ExtremeSpeedPot());
        registerConsequence(new FarmAnimals());
        registerConsequence(new FuriousMobs(random));
        registerConsequence(new GoldenApple());
        registerConsequence(new HoleTrap(random));
        registerConsequence(new Horses(random));
        registerConsequence(new IronStrike());
        registerConsequence(new JebSheep());
        registerConsequence(new LingeringSurprise(random));
        registerConsequence(new JustWater());
        registerConsequence(new LavaSpill());
        registerConsequence(new LowOre(random));
        registerConsequence(new MiscItems(random));
        registerConsequence(new MOARTool());
        registerConsequence(new OreSurprise(random));
        registerConsequence(new OreTower(random));
        registerConsequence(new Potatoes(random));
        registerConsequence(new QuartzStuff(random));
        registerConsequence(new SculkSurprise());
        registerConsequence(new SingleShield());
        registerConsequence(new SingleTool(random));
        registerConsequence(new SlimeAttack(random));
        registerConsequence(new SomePotions(random));
        registerConsequence(new SpiderTrap(random));
        registerConsequence(new TNTScare());
        registerConsequence(new ToolSet(random));
        registerConsequence(new Totem());
        registerConsequence(new TreeSpawn(random));
        registerConsequence(new VillagerStack(random));
        registerConsequence(new XPlosion(random));
        registerConsequence(new ZombieScare(random));
        registerConsequence(new RandomTrader(random));
        registerConsequence(new Pillaging());
        registerConsequence(new FoodDelivery(random));
        registerConsequence(new Elytra());
        registerConsequence(new Jengo());
        registerConsequence(new RanChest(random));
        registerConsequence(new FireDispenser());
        registerConsequence(new YaSignal());
        registerConsequence(new RecoveryCompass());
        registerConsequence(new FireExplosion(random));
        registerConsequence(new JustANoteblock());
        registerConsequence(new PigRide());
        registerConsequence(new CopperDock(random));
        registerConsequence(new CakeDelivery());
        registerConsequence(new MeteorShower(random));
        registerConsequence(new Windies());
        registerConsequence(new TNTDisguise());
        registerConsequence(new Pyramid(random));
        registerConsequence(new WaterTrap(random));
        registerConsequence(new CoolChicken());
        registerConsequence(new Well(random));
        registerConsequence(new BreezeAttack());
        registerConsequence(new MiniMe());
    }

    public static LuckyCubes getInstance() {
        return JavaPlugin.getPlugin(LuckyCubes.class);
    }

    // Listener
    @EventHandler
    public void breakCube(BlockBreakEvent e) {
        if (e.getBlock().getType() != Material.GOLD_BLOCK) return;
        Block b = e.getBlock();

        if (hasLuckyCubeEntity(b) != null) {
            e.setDropItems(false);
            e.setExpToDrop(0);

            breakLuckyCube(b, e.getPlayer(), ConsequenceContext.TriggerReason.BLOCK);
        }
    }

    @EventHandler
    public void placeCube(BlockPlaceEvent e) {
        if (e.getBlock().getType() != Material.GOLD_BLOCK) return;

        placeLuckyCube(e.getBlock());
    }

    @EventHandler
    public void powerCube(BlockRedstoneEvent e) {
        breakLuckyCube(e.getBlock(), null, ConsequenceContext.TriggerReason.REDSTONE);
    }

    @EventHandler
    public void explodeCube(BlockExplodeEvent e) {
        Block b = e.getBlock();
        if (b.getType() == Material.GOLD_BLOCK && hasLuckyCubeEntity(b) != null) breakLuckyCube(b, null, ConsequenceContext.TriggerReason.BLOCK);
    }

    @EventHandler
    public void moveCube(BlockPistonExtendEvent e) {
        e.getBlocks().stream().filter(it -> it.getType() == Material.GOLD_BLOCK && hasLuckyCubeEntity(it) != null).forEach(it -> breakLuckyCube(it, null, ConsequenceContext.TriggerReason.BLOCK));
    }

    // API
    public void placeLuckyCube(Block b) {
        if (b.getType() != Material.GOLD_BLOCK) b.setType(Material.GOLD_BLOCK);
        Location loc = b.getLocation().toCenterLocation();

        loc.getWorld().spawn(loc, ItemDisplay.class, d -> {
            d.setItemStack(getOverlay());
            d.setBrightness(new Display.Brightness(15, 0));

            d.getPersistentDataContainer().set(KEY, PersistentDataType.BOOLEAN, true);
        });
    }

    public ItemDisplay hasLuckyCubeEntity(Block b) {
        return b.getLocation().toCenterLocation().getNearbyEntitiesByType(ItemDisplay.class, 0.2).stream().filter(ent -> ent.getPersistentDataContainer().has(KEY)).findFirst().orElse(null);
    }

    public void breakLuckyCube(@NotNull Block b, @Nullable Player p, @NotNull ConsequenceContext.TriggerReason reason) {
        ItemDisplay display = hasLuckyCubeEntity(b);
        if (b.getType() != Material.GOLD_BLOCK || display == null) return;
        display.remove();

        Location loc = b.getLocation().toCenterLocation();
        Bukkit.getRegionScheduler().execute(this, loc, () -> getRandomConsequence().effect(new ConsequenceContext(loc, b, p, reason)));
    }

    public void registerConsequence(Consequence c) {
        consequences.put(c.id(), c);
        if (c instanceof Listener cListener) getServer().getPluginManager().registerEvents(cListener, this);
    }

    public List<Consequence> getConsequences() {
        return consequences.values().stream().toList();
    }

    public List<Consequence> getConsequencesByType(Consequence.Type type) {
        return getConsequences().stream().filter(c -> c.type() == type).toList();
    }

    public Consequence getRandomConsequence(List<Consequence> pool) {
        double totalWeight = pool.stream().mapToDouble(Consequence::weight).sum();
        double r = random.nextDouble() * totalWeight;
        double cumulative = 0.0;

        for (Consequence c : pool) {
            cumulative += c.weight();
            if (r <= cumulative) return c;
        }

        return pool.get(random.nextInt(pool.size()));
    }

    public Consequence getRandomConsequence() {
        return getRandomConsequence(getConsequences());
    }

    public static double getLuckFactor(LivingEntity entity) {
        double luckFactor = 0.0;

        AttributeInstance inst = entity.getAttribute(Attribute.LUCK);
        if (inst != null) luckFactor += inst.getValue();

        if (entity.hasPotionEffect(PotionEffectType.LUCK)) luckFactor += 0.1 * (entity.getPotionEffect(PotionEffectType.LUCK).getAmplifier() + 1);
        if (entity.hasPotionEffect(PotionEffectType.UNLUCK)) luckFactor -= 0.1 * (entity.getPotionEffect(PotionEffectType.UNLUCK).getAmplifier() + 1);

        return Math.clamp(luckFactor, -1, 1);
    }

    public Consequence getRandomConsequenceByLuck(double luckFactor) {
        // Consequence types & weights
        Consequence.Type[] types = {Consequence.Type.LUCKY, Consequence.Type.NEUTRAL, Consequence.Type.UNLUCKY};
        double[] baseWeights = {.3, .34, .3};

        double[] adjustedWeights = {Math.max(0.1, baseWeights[0] + (luckFactor * 0.2)), baseWeights[1], Math.max(0.1, baseWeights[2] - (luckFactor * 0.2))};

        // Normalize
        for (int i = 0; i < adjustedWeights.length; i++) adjustedWeights[i] /= Arrays.stream(adjustedWeights).sum();

        // Weighted random selection
        double roll = random.nextDouble();
        double cumulative = 0;

        for (int i = 0; i < types.length; i++) {
            cumulative += adjustedWeights[i];
            if (roll < cumulative) {
                List<Consequence> pool = getConsequencesByType(types[i]);
                return pool.isEmpty() ? getRandomConsequence() : getRandomConsequence(pool);
            }
        }

        return getRandomConsequence(); // fallback
    }

    public ItemStack getOverlay() {
        ItemStack item = ItemStack.of(Material.PAPER);
        ItemMeta meta = item.getItemMeta();

        meta.setItemModel(NamespacedKey.fromString("luckycube:simple"));

        item.setItemMeta(meta);
        return item;
    }

}
