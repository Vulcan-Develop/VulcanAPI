package net.vulcandev.vulcanapi.factions;

import org.bukkit.command.CommandSender;

import java.util.Collections;
import java.util.List;

public interface FactionSubCommand {
    String getName();

    default List<String> getAliases() {
        return Collections.emptyList();
    }

    default String getDescription() {
        return "";
    }

    default String getPermission() {
        return null;
    }

    default boolean isPlayerOnly() {
        return false;
    }

    void execute(CommandSender sender, List<String> args);
}
