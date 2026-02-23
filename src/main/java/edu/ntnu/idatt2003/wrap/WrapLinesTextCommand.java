package edu.ntnu.idatt2003.wrap;

import java.util.ArrayList;
import java.util.List;

/**
 * Wraps each logical line of the input text using the given opening and ending strings.
 * <p>
 * Line splitting is performed on {@code \r?\n}; output lines are joined using {@code \n}
 * for deterministic results across platforms.
 */
public class WrapLinesTextCommand extends WrapTextCommand {

    /**
     * Creates a new line-wrapping command.
     *
     * @param opening the prefix for each line
     * @param end     the suffix for each line
     */
    public WrapLinesTextCommand(String opening, String end) {
        super(opening, end);
    }

    @Override
    public String execute(String text) {
        if (text == null) return null;
        if (text.isEmpty()) return getOpening() + getEnd();

        String[] lines = text.split("\\r?\\n", -1);
        List<String> out = new ArrayList<>(lines.length);
        for (String line : lines) {
            out.add(getOpening() + line + getEnd());
        }
        return String.join("\n", out);
    }
}