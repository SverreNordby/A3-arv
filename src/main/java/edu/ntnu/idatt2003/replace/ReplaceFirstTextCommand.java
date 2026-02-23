package edu.ntnu.idatt2003.replace;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Replaces only the first literal occurrence of a target substring with a replacement.
 * <p>
 * This uses a quoted regex ({@link Pattern#quote(String)}) to match the target literally and
 * {@link Matcher#quoteReplacement(String)} to treat the replacement literally as well.
 */
public class ReplaceFirstTextCommand extends ReplaceTextCommand {

    private final Pattern literalTarget;
    private final String quotedReplacement;

    /**
     * Creates a new command that replaces the first occurrence of {@code target}.
     *
     * @param target      the substring to replace; must not be {@code null}
     * @param replacement the replacement text; must not be {@code null}
     */
    public ReplaceFirstTextCommand(String target, String replacement) {
        super(target, replacement);
        this.literalTarget = Pattern.compile(Pattern.quote(Objects.requireNonNull(target)));
        this.quotedReplacement = Matcher.quoteReplacement(Objects.requireNonNull(replacement));
    }

    /** {@inheritDoc} */
    @Override
    public String execute(String text) {
        if (text == null) return null;
        if (getTarget().isEmpty()) return text;
        return literalTarget.matcher(text).replaceFirst(quotedReplacement);
    }
}