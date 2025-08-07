package me.lukiiy.luckyCubes;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import io.papermc.paper.command.brigadier.argument.CustomArgumentType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.concurrent.CompletableFuture;

public class Cmd {
    public static LiteralCommandNode<CommandSourceStack> register() {
        var main = Commands.literal("luckycubes").requires(it -> it.getSender().hasPermission("luckycubes.cmd"));

        // Reload
        main.then(Commands.literal("reload")
                .executes(it -> {
                    LuckyCubes.getInstance().reloadConfig();
                    it.getSource().getSender().sendMessage(Component.text("LuckyCubes Reload complete!").color(NamedTextColor.GREEN));
                    return Command.SINGLE_SUCCESS;
                })
        );

        // List effects
        main.then(Commands.literal("list")
                .executes(it -> {
                    CommandSender sender = it.getSource().getSender();

                    sender.sendMessage(Component.text("Registered Consequences:").color(NamedTextColor.YELLOW));
                    LuckyCubes.getInstance().getConsequences().forEach(c -> sender.sendMessage(Component.text("- " + c.id() + " [" + c.type().name().toLowerCase() + "]").clickEvent(ClickEvent.suggestCommand("/luckycubes trigger " + c.id()))));
                    return Command.SINGLE_SUCCESS;
                })
        );

        // Trigger effect
        main.then(Commands.literal("trigger")
                .then(Commands.argument("consequence", new ConsequenceArgument())
                        .executes(it -> {
                            CommandSender sender = it.getSource().getSender();
                            if (!(sender instanceof Player p)) throw new SimpleCommandExceptionType(MessageComponentSerializer.message().serialize(Component.text("Only in-game players can use this command.").color(NamedTextColor.RED))).create();

                            Consequence consequence = it.getArgument("consequence", Consequence.class);

                            Location loc = p.getLocation().toCenterLocation();
                            consequence.effect(new ConsequenceContext(loc, loc.getBlock(), p, ConsequenceContext.TriggerReason.COMMAND));
                            return Command.SINGLE_SUCCESS;
                        })
                )
        );

        return main.build();
    }

    public static class ConsequenceArgument implements CustomArgumentType.Converted<Consequence, String> {
        @Override
        public Consequence convert(String nativeType) throws CommandSyntaxException {
            return LuckyCubes.getInstance().getConsequences().stream()
                    .filter(c -> c.id().equalsIgnoreCase(nativeType))
                    .findFirst()
                    .orElseThrow(() -> new SimpleCommandExceptionType(MessageComponentSerializer.message().serialize(Component.text("Consequence not found").color(NamedTextColor.RED))).create());
        }

        @Override
        public ArgumentType<String> getNativeType() {
            return StringArgumentType.string();
        }

        @Override
        public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
            String input = builder.getRemaining().toLowerCase();

            LuckyCubes.getInstance().getConsequences().forEach(consequence -> {
                String id = consequence.id();

                if (id.toLowerCase().startsWith(input)) {
                    Component tooltip = Component.text("Type: " + consequence.type().name().toUpperCase()).color(NamedTextColor.GOLD);
                    builder.suggest(id, MessageComponentSerializer.message().serialize(tooltip));
                }
            });

            return builder.buildFuture();
        }
    }

}
