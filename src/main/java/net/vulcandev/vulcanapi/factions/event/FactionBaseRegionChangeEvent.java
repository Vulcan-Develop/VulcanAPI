package net.vulcandev.vulcanapi.factions.event;

import net.vulcandev.vulcanapi.factions.FactionChunk;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;

import java.util.UUID;

public final class FactionBaseRegionChangeEvent extends Event implements Cancellable {
    public enum Cause {
        COMMAND,
        STAFF_COMMAND,
        CORNER_CLAIM,
        API
    }

    private static final HandlerList HANDLERS = new HandlerList();
    private final String factionId;
    private final FactionChunk center;
    private final int radius;
    private final Cause cause;
    private final UUID playerId;
    private boolean cancelled;

    @ApiStatus.Internal
    public FactionBaseRegionChangeEvent(String factionId, FactionChunk center, int radius, Cause cause, UUID playerId) {
        this.factionId = factionId;
        this.center = center;
        this.radius = radius;
        this.cause = cause;
        this.playerId = playerId;
    }

    public String getFactionId() {
        return factionId;
    }

    public FactionChunk getCenter() {
        return center;
    }

    public int getRadius() {
        return radius;
    }

    public Cause getCause() {
        return cause;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}