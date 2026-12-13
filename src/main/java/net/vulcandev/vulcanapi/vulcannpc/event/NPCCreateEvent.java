package net.vulcandev.vulcanapi.vulcannpc.event;

import net.vulcandev.vulcanapi.vulcannpc.NPCData;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Fired after an NPC is created and spawned.
 */
public class NPCCreateEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player; // nullable for headless creation
    private final NPCData npc;

    public NPCCreateEvent(Player player, NPCData npc) {
        this.player = player;
        this.npc = npc;
    }

    /** The player who created the NPC, or {@code null} for headless API creation. */
    public Player getPlayer() { return player; }
    public NPCData getNPC() { return npc; }

    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
