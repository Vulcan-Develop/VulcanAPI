package net.vulcandev.vulcanapi.vulcannpc;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

/**
 * Create, find and change VulcanNPC NPCs. Listen to the Bukkit events in
 * {@code net.vulcandev.vulcanapi.vulcannpc.event} for creation, deletion and clicks.
 *
 * <p>VulcanNPC loads through the Vulcan Loader, so look the API up when you need it, not in your
 * {@code onEnable}. While VulcanNPC is not running, {@link #getInstance()} returns an instance whose
 * {@link #isAvailable()} is false: lookups return null or nothing and changes do nothing.
 * Call it from the main thread.
 *
 * <pre>
 * VulcanNPCAPI npcs = VulcanNPCAPI.getInstance();
 * if (npcs.isAvailable()) {
 *     NPCData npc = npcs.createNPC("Guard", location);
 *     npcs.setSkin(npc.getUuid(), "Notch");
 * }
 * </pre>
 */
public interface VulcanNPCAPI {

    /** True while VulcanNPC is running. */
    boolean isAvailable();

    // --- Creation and deletion -----------------------------------------------

    /** Creates an NPC at the player's location and selects it for that player. */
    NPCData createNPC(Player player, String name);

    /** Creates an NPC at the location, with no player involved. */
    NPCData createNPC(String name, Location location);

    /**
     * Deletes an NPC: despawns it for every player, removes its hologram and deletes its file.
     * Fires {@link net.vulcandev.vulcanapi.vulcannpc.event.NPCDeleteEvent}, which can cancel it.
     */
    void deleteNPC(UUID npcUuid);

    // --- Lookup --------------------------------------------------------------

    /** The NPC with this id, or null. */
    NPCData getById(UUID uuid);

    /** The first NPC whose name matches (any case), or null. */
    NPCData getByName(String name);

    /** The NPC shown as this entity (matched by entity id), or null. */
    NPCData getNPC(Entity entity);

    /** True if the entity is a VulcanNPC NPC. */
    boolean isNPC(Entity entity);

    /** Every loaded NPC, read-only. */
    Collection<NPCData> getAllNPCs();

    // --- Changes -------------------------------------------------------------

    /** Fetches the player's skin from Mojang in the background, then applies it and respawns the NPC. */
    void setSkin(UUID npcUuid, String username);

    /** Applies a skin from an already fetched texture value and signature, then respawns the NPC. */
    void setSkin(UUID npcUuid, String value, String signature);

    void setHologramText(UUID npcUuid, String text);

    void setHologramEnabled(UUID npcUuid, boolean enabled);

    void setNameHidden(UUID npcUuid, boolean hidden);

    void setHeadTracking(UUID npcUuid, boolean enabled);

    /** Moves the NPC to the location. */
    void move(UUID npcUuid, Location location);

    /**
     * Adds a command that runs when a player clicks the NPC.
     *
     * @param type {@code "player"} (run as the player) or {@code "console"}
     */
    void addCommand(UUID npcUuid, String command, String type);

    /** Removes the command at the 0-based index. */
    void removeCommand(UUID npcUuid, int index);

    /** Removes every command. */
    void clearCommands(UUID npcUuid);

    // --- Metadata ------------------------------------------------------------

    /**
     * Stores a key and value on the NPC. It is saved with the NPC and never sent to players. Use
     * it to mark NPCs your plugin owns.
     */
    void setMetadata(UUID npcUuid, String key, String value);

    /** The value stored under the key, or null if the NPC or the key is unknown. */
    String getMetadata(UUID npcUuid, String key);

    void removeMetadata(UUID npcUuid, String key);

    // --- Look and orientation ------------------------------------------------

    /** Turns the NPC's body and head toward the location. Not saved; safe to call often. */
    void faceLocation(UUID npcUuid, Location target);

    /**
     * Renames the NPC and respawns it. Names are cut to 16 characters, the 1.8 limit for a
     * profile name; for longer text, hide the name and use the hologram.
     */
    void setName(UUID npcUuid, String name);

    /** Plays the arm swing for every player who can see the NPC. */
    void swingArm(UUID npcUuid);

    // --- Who sees it ---------------------------------------------------------

    void spawnForPlayer(UUID npcUuid, Player player);

    void despawnForPlayer(UUID npcUuid, Player player);

    /** Despawns and respawns the NPC for every online player. */
    void respawn(UUID npcUuid);

    // --- Access ----------------------------------------------------------------

    /** The API. Never null: while VulcanNPC is not running, {@link #isAvailable()} is false. */
    static VulcanNPCAPI getInstance() {
        return VulcanNPCAPIInstance.getInstance();
    }

    /** True while VulcanNPC is running. Same as {@code getInstance().isAvailable()}. */
    static boolean isPresent() {
        return getInstance().isAvailable();
    }

    /** Set by VulcanNPC when it enables and cleared when it disables. */
    @ApiStatus.Internal
    final class VulcanNPCAPIInstance {
        private static volatile VulcanNPCAPI instance = new Empty();

        private VulcanNPCAPIInstance() {
        }

        public static VulcanNPCAPI getInstance() {
            return instance;
        }

        public static void setInstance(VulcanNPCAPI value) {
            instance = value == null ? new Empty() : value;
        }
    }

    /** The answer while VulcanNPC is not running. */
    @ApiStatus.Internal
    final class Empty implements VulcanNPCAPI {
        @Override public boolean isAvailable() { return false; }
        @Override public NPCData createNPC(Player player, String name) { return null; }
        @Override public NPCData createNPC(String name, Location location) { return null; }
        @Override public void deleteNPC(UUID npcUuid) { }
        @Override public NPCData getById(UUID uuid) { return null; }
        @Override public NPCData getByName(String name) { return null; }
        @Override public NPCData getNPC(Entity entity) { return null; }
        @Override public boolean isNPC(Entity entity) { return false; }
        @Override public Collection<NPCData> getAllNPCs() { return Collections.emptyList(); }
        @Override public void setSkin(UUID npcUuid, String username) { }
        @Override public void setSkin(UUID npcUuid, String value, String signature) { }
        @Override public void setHologramText(UUID npcUuid, String text) { }
        @Override public void setHologramEnabled(UUID npcUuid, boolean enabled) { }
        @Override public void setNameHidden(UUID npcUuid, boolean hidden) { }
        @Override public void setHeadTracking(UUID npcUuid, boolean enabled) { }
        @Override public void move(UUID npcUuid, Location location) { }
        @Override public void addCommand(UUID npcUuid, String command, String type) { }
        @Override public void removeCommand(UUID npcUuid, int index) { }
        @Override public void clearCommands(UUID npcUuid) { }
        @Override public void setMetadata(UUID npcUuid, String key, String value) { }
        @Override public String getMetadata(UUID npcUuid, String key) { return null; }
        @Override public void removeMetadata(UUID npcUuid, String key) { }
        @Override public void faceLocation(UUID npcUuid, Location target) { }
        @Override public void setName(UUID npcUuid, String name) { }
        @Override public void swingArm(UUID npcUuid) { }
        @Override public void spawnForPlayer(UUID npcUuid, Player player) { }
        @Override public void despawnForPlayer(UUID npcUuid, Player player) { }
        @Override public void respawn(UUID npcUuid) { }
    }
}
