package net.vulcandev.vulcanapi.factions;

public enum FactionRole {
    RECRUIT,
    MEMBER,
    MODERATOR,
    COLEADER,
    LEADER;

    public boolean isAtLeast(FactionRole role) {
        return ordinal() >= role.ordinal();
    }
}
