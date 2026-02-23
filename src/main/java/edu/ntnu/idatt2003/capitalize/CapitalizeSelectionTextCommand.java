package edu.ntnu.idatt2003.capitalize;

import java.util.Objects;

/**
 * Capitalizes the first code point of every literal occurrence of a given selection.
 * <p>
 * For example, with selection {@code "selection"}:
 * {@code "a selection and another selection"} becomes
 * {@code "a Selection and another Selection"}.
 */
public class CapitalizeSelectionTextCommand extends CapitalizeTextCommand {

    private final String selection;

    /**
     * Creates a new selection-capitalizing command.
     *
     * @param selection the literal substring whose first code point should be capitalized
     *                  for each occurrence; must not be {@code null}
     */
    public CapitalizeSelectionTextCommand(String selection) {
        this.selection = Objects.requireNonNull(selection, "selection must not be null");
    }

    /** @return the selection
     * must not be {@code null}
     */
    public String getSelection() { return selection; }

    @Override
    public String execute(String text) {
        // If the input text is null, give null (consistent with all other commands)
        if (text == null) return null;

        // If the selection is an empty string, nothing can be matched, so return original text
        if (selection.isEmpty()) return text;

        // StringBuilder is efficient for building the final output
        // We preallocate using the input text length as a reasonable estimate
        StringBuilder sb = new StringBuilder(text.length());

        int from = 0; // Index in 'text' from where we continue searching/copying
        int idx;      // Will hold the index of each occurrence of 'selection'

        /*
         * Loop as long as we can find the selection in the text,
         * starting from the 'from' index.
         */
        while ((idx = text.indexOf(selection, from)) >= 0) {

            // Append the part of the text BEFORE the selection we found
            sb.append(text, from, idx);

            // Extract and capitalize the first code point of the selection
            int firstCp = selection.codePointAt(0);
            int upper = Character.toTitleCase(firstCp);

            // Append the capitalized first character
            sb.appendCodePoint(upper);

            // Append the rest of the selection unchanged
            sb.append(selection.substring(Character.charCount(firstCp)));

            /**
             * Move the 'from' pointer to just after the matched selection,
             * so the next search continues after this occurrence.
             */
            from = idx + selection.length();
        }

        // Append whatever remains after the last match (or the entire text if no match was found)
        sb.append(text.substring(from));

        // Return the fully transformed string
        return sb.toString();
    }
}
