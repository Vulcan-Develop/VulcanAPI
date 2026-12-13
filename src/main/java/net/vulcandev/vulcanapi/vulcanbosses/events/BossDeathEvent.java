package net.vulcandev.vulcanapi.vulcanbosses.events;

import lombok.Getter;
import net.vulcandev.vulcanapi.vulcanbosses.ActiveBoss;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Fired when a boss is killed, before its death announcement and rewards. Not cancellable. The
 * damage ranking is in {@link ActiveBoss#getTopDamagers()}, highest first.
 */
@Getter
public class BossDeathEvent extends Event {
    private static final HandlerList handlers = new HandlerList();

    /** The boss at the moment it died (health 0). */
    private final ActiveBoss boss;
    /** The player who landed the killing blow, or null. */
    @Nullable
    private final Player killer;

    @ApiStatus.Internal
    public BossDeathEvent(@NotNull ActiveBoss boss, @Nullable Player killer) {
        this.boss = boss;
        this.killer = killer;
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
