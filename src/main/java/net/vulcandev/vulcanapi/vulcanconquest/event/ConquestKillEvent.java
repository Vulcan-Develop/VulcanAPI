package net.vulcandev.vulcanapi.vulcanconquest.event;

import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/** Fired when a player dies while a conquest game is active. A null killer means no attacker. */
@Getter
public class ConquestKillEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final Player victim;
    private final Player killer;

    public ConquestKillEvent(Player victim, Player killer) {
        this.victim = victim;
        this.killer = killer;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
