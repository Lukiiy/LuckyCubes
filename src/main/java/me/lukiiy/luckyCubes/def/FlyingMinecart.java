package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import me.lukiiy.luckyCubes.LuckyCubes;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.persistence.PersistentDataType;

public class FlyingMinecart implements Consequence, Listener {
    private final NamespacedKey key;

    public FlyingMinecart() {
        this.key = new NamespacedKey(LuckyCubes.getInstance(), id());
    }

    @Override
    public String id() {
        return "spinningMinecart";
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() == null) return;

        Player player = context.player();
        Location loc = context.location();

        Bat controller = context.world().spawn(loc, Bat.class, bat -> {
            bat.setInvisible(true);
            bat.setSilent(true);
            bat.setPersistent(false);
            bat.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);
        });

        Minecart cart = context.world().spawn(loc, Minecart.class, c -> {
            c.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);
            controller.addPassenger(c);
        });

        controller.getScheduler().runAtFixedRate(LuckyCubes.getInstance(), task -> {
            if (!controller.isValid() || !cart.isValid()) {
                controller.remove();
                cart.remove();
                task.cancel();
                return;
            }

            controller.teleport(controller.getLocation().setDirection(controller.getLocation().getDirection().rotateAroundY(Math.toRadians(10))));
        }, controller::remove, 1L, 1L);

        controller.getScheduler().runDelayed(LuckyCubes.getInstance(), (task) -> {
            if (cart.isValid()) cart.addPassenger(player);
        }, null, 10L);
    }

    @EventHandler
    public void cartGone(VehicleDestroyEvent e) {
        if (!(e.getVehicle() instanceof Minecart cart)) return;
        if (!cart.getPersistentDataContainer().has(key)) return;

        Entity controller = cart.getVehicle();
        if (controller != null && controller.getPersistentDataContainer().has(key)) controller.remove();
    }
}