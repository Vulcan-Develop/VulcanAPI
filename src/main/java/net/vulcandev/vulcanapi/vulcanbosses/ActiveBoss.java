package net.vulcandev.vulcanapi.vulcanbosses;

import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * An immutable snapshot of one live boss, taken when it was requested or when the event fired.
 * Read the live state again through {@link VulcanBossesAPI} if you need it later.
 */
public final class ActiveBoss {

    private final String bossId;
    private final String name;
    private final String tier;
    private final UUID entityId;
    private final Location location;
    private final double health;
    private final double maxHealth;
    private final int minionCount;
    private final int phase;
    private final String spawnerName;
    private final List<Map.Entry<UUID, Double>> topDamagers;

    public ActiveBoss(@NotNull String bossId, @NotNull String name, @NotNull String tier, @NotNull UUID entityId,
                      @Nullable Location location, double health, double maxHealth, int minionCount, int phase,
                      @NotNull String spawnerName, @NotNull List<Map.Entry<UUID, Double>> topDamagers) {
        this.bossId = bossId;
        this.name = name;
        this.tier = tier;
        this.entityId = entityId;
        this.location = location == null ? null : location.clone();
        this.health = health;
        this.maxHealth = maxHealth;
        this.minionCount = minionCount;
        this.phase = phase;
        this.spawnerName = spawnerName;
        List<Map.Entry<UUID, Double>> copy = new ArrayList<>(topDamagers.size());
        for (Map.Entry<UUID, Double> entry : topDamagers) {
            copy.add(new AbstractMap.SimpleImmutableEntry<>(entry.getKey(), entry.getValue()));
        }
        this.topDamagers = Collections.unmodifiableList(copy);
    }

    /** The boss id, e.g. {@code KRAKEN} or a custom boss's id. Upper case. */
    @NotNull
    public String getBossId() {
        return bossId;
    }

    /** The configured display name, with colour codes translated. */
    @NotNull
    public String getName() {
        return name;
    }

    /** {@code EASY}, {@code MEDIUM}, {@code HARD} or {@code INSANE}. */
    @NotNull
    public String getTier() {
        return tier;
    }

    /** The UUID of the boss's entity. */
    @NotNull
    public UUID getEntityId() {
        return entityId;
    }

    /** Where the boss was when the snapshot was taken (a copy), or null if its world was gone. */
    @Nullable
    public Location getLocation() {
        return location == null ? null : location.clone();
    }

    public double getHealth() {
        return health;
    }

    /** Max health after the tier multiplier. */
    public double getMaxHealth() {
        return maxHealth;
    }

    public int getMinionCount() {
        return minionCount;
    }

    /** 1 at spawn; phased bosses report 2 once they change phase. */
    public int getPhase() {
        return phase;
    }

    /** Who summoned the boss, or "Console". */
    @NotNull
    public String getSpawnerName() {
        return spawnerName;
    }

    /** Player UUIDs and the total damage each dealt, highest first. */
    @NotNull
    public List<Map.Entry<UUID, Double>> getTopDamagers() {
        return topDamagers;
    }
}
