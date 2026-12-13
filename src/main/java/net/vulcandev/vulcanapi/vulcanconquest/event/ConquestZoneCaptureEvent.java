package net.vulcandev.vulcanapi.vulcanconquest.event;

import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Fired when a conquest zone's controlling faction changes. Either faction id may be null:
 * a null previous controller means the zone was uncontested before, a null new controller
 * means it became contested/neutral.
 */
@Getter
public class ConquestZoneCaptureEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final String zoneName;
    private final String previousFactionId;
    private final String newFactionId;
    private final List<UUID> capturingPlayers;

    public ConquestZoneCaptureEvent(String zoneName, String previousFactionId,
                                     String newFactionId, List<Player> capturingPlayers) {
        this.zoneName = zoneName;
        this.previousFactionId = previousFactionId;
        this.newFactionId = newFactionId;
        List<UUID> ids = new ArrayList<>();
        for (Player player : capturingPlayers) {
            ids.add(player.getUniqueId());
        }
        this.capturingPlayers = Collections.unmodifiableList(ids);
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
