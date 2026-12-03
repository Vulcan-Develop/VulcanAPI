package net.vulcandev.vulcanapi.factions.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.ApiStatus;

public final class FactionsGraceChangeEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();
    private final boolean grace;
    private final long graceEndMillis;

    @ApiStatus.Internal
    public FactionsGraceChangeEvent(boolean grace, long graceEndMillis) {
        this.grace = grace;
        this.graceEndMillis = graceEndMillis;
    }

    public boolean isGrace() {
        return grace;
    }

    public long getGraceEndMillis() {
        return graceEndMillis;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}