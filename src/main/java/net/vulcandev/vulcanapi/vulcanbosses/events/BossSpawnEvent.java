package net.vulcandev.vulcanapi.vulcanbosses.events;

import lombok.Getter;
import net.vulcandev.vulcanapi.vulcanbosses.ActiveBoss;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** Fired after a boss has fully entered the world and its spawn has been announced. */
@Getter
public class BossSpawnEvent extends Event {
    private static final HandlerList handlers = new HandlerList();

    /** The boss as it spawned. */
    private final ActiveBoss boss;
    /** Who summoned it (a player using a spawn item, a command sender), or null for the console or an API call. */
    @Nullable
    private final CommandSender spawner;

    @ApiStatus.Internal
    public BossSpawnEvent(@NotNull ActiveBoss boss, @Nullable CommandSender spawner) {
        this.boss = boss;
        this.spawner = spawner;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    @NotNull
    public static HandlerList getHandlerList() {
        return handlers;
    }
}
