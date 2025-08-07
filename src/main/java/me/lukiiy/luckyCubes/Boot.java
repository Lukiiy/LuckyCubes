package me.lukiiy.luckyCubes;

import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;

public class Boot implements PluginBootstrap {
    @Override
    public void bootstrap(BootstrapContext context) {
        LifecycleEventManager<BootstrapContext> manager = context.getLifecycleManager();

        manager.registerEventHandler(LifecycleEvents.COMMANDS, it -> it.registrar().register(Cmd.register(), "LuckyCubes main command"));
//        manager.registerEventHandler(LifecycleEvents.DATAPACK_DISCOVERY, it -> {
//            try {
//                it.registrar().discoverPack(Objects.requireNonNull(LuckyCubes.class.getResource("/pack")).toURI(), "LuckyCubes");
//            } catch (URISyntaxException | IOException e) {
//                e.printStackTrace();
//            }
//        });
    }
}
