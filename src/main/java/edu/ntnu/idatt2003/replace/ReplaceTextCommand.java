package edu.ntnu.idatt2003.replace;

import edu.ntnu.idatt2003.TextCommand;

import java.util.Objects;

/**
 * Replaces all literal occurrences of a target substring with a replacement.
 * <p>
 * This command performs simple substring replacement (not regex).
 * Example:
 * <pre>
 * new ReplaceTextCommand("target", "replacement")
 *     .execute("text with target and target")
 * // → "text with replacement and replacement"
 * </pre>
 */
public class ReplaceTextCommand implements TextCommand {
    private final String target;
    private final String replacement;

    /**
     * Creates a new command.
     *
     * @param target      the substring to replace; must not be {@code null}
     * @param replacement the replacement text; must not be {@code null}
     * @throws NullPointerException if any argument is {@code null}
     */
    public ReplaceTextCommand(String target, String replacement) {
        this.target = Objects.requireNonNull(target, "target must not be null");
        this.replacement = Objects.requireNonNull(replacement, "replacement must not be null");
    }

    /** @return the target substring to replace (never {@code null}) */
    public String getTarget() { return target; }

    /** @return the replacement text (never {@code null}) */
    public String getReplacement() { return replacement; }

    /** {@inheritDoc} */
    @Override
    public String execute(String text) {
        if (text == null) return null;
        if (target.isEmpty()) return text; // avoid infinite behavior on empty target
        return text.replace(target, replacement);
    }
}