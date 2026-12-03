package net.vulcandev.vulcanapi.factions;

import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface FactionsAPI {
    boolean isAvailable();

    boolean isGrace();

    long getGraceEndMillis();

    FactionInfo getFaction(String factionId);

    FactionInfo getFactionByTag(String tag);

    FactionInfo getPlayerFaction(UUID playerId);

    FactionInfo getFactionAt(FactionChunk chunk);

    default FactionInfo getFactionAt(Location location) {
        return getFactionAt(FactionChunk.of(location));
    }

    Collection<FactionInfo> getFactions();

    FactionRole getRole(UUID playerId);

    Set<UUID> getMembers(String factionId);

    Set<FactionChunk> getClaims(String factionId);

    boolean hasBaseBox(String factionId);

    FactionBox getBaseBox(String factionId);

    Set<FactionChunk> getBaseBoxChunks(String factionId, boolean claimedOnly);

    default Set<FactionChunk> getBaseBoxChunks(String factionId) {
        return getBaseBoxChunks(factionId, false);
    }

    default boolean isBaseBoxChunk(String factionId, FactionChunk chunk) {
        return getBaseBoxChunks(factionId).contains(chunk);
    }

    CompletableFuture<BaseBoxResult> detectBaseBox(String factionId, Location origin);

    boolean clearBaseBox(String factionId);

    boolean hasBaseRegion(String factionId);

    Set<FactionChunk> getBaseRegionChunks(String factionId);

    default boolean isInBaseRegion(String factionId, FactionChunk chunk) {
        return getBaseRegionChunks(factionId).contains(chunk);
    }

    FactionChunk getBaseRegionCenter(String factionId);

    int getBaseRegionRadius(String factionId);

    boolean setBaseRegion(String factionId, FactionChunk center, int radius);

    boolean refreshBaseRegion(String factionId);

    boolean clearBaseRegion(String factionId);

    boolean isShielded(String factionId);

    boolean registerSubCommand(Plugin owner, FactionSubCommand command);

    void unregisterSubCommands(Plugin owner);

    static FactionsAPI getInstance() {
        return FactionsAPIInstance.getInstance();
    }

    static boolean isPresent() {
        return getInstance().isAvailable();
    }

    @ApiStatus.Internal
    final class FactionsAPIInstance {
        private static volatile FactionsAPI instance = new Empty();

        private FactionsAPIInstance() {
        }

        public static FactionsAPI getInstance() {
            return instance;
        }

        public static void setInstance(FactionsAPI value) {
            instance = value == null ? new Empty() : value;
        }
    }

    @ApiStatus.Internal
    final class Empty implements FactionsAPI {
        @Override
        public boolean isAvailable() { return false; }

        @Override
        public boolean isGrace() { return false; }

        @Override
        public long getGraceEndMillis() { return 0L; }

        @Override
        public FactionInfo getFaction(String factionId) { return null; }

        @Override
        public FactionInfo getFactionByTag(String tag) { return null; }

        @Override
        public FactionInfo getPlayerFaction(UUID playerId) { return null; }

        @Override
        public FactionInfo getFactionAt(FactionChunk chunk) { return null; }

        @Override
        public Collection<FactionInfo> getFactions() { return Collections.emptyList(); }

        @Override
        public FactionRole getRole(UUID playerId) { return null; }

        @Override
        public Set<UUID> getMembers(String factionId) { return Collections.emptySet(); }

        @Override
        public Set<FactionChunk> getClaims(String factionId) { return Collections.emptySet(); }

        @Override
        public boolean hasBaseBox(String factionId) { return false; }

        @Override
        public FactionBox getBaseBox(String factionId) { return null; }

        @Override
        public Set<FactionChunk> getBaseBoxChunks(String factionId, boolean claimedOnly) { return Collections.emptySet(); }

        @Override
        public CompletableFuture<BaseBoxResult> detectBaseBox(String factionId, Location origin) {
            return CompletableFuture.completedFuture(BaseBoxResult.failed(BaseBoxResult.Outcome.UNAVAILABLE));
        }

        @Override
        public boolean clearBaseBox(String factionId) { return false; }

        @Override
        public boolean hasBaseRegion(String factionId) { return false; }

        @Override
        public Set<FactionChunk> getBaseRegionChunks(String factionId) { return Collections.emptySet(); }

        @Override
        public FactionChunk getBaseRegionCenter(String factionId) { return null; }

        @Override
        public int getBaseRegionRadius(String factionId) { return 0; }

        @Override
        public boolean setBaseRegion(String factionId, FactionChunk center, int radius) { return false; }

        @Override
        public boolean refreshBaseRegion(String factionId) { return false; }

        @Override
        public boolean clearBaseRegion(String factionId) { return false; }

        @Override
        public boolean isShielded(String factionId) { return false; }

        @Override
        public boolean registerSubCommand(Plugin owner, FactionSubCommand command) { return false; }

        @Override
        public void unregisterSubCommands(Plugin owner) { }
    }
}
