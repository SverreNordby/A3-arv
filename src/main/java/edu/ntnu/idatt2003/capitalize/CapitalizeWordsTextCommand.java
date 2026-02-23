package edu.ntnu.idatt2003.capitalize;

/**
 * Capitalizes the first code point of every word in the input.
 * <p>
 * A word boundary is estimated by whitespace: after any whitespace character
 * the next non-whitespace code point is title-cased.
 */
public class CapitalizeWordsTextCommand extends CapitalizeTextCommand {

    @Override
    public String execute(String text) {
        if (text == null) return null;
        if (text.isEmpty()) return "";

        StringBuilder sb = new StringBuilder(text.length());
        boolean startOfWord = true;
        int i = 0;

        while (i < text.length()) {
            int cp = text.codePointAt(i);
            int charCount = Character.charCount(cp);

            if (Character.isWhitespace(cp)) {
                sb.appendCodePoint(cp);
                startOfWord = true;
            } else {
                if (startOfWord) {
                    sb.appendCodePoint(Character.toTitleCase(cp));
                    startOfWord = false;
                } else {
                    sb.appendCodePoint(cp);
                }
            }
            i += charCount;
        }
        return sb.toString();
    }
}