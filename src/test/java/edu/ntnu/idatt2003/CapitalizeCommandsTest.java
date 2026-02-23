package edu.ntnu.idatt2003;

import edu.ntnu.idatt2003.capitalize.CapitalizeSelectionTextCommand;
import edu.ntnu.idatt2003.capitalize.CapitalizeTextCommand;
import edu.ntnu.idatt2003.capitalize.CapitalizeWordsTextCommand;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CapitalizeCommandsTest {

    @Test
    void capitalizeFirstChar() {
        var cmd = new CapitalizeTextCommand();
        assertEquals("Text to be capitalized", cmd.execute("text to be capitalized"));
    }

    @Test
    void capitalizeWords() {
        var cmd = new CapitalizeWordsTextCommand();
        assertEquals("Text To Be Capitalized", cmd.execute("text to be capitalized"));
    }

    @Test
    void capitalizeSelection() {
        var cmd = new CapitalizeSelectionTextCommand("selection");
        assertEquals("text with Selection and another Selection",
                cmd.execute("text with selection and another selection"));
    }

    @Test
    void nullInput_returnsNull() {
        assertNull(new CapitalizeTextCommand().execute(null));
        assertNull(new CapitalizeWordsTextCommand().execute(null));
        assertNull(new CapitalizeSelectionTextCommand("x").execute(null));
    }
}