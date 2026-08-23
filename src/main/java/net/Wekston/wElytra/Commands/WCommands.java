package net.Wekston.wElytra.Commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.Wekston.wElytra.WElytra;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static net.Wekston.wElytra.WElytra.*;

public class WCommands implements BasicCommand {
    WElytra plugin;

    public WCommands(WElytra plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(@NonNull CommandSourceStack commandSourceStack, String[] strings) {
        String send_message;
        if (strings.length == 0) {
            send_message = SEND_HELP.replace('&', '§');
            commandSourceStack.getSender().sendMessage(send_message);
            return;
        }
        String subCommand = strings[0].toLowerCase();
        switch (subCommand) {
            case "reload":
                if (commandSourceStack.getSender().hasPermission("welytra.reload")) {
                    plugin.reloadConfigFile();
                    send_message = SEND_RELOAD.replace('&', '§');
                    commandSourceStack.getSender().sendMessage(send_message);
                } else {
                    send_message = NO_PERMISSION.replace('&', '§');
                    commandSourceStack.getSender().sendMessage(send_message);
                }
                break;
            case "worlds":
                if (commandSourceStack.getSender().hasPermission("welytra.worlds")) {
                    List<World> allWorld = Bukkit.getWorlds();
                    String allWorlds = allWorld.stream().map(World::getName).collect(Collectors.joining(", "));
                    send_message = SEND_WORLDS.replace('&', '§');
                    commandSourceStack.getSender().sendMessage(send_message + allWorlds);
                } else {
                    send_message = NO_PERMISSION.replace('&', '§');
                    commandSourceStack.getSender().sendMessage(send_message);
                }
                break;
            case "set":
                if (commandSourceStack.getSender().hasPermission("welytra.set")) {
                    if (strings.length < 2) {
                        send_message = SEND_HELP.replace('&', '§');
                        commandSourceStack.getSender().sendMessage(send_message);
                        break;
                    }
                    String subSetCommand = strings[1].toLowerCase();
                    switch (subSetCommand) {
                        case "firework":
                            if (strings.length < 3) {
                                send_message = SEND_HELP.replace('&', '§');
                                commandSourceStack.getSender().sendMessage(send_message);
                                break;
                            }
                            String subFirework = strings[2].toLowerCase();
                            switch (subFirework) {
                                case "off":
                                    ENABLED_FIREWORK = false;
                                    plugin.getConfig().set("enabled_firework", false);
                                    send_message = SEND_FIREWORK_OFF.replace('&', '§');
                                    commandSourceStack.getSender().sendMessage(send_message);
                                    break;
                                case "on":
                                    ENABLED_FIREWORK = true;
                                    plugin.getConfig().set("enabled_firework", true);
                                    send_message = SEND_FIREWORK_ON.replace('&', '§');
                                    commandSourceStack.getSender().sendMessage(send_message);
                                    break;
                            }
                            break;
                        case "elytra":
                            if (strings.length < 3) {
                                send_message = SEND_HELP.replace('&', '§');
                                commandSourceStack.getSender().sendMessage(send_message);
                                break;
                            }
                            String subElytra = strings[2].toLowerCase();
                            switch (subElytra) {
                                case "off":
                                    ENABLED_ELYTRA = false;
                                    plugin.getConfig().set("enabled_elytra", false);
                                    send_message = SEND_ELYTRA_OFF.replace('&', '§');
                                    commandSourceStack.getSender().sendMessage(send_message);
                                    break;
                                case "on":
                                    ENABLED_ELYTRA = true;
                                    plugin.getConfig().set("enabled_elytra", true);
                                    send_message = SEND_ELYTRA_ON.replace('&', '§');
                                    commandSourceStack.getSender().sendMessage(send_message);
                                    break;
                            }
                    }
                } else {
                    send_message = NO_PERMISSION.replace('&', '§');
                    commandSourceStack.getSender().sendMessage(send_message);
                }
        }
    }

    @Override
    public @NonNull Collection<String> suggest(@NonNull CommandSourceStack stack, String @NonNull [] args) {
        if (args.length == 0) {
            return Arrays.asList("reload", "set", "worlds");
        }
        if (args.length == 1) {
            String currentArg = args[0].toLowerCase();
            if (currentArg.isEmpty()) {
                return Arrays.asList("reload", "set", "worlds");
            }
            return Stream.of("reload", "set", "worlds").filter(s -> s.startsWith(currentArg)).collect(Collectors.toList());
        }
        if (args.length == 2) {
            String subCommand = args[0].toLowerCase();
            String currentArg = args[1].toLowerCase();
            if (subCommand.equals("set")) {
                if (currentArg.isEmpty()) {
                    return Arrays.asList("firework", "elytra");
                }
                return Stream.of("firework", "elytra").filter(s -> s.startsWith(currentArg)).collect(Collectors.toList());

            }
        }
        if (args.length == 3) {
            String subCommand1 = args[0].toLowerCase();
            String subCommand = args[1].toLowerCase();
            String currentArg = args[2].toLowerCase();
            if (subCommand1.equals("set") && subCommand.equals("firework")) {
                if (currentArg.isEmpty()) {
                    return Arrays.asList("on", "off");
                }
                return Stream.of("on", "off").filter(s -> s.startsWith(currentArg)).collect(Collectors.toList());
            }
            if (subCommand1.equals("set") && subCommand.equals("elytra")) {
                if (currentArg.isEmpty()) {
                    return Arrays.asList("on", "off");
                }
                return Stream.of("on", "off").filter(s -> s.startsWith(currentArg)).collect(Collectors.toList());
            }
        }
        return Collections.emptyList();
    }
    @Override
    public @Nullable String permission() {
        return "welytra.commands";
    }

}