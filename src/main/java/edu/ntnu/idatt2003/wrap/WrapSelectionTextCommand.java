package edu.ntnu.idatt2003.wrap;

import java.util.Objects;

/**
 * Wraps every literal occurrence of a given selection within the input text.
 * <p>
 * No regex is used; this performs a plain substring replacement.
 */
public class WrapSelectionTextCommand extends WrapTextCommand {

    private final String selection;

    /**
     * Creates a new selection-wrapping command.
     *
     * @param opening   the prefix to insert before each selection
     * @param end       the suffix to insert after each selection
     * @param selection the literal selection to wrap; must not be {@code null}
     */
    public WrapSelectionTextCommand(String opening, String end, String selection) {
        super(opening, end);
        this.selection = Objects.requireNonNull(selection, "selection must not be null");
    }

    /** @return the literal selection that will be wrapped */
    public String getSelection() { return selection; }

    /** {@inheritDoc} */
    @Override
    public String execute(String text) {
        if (text == null) return null;
        if (selection.isEmpty()) return text;
        return text.replace(selection, getOpening() + selection + getEnd());
    }
}
