package edu.ntnu.idatt2003;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Executes a sequence (pipeline) of {@link TextCommand} instances.
 * <p>
 * The output of each command is fed as the input to the next command.
 * Returning {@code null} from a command will propagate {@code null} onwards.
 * <p>
 * This class also implements {@link TextCommand} so it can itself be composed
 * with other commands.
 */
public class Script implements TextCommand {

    private final List<TextCommand> commands;

    /**
     * Creates a new script.
     *
     * @param commands the sequence of commands to execute; must not be {@code null}
     *                 (elements may be {@code null} and will be skipped)
     */
    public Script(List<TextCommand> commands) {
        Objects.requireNonNull(commands, "commands must not be null");
        List<TextCommand> nonNull = new ArrayList<>();
        for (TextCommand c : commands) {
            if (c != null) nonNull.add(c);
        }
        this.commands = List.copyOf(nonNull); // now safe: no nulls
    }

    /**
     * Returns an unmodifiable view of the commands in this script.
     *
     * @return the commands in execution order
     */
    public List<TextCommand> getCommands() {
        return Collections.unmodifiableList(commands);
    }

    /** {@inheritDoc} */
    @Override
    public String execute(String text) {
        String current = text;
        for (TextCommand cmd : commands) {
            if (cmd == null) continue; // defensive: tolerate null entries
            current = cmd.execute(current);
        }
        return current;
    }
}
