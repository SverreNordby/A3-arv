package edu.ntnu.idatt2003;

import edu.ntnu.idatt2003.wrap.WrapLinesTextCommand;
import edu.ntnu.idatt2003.wrap.WrapSelectionTextCommand;
import edu.ntnu.idatt2003.wrap.WrapTextCommand;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WrapCommandsTest {

    @Test
    void wrapWholeText() {
        var cmd = new WrapTextCommand("<p>", "</p>");
        assertEquals("<p>text to be wrapped</p>", cmd.execute("text to be wrapped"));
    }

    @Test
    void wrapLines() {
        var cmd = new WrapLinesTextCommand("<p>", "</p>");
        assertEquals("<p>first line</p>\n<p>second line</p>",
                cmd.execute("first line\nsecond line"));
    }

    @Test
    void wrapSelection() {
        var cmd = new WrapSelectionTextCommand("<p>", "</p>", "selection");
        assertEquals("text with <p>selection</p>",
                cmd.execute("text with selection"));
    }

    @Test
    void wrapNull_returnsNull() {
        assertNull(new WrapTextCommand("<", ">").execute(null));
        assertNull(new WrapLinesTextCommand("<", ">").execute(null));
        assertNull(new WrapSelectionTextCommand("<", ">", "x").execute(null));
    }

    @Test
    void wrapEmptyLineProducesEmptyWrapped() {
        var cmd = new WrapLinesTextCommand("<p>", "</p>");
        assertEquals("<p></p>", cmd.execute(""));
    }
}
