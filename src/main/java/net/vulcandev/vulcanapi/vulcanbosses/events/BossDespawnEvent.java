package net.vulcandev.vulcanapi.vulcanbosses.events;

import lombok.Getter;
import net.vulcandev.vulcanapi.vulcanbosses.ActiveBoss;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

/** Fired when a boss leaves the world without being killed. No rewards are given. Not cancellable. */
@Getter
public class BossDespawnEvent extends Event {
    private static final HandlerList handlers = new HandlerList();

    private final ActiveBoss boss;
    private final Reason reason;

    @ApiStatus.Internal
    public BossDespawnEvent(@NotNull ActiveBoss boss, @NotNull Reason reason) {
        this.boss = boss;
        this.reason = reason;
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

    public enum Reason {
        /** No player came near it for its {@code despawnTime}. */
        INACTIVE,
        /** Removed with {@code /vulcanbosses removeboss}. */
        COMMAND,
        /** Removed with {@code /vulcanbosses clear}. */
        CLEAR,
        /** The server or plugin is shutting down. */
        SHUTDOWN,
        /**
         * The entity left the world without dying: removed by another plugin or command (entity
         * clearers, {@code /kill} with a plugin, mob limiters), or a spawn that failed to start.
         */
        REMOVED
    }
}
