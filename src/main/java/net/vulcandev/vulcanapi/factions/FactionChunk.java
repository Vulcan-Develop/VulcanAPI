package net.vulcandev.vulcanapi.factions;

import org.bukkit.Location;

import java.util.Objects;

public final class FactionChunk {
    private final String world;
    private final int x;
    private final int z;

    public FactionChunk(String world, int x, int z) {
        this.world = Objects.requireNonNull(world, "world");
        this.x = x;
        this.z = z;
    }

    public static FactionChunk of(Location location) {
        return new FactionChunk(location.getWorld().getName(), location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }

    public String getWorld() {
        return world;
    }

    public int getX() {
        return x;
    }

    public int getZ() {
        return z;
    }

    public FactionChunk relative(int dx, int dz) {
        return new FactionChunk(world, x + dx, z + dz);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof FactionChunk)) return false;
        FactionChunk chunk = (FactionChunk) other;
        return x == chunk.x && z == chunk.z && world.equals(chunk.world);
    }

    @Override
    public int hashCode() {
        return (world.hashCode() * 31 + x) * 31 + z;
    }

    @Override
    public String toString() {
        return world + ":" + x + "," + z;
    }
}
