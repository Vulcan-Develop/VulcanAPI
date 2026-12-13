package net.vulcandev.vulcanapi.vulcannpc;

import org.bukkit.Location;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/** A read-only view of one NPC. Change it through {@link VulcanNPCAPI}. */
public interface NPCData {

    UUID getUuid();

    String getName();

    /** A copy of the NPC's location (world, x, y, z, yaw, pitch). */
    Location getLocation();

    String getSkinUsername();

    float getBodyYaw();

    boolean isHeadTracking();

    boolean isHologramEnabled();

    String getHologramText();

    boolean isNameHidden();

    /** A copy of the commands that run when a player clicks the NPC, in order. */
    List<NPCCommand> getCommands();

    /** The metadata value stored under the key, or null. */
    String getMetadata(String key);

    /** A read-only copy of all metadata. Never null. */
    Map<String, String> getMetadataMap();

    /** The entity id players see for this NPC (packet-only; there is no Bukkit entity). */
    int getEntityId();
}
