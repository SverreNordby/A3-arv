package edu.ntnu.idatt2003;

/**
 * Represents an operation that transforms a text.
 * <p>
 * Implementations are expected to be side effect free and return a new
 * {@link String} based on the input.
 */
public interface TextCommand {

    /**
     * Executes this command on the given text.
     *
     * @param text the input text; may be {@code null}
     * @return the transformed text, or {@code null} if {@code text} is {@code null}
     */
    String execute(String text);
}