package edu.ntnu.idatt2003.capitalize;

import edu.ntnu.idatt2003.TextCommand;

/**
 * Capitalizes the very first code point of the input text using {@link Character#toTitleCase(int)}.
 * The remaining content is left unchanged.
 */
public class CapitalizeTextCommand implements TextCommand {

    /** {@inheritDoc} */
    @Override
    public String execute(String text) {
        if (text == null) return null;
        if (text.isEmpty()) return "";
        int firstCp = text.codePointAt(0);
        int upper = Character.toTitleCase(firstCp);
        String first = new String(Character.toChars(upper));
        String rest = text.substring(Character.charCount(firstCp));
        return first + rest;
    }
}