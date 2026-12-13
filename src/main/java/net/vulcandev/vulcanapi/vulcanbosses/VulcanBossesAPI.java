package net.vulcandev.vulcanapi.vulcanbosses;

import lombok.Getter;
import net.vulcandev.vulcanapi.interfaces.bosses.IVulcanBossesPlugin;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Read and spawn VulcanBosses bosses. Listen to the Bukkit events in
 * {@code net.vulcandev.vulcanapi.vulcanbosses.events} for spawns, deaths and despawns.
 *
 * <p>Every method is safe to call when VulcanBosses is absent: queries return empty results and
 * {@link #spawnBoss} returns {@link SpawnResult#UNAVAILABLE}. Call from the main thread.
 */
public class VulcanBossesAPI {
    private static VulcanBossesAPI instance;

    @Getter
    @ApiStatus.Internal
    private final IVulcanBossesPlugin plugin;

    private VulcanBossesAPI(IVulcanBossesPlugin plugin) {
        this.plugin = plugin;
    }

    @Nullable
    public static VulcanBossesAPI getInstance() {
        return instance;
    }

    public static boolean isAvailable() {
        return instance != null && instance.plugin != null;
    }

    @ApiStatus.Internal
    public static void initialize(@NotNull IVulcanBossesPlugin plugin) {
        cleanup();
        instance = new VulcanBossesAPI(plugin);
    }

    @ApiStatus.Internal
    public static void cleanup() {
        instance = null;
    }

    /** Every loaded boss id (built-in and custom), e.g. {@code KRAKEN}. */
    @NotNull
    public Set<String> getBossIds() {
        return isAvailable() ? plugin.getBossIds() : Collections.emptySet();
    }

    /** True if a boss with this id (any case) is loaded. */
    public boolean isBoss(@NotNull String bossId) {
        return getBossIds().contains(bossId.toUpperCase(Locale.ROOT));
    }

    /** The coloured display name of a loaded boss, or null. */
    @Nullable
    public String getBossName(@NotNull String bossId) {
        return isAvailable() ? plugin.getBossName(bossId) : null;
    }

    /** Snapshots of every live boss. */
    @NotNull
    public List<ActiveBoss> getActiveBosses() {
        return isAvailable() ? plugin.getActiveBosses() : Collections.emptyList();
    }

    /** Snapshots of the live bosses with the given id. */
    @NotNull
    public List<ActiveBoss> getActiveBosses(@NotNull String bossId) {
        List<ActiveBoss> out = new ArrayList<>();
        for (ActiveBoss boss : getActiveBosses()) {
            if (boss.getBossId().equalsIgnoreCase(bossId)) out.add(boss);
        }
        return out;
    }

    /** The boss that owns the entity (the boss itself or one of its minions), or null. */
    @Nullable
    public ActiveBoss getBoss(@NotNull Entity entity) {
        return isAvailable() ? plugin.getBoss(entity) : null;
    }

    /** True if the entity is a live boss. */
    public boolean isBossEntity(@NotNull Entity entity) {
        return isAvailable() && plugin.isBossEntity(entity);
    }

    /** True if the entity is a live boss's minion. */
    public boolean isMinion(@NotNull Entity entity) {
        return isAvailable() && plugin.isMinion(entity);
    }

    /**
     * Spawns a boss, running the same checks as {@code /vulcanbosses spawnboss} (enabled flag and
     * region rules).
     *
     * @param spawner credited in the spawn announcement's {@code {player}}; null shows "Console"
     */
    @NotNull
    public SpawnResult spawnBoss(@NotNull String bossId, @NotNull Location location, @Nullable CommandSender spawner) {
        return isAvailable() ? plugin.spawnBoss(bossId, location, spawner) : SpawnResult.UNAVAILABLE;
    }

    /** The boss's spawn item (right-click to summon), or null if no boss has that id. */
    @Nullable
    public ItemStack createSpawnItem(@NotNull String bossId, int amount) {
        return isAvailable() ? plugin.createSpawnItem(bossId, amount) : null;
    }
}
