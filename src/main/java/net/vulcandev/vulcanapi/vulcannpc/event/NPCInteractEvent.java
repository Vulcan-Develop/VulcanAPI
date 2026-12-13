package net.vulcandev.vulcanapi.vulcannpc.event;

import net.vulcandev.vulcanapi.vulcannpc.NPCData;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Fired when a player clicks an NPC.
 * Cancelling this event prevents the NPC's commands from executing.
 */
public class NPCInteractEvent extends Event implements Cancellable {

    /** Which mouse button produced the interaction. */
    public enum ClickType { LEFT, RIGHT }

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final NPCData npc;
    private final ClickType clickType;
    private boolean cancelled;

    /**
     * @deprecated use {@link #NPCInteractEvent(Player, NPCData, ClickType)}.
     *             Retained for binary compatibility; assumes {@link ClickType#RIGHT}.
     */
    @Deprecated
    public NPCInteractEvent(Player player, NPCData npc) {
        this(player, npc, ClickType.RIGHT);
    }

    public NPCInteractEvent(Player player, NPCData npc, ClickType clickType) {
        this.player = player;
        this.npc = npc;
        this.clickType = clickType;
    }

    public Player getPlayer() { return player; }
    public NPCData getNPC() { return npc; }
    public ClickType getClickType() { return clickType; }

    @Override public boolean isCancelled() { return cancelled; }
    @Override public void setCancelled(boolean cancel) { this.cancelled = cancel; }

    @Override public HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
