package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.util.Vector;

import java.util.Random;

public class XPlosion implements Consequence {
    private final Random random;

    public XPlosion(Random random) {
        this.random = random;
    }

    @Override
    public String id() {
        return "EXPExplosion";
    }

    @Override
    public Type type() {
        return Type.LUCKY;
    }

    @Override
    public void effect(ConsequenceContext context) {
        if (context.player() != null) context.player().showTitle(Title.title(Component.empty(), Component.text("ᴋɴᴏᴡʟᴇᴅɢᴇ ᴇxᴘʟᴏsɪᴏɴ").color(NamedTextColor.GREEN)));
        context.world().playSound(context.location(), Sound.ENTITY_PLAYER_LEVELUP, 1, .5f);

        for (int i = 0; i < 30; i++) {
            Location xpLoc = context.location().clone().add((random.nextDouble() - 0.5) * 3, 1, (random.nextDouble() - 0.5) * 3);

            context.world().spawn(xpLoc, ExperienceOrb.class, orb -> {
                orb.setExperience((int) (5 + random.nextDouble() * 10));

                Vector vel = orb.getVelocity();
                vel.setX(random.nextDouble(-0.5, 0.5));
                vel.setY(random.nextDouble(-0.5, 0.5));
                vel.setZ(random.nextDouble(-0.5, 0.5));

                orb.setVelocity(vel);
            });
        }
    }
}
