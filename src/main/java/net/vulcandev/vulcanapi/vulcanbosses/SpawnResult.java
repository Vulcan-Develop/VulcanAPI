package net.vulcandev.vulcanapi.vulcanbosses;

/** The outcome of {@link VulcanBossesAPI#spawnBoss}. */
public enum SpawnResult {
    /** The boss is in the world. */
    SPAWNED,
    /** No boss with that id is loaded. */
    UNKNOWN_BOSS,
    /** The boss's file has {@code enabled: false}. */
    DISABLED,
    /** The location is refused by the global or per-boss WorldGuard region rules. */
    REGION_DENIED,
    /** The location has no loaded world. */
    INVALID_LOCATION,
    /** The world refused the spawn, or the boss failed to start. */
    FAILED,
    /** VulcanBosses is not installed or not enabled. */
    UNAVAILABLE
}
