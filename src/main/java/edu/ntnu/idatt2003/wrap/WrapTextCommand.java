package edu.ntnu.idatt2003.wrap;

import edu.ntnu.idatt2003.TextCommand;

import java.util.Objects;

/**
 * Wraps the entire input text using a given opening and ending string.
 * <p>
 * Example:
 * <pre>
 * new WrapTextCommand("&lt;p&gt;", "&lt;/p&gt;")
 *     .execute("text")
 * // → "&lt;p&gt;text&lt;/p&gt;"
 * </pre>
 */
public class WrapTextCommand implements TextCommand {
    private final String opening;
    private final String end;

    /**
     * Creates a new wrapping command.
     *
     * @param opening the prefix to prepend; must not be {@code null}
     * @param end     the suffix to append; must not be {@code null}
     */
    public WrapTextCommand(String opening, String end) {
        this.opening = Objects.requireNonNull(opening, "opening must not be null");
        this.end = Objects.requireNonNull(end, "end must not be null");
    }

    /** @return the opening string (never {@code null}) */
    public String getOpening() { return opening; }

    /** @return the ending string (never {@code null}) */
    public String getEnd() { return end; }

    /** {@inheritDoc} */
    @Override
    public String execute(String text) {
        if (text == null) return null;
        return opening + text + end;
    }
}