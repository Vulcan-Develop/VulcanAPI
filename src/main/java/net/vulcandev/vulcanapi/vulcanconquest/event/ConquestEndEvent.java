package net.vulcandev.vulcanapi.vulcanconquest.event;

import lombok.Getter;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/** Fired when a conquest game ends. A null winning faction id means no faction won. */
@Getter
public class ConquestEndEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final String winningFactionId;
    private final String winningFactionTag;
    private final int winningPoints;
    private final int timeElapsed;
    private final boolean withRewards;
    private final Map<String, Integer> factionLeaderboard;

    public ConquestEndEvent(String winningFactionId, String winningFactionTag,
                             int winningPoints, int timeElapsed, boolean withRewards,
                             Map<String, Integer> factionLeaderboard) {
        this.winningFactionId = winningFactionId;
        this.winningFactionTag = winningFactionTag;
        this.winningPoints = winningPoints;
        this.timeElapsed = timeElapsed;
        this.withRewards = withRewards;
        List<Map.Entry<String, Integer>> standings = new ArrayList<>(factionLeaderboard.entrySet());
        standings.sort((left, right) -> Integer.compare(right.getValue(), left.getValue()));
        Map<String, Integer> snapshot = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> standing : standings) snapshot.put(standing.getKey(), standing.getValue());
        this.factionLeaderboard = Collections.unmodifiableMap(snapshot);
    }

    public boolean hasWinner() {
        return winningFactionId != null;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
