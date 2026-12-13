package net.vulcandev.vulcanapi.vulcannpc;

/** One command that runs when a player clicks an NPC. Immutable. */
public final class NPCCommand {

    /** Who runs the command. */
    public enum Type {
        /** The player who clicked runs it. */
        PLAYER,
        /** The console runs it. */
        CONSOLE
    }

    private final String command;
    private final Type type;

    public NPCCommand(String command, Type type) {
        this.command = command;
        this.type = type == null ? Type.PLAYER : type;
    }

    /** The command, without a leading slash. Placeholders such as {@code %player%} are kept as written. */
    public String getCommand() {
        return command;
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return type + ":" + command;
    }
}
