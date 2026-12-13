package net.vulcandev.vulcanapi.vulcanconquest.event;

import lombok.Getter;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** Fired when a conquest game starts. */
@Getter
public class ConquestStartEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final long startTime;
    private final int timeLimit;
    private final int maxPoints;

    public ConquestStartEvent(long startTime, int timeLimit, int maxPoints) {
        this.startTime = startTime;
        this.timeLimit = timeLimit;
        this.maxPoints = maxPoints;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
