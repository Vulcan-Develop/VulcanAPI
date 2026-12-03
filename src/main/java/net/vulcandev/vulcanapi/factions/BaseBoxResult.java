package net.vulcandev.vulcanapi.factions;

public final class BaseBoxResult {
    public enum Outcome {
        FOUND,
        INSIDE_WALL,
        NOT_ENCLOSED,
        NOT_LOADED,
        TOO_SMALL,
        NO_FACTION,
        UNAVAILABLE
    }

    private final Outcome outcome;
    private final FactionBox box;
    private final int chunkCount;

    public BaseBoxResult(Outcome outcome, FactionBox box, int chunkCount) {
        this.outcome = outcome;
        this.box = box;
        this.chunkCount = chunkCount;
    }

    public static BaseBoxResult failed(Outcome outcome) {
        return new BaseBoxResult(outcome, null, 0);
    }

    public boolean isFound() {
        return outcome == Outcome.FOUND;
    }

    public Outcome getOutcome() {
        return outcome;
    }

    public FactionBox getBox() {
        return box;
    }

    public int getChunkCount() {
        return chunkCount;
    }
}
