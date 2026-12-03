package net.vulcandev.vulcanapi.factions.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;

public final class FactionDisbandedEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final String factionId;
    private final String tag;

    @ApiStatus.Internal
    public FactionDisbandedEvent(String factionId, String tag) {
        this.factionId = factionId;
        this.tag = tag;
    }

    public String getFactionId() {
        return factionId;
    }

    public String getTag() {
        return tag;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}