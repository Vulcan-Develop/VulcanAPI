package net.vulcandev.vulcanapi.factions.event;

import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;

import java.util.UUID;

public final class FactionDisbandAttemptEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();
    private final String factionId;
    private final UUID playerId;
    private boolean cancelled;

    @ApiStatus.Internal
    public FactionDisbandAttemptEvent(String factionId, UUID playerId) {
        this.factionId = factionId;
        this.playerId = playerId;
    }

    public String getFactionId() {
        return factionId;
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