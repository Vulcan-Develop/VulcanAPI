package net.vulcandev.vulcanapi.factions.event;

import net.vulcandev.vulcanapi.factions.FactionBox;
import net.vulcandev.vulcanapi.factions.FactionChunk;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;

import java.util.Set;

public final class FactionBaseBoxChangeEvent extends Event {
    public enum Cause {
        BASE_REGION_SET,
        STAFF_DETECTED,
        STAFF_MANUAL,
        STAFF_CLEARED,
        UNCLAIM_ALL,
        API
    }

    private static final HandlerList HANDLERS = new HandlerList();
    private final String factionId;
    private final FactionBox box;
    private final Set<FactionChunk> chunks;
    private final Cause cause;

    @ApiStatus.Internal
    public FactionBaseBoxChangeEvent(String factionId, FactionBox box, Set<FactionChunk> chunks, Cause cause) {
        this.factionId = factionId;
        this.box = box;
        this.chunks = chunks;
        this.cause = cause;
    }

    public String getFactionId() {
        return factionId;
    }

    public FactionBox getBox() {
        return box;
    }

    public Set<FactionChunk> getChunks() {
        return chunks;
    }

    public Cause getCause() {
        return cause;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}