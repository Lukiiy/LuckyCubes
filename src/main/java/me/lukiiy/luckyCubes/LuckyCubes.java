package me.lukiiy.luckyCubes;

import io.papermc.paper.datacomponent.DataComponentTypes;
import me.lukiiy.luckyCubes.def.*;
import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Display;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Transformation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public final class LuckyCubes extends JavaPlugin implements Listener {
    private final Map<String, Consequence> consequences = new HashMap<>();
    public static NamespacedKey KEY;
    private Random random;

    private Material base;
    private ItemStack luckyBlockOverlay;

    @Override
    public void onEnable() {
        setupConfig();
        random = ThreadLocalRandom.current();
        KEY = new NamespacedKey(this, "cube");
        reloadItems();
        registerRecipes();

        getServer().getPluginManager().registerEvents(new Listen(), this);

        // Provided
        registerConsequence(new Anvils(random));
        registerConsequence(new ArrowShower(random));
        registerConsequence(new AwMan());
        registerConsequence(new BatsNWitches(random));
        registerConsequence(new GiantEncounter());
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
        registerConsequence(new WaterClutch());
        registerConsequence(new FlyingMinecart());
        registerConsequence(new SilverfishAttack(random));
        registerConsequence(new SheePinata(random));
        registerConsequence(new RandTeleport(random));
        registerConsequence(new RandJockey(random));
        registerConsequence(new RainbowSpiral());
        registerConsequence(new QuickBullets(random));
        registerConsequence(new PortalMaking());
        registerConsequence(new InstaFarm(random));
        registerConsequence(new FloatBoat(random));
        registerConsequence(new EnderChest());
        registerConsequence(new EggFountain(random));
        registerConsequence(new CoolParticle(random));
        registerConsequence(new CobLava());
        registerConsequence(new ChickenStack());
        registerConsequence(new PointedDripTrap(random));
        registerConsequence(new LavaTrap(random));
        registerConsequence(new Improper(random));
        registerConsequence(new CloseupWitch(random));
    }

    public void setupConfig() {
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();
    }

    public void reloadItems() {
        String baseMaterial = getConfig().getString("baseMaterial", "minecraft:gold_block");
        base = Optional.ofNullable(NamespacedKey.fromString(baseMaterial.contains(":") ? baseMaterial : "minecraft:" + baseMaterial))
                .map(Registry.MATERIAL::get)
                .or(() -> Optional.ofNullable(Material.matchMaterial(baseMaterial)))
                .filter(Material::isBlock)
                .orElse(null);

        luckyBlockOverlay = ItemStack.of(Material.PAPER);

        NamespacedKey overlayKey = NamespacedKey.fromString(getConfig().getString("overlay", ""));
        if (overlayKey != null) luckyBlockOverlay.setData(DataComponentTypes.ITEM_MODEL, overlayKey);
    }

    public ItemStack getCube() {
        ItemStack luckycube = ItemStack.of(base);

        luckycube.setData(DataComponentTypes.ITEM_NAME, Component.text("Lucky Cube"));
        luckycube.setData(DataComponentTypes.RARITY, ItemRarity.EPIC);
        luckycube.editPersistentDataContainer(d -> d.set(KEY, PersistentDataType.BOOLEAN, true));

        return luckycube;
    }

    private void registerRecipes() {
        registerShapedRecipe(getCube(), "luckycube");
    }

    private void registerShapedRecipe(ItemStack item, String recipeId) {
        ConfigurationSection section = getConfig().getConfigurationSection("recipes");
        if (section == null) return;

        List<String> items = section.getStringList(recipeId);
        if (items.size() != 9) return;

        Material[] materials = new Material[9];
        for (int i = 0; i < 9; i++) {
            String name = items.get(i).toUpperCase();
            Material mat = Material.getMaterial(name);

            if (mat == null) return;
            materials[i] = mat;
        }

        NamespacedKey key = new NamespacedKey(this, recipeId);
        ShapedRecipe recipe = new ShapedRecipe(key, item);

        recipe.shape("ABC", "DEF", "GHI");
        recipe.setIngredient('A', materials[0]);
        recipe.setIngredient('B', materials[1]);
        recipe.setIngredient('C', materials[2]);
        recipe.setIngredient('D', materials[3]);
        recipe.setIngredient('E', materials[4]);
        recipe.setIngredient('F', materials[5]);
        recipe.setIngredient('G', materials[6]);
        recipe.setIngredient('H', materials[7]);
        recipe.setIngredient('I', materials[8]);

        getServer().removeRecipe(key);
        getServer().addRecipe(recipe);
    }

    public static LuckyCubes getInstance() {
        return JavaPlugin.getPlugin(LuckyCubes.class);
    }

    // API
    public void placeLuckyCube(Block b) {
        b.setType(base);
        Location loc = b.getLocation().toCenterLocation();

        loc.getWorld().spawn(loc, ItemDisplay.class, d -> {
            d.setItemStack(getOverlay());
            d.setBrightness(new Display.Brightness(15, 0));

            if (getConfig().getString("overlay", "").isEmpty()) {
                Transformation transform = d.getTransformation();
                transform.getScale().zero();

                d.setTransformation(transform);
            }

            d.getPersistentDataContainer().set(KEY, PersistentDataType.BOOLEAN, true);
        });
    }

    public ItemDisplay hasLuckyCubeEntity(Block b) {
        return b.getLocation().toCenterLocation().getNearbyEntitiesByType(ItemDisplay.class, 0.2).stream().filter(ent -> ent.getPersistentDataContainer().has(KEY)).findFirst().orElse(null);
    }

    public boolean isLuckyCube(Block b) {
        return b.getType() == base && hasLuckyCubeEntity(b) != null;
    }

    public void breakLuckyCube(@NotNull Block b, @Nullable Player p, @NotNull ConsequenceContext.TriggerReason reason) {
        ItemDisplay display = hasLuckyCubeEntity(b);
        if (b.getType() != base || display == null) return;
        display.remove();

        Location loc = b.getLocation().toCenterLocation();
        Bukkit.getRegionScheduler().execute(this, loc, () -> getRandomConsequence().effect(new ConsequenceContext(loc, b, p, reason)));
        b.breakNaturally(ItemStack.empty(), true, false);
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

    public Material getBase() {
        return base;
    }

    public ItemStack getOverlay() {
        return luckyBlockOverlay;
    }
}
