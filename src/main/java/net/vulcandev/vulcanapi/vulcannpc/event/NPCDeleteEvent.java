package net.vulcandev.vulcanapi.vulcannpc.event;

import net.vulcandev.vulcanapi.vulcannpc.NPCData;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Fired before an NPC is deleted.
 * Cancelling this event prevents the deletion.
 */
public class NPCDeleteEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final NPCData npc;
    private boolean cancelled;

    public NPCDeleteEvent(NPCData npc) {
        this.npc = npc;
    }

    public NPCData getNPC() { return npc; }

    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancel) { this.cancelled = cancel; }

    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
