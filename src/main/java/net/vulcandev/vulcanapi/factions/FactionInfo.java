package net.vulcandev.vulcanapi.factions;

import java.util.UUID;

public final class FactionInfo {
    private final String id;
    private final String tag;
    private final boolean playerFaction;
    private final boolean wilderness;
    private final boolean safeZone;
    private final boolean warZone;
    private final UUID leaderId;
    private final int memberCount;

    public FactionInfo(String id, String tag, boolean playerFaction, boolean wilderness, boolean safeZone,
                       boolean warZone, UUID leaderId, int memberCount) {
        this.id = id;
        this.tag = tag;
        this.playerFaction = playerFaction;
        this.wilderness = wilderness;
        this.safeZone = safeZone;
        this.warZone = warZone;
        this.leaderId = leaderId;
        this.memberCount = memberCount;
    }

    public String getId() {
        return id;
    }

    public String getTag() {
        return tag;
    }

    public boolean isPlayerFaction() {
        return playerFaction;
    }

    public boolean isWilderness() {
        return wilderness;
    }

    public boolean isSafeZone() {
        return safeZone;
    }

    public boolean isWarZone() {
        return warZone;
    }

    public UUID getLeaderId() {
        return leaderId;
    }

    public int getMemberCount() {
        return memberCount;
    }
}
