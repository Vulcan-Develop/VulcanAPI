package net.vulcandev.vulcanapi.interfaces.bosses;

import net.vulcandev.vulcanapi.vulcanbosses.ActiveBoss;
import net.vulcandev.vulcanapi.vulcanbosses.SpawnResult;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;

/**
 * Implemented by VulcanBosses so VulcanAPI can serve boss data without a direct class dependency
 * on the plugin. Use {@link net.vulcandev.vulcanapi.vulcanbosses.VulcanBossesAPI} instead.
 */
@ApiStatus.Internal
public interface IVulcanBossesPlugin {

    /** Every loaded boss id, built-in bosses first. */
    @NotNull
    Set<String> getBossIds();

    /** The coloured display name of a loaded boss, or null if no boss has that id. */
    @Nullable
    String getBossName(@NotNull String bossId);

    /** Snapshots of every live boss. */
    @NotNull
    List<ActiveBoss> getActiveBosses();

    /** A snapshot of the boss that owns the entity (the boss itself or one of its minions), or null. */
    @Nullable
    ActiveBoss getBoss(@NotNull Entity entity);

    /** True if the entity is a live boss. */
    boolean isBossEntity(@NotNull Entity entity);

    /** True if the entity is a live boss's minion. */
    boolean isMinion(@NotNull Entity entity);

    /** Spawns a boss, running the same checks as the spawn command. */
    @NotNull
    SpawnResult spawnBoss(@NotNull String bossId, @NotNull Location location, @Nullable CommandSender spawner);

    /** The boss's spawn item, or null if no boss has that id. */
    @Nullable
    ItemStack createSpawnItem(@NotNull String bossId, int amount);
}
