package edu.ntnu.idatt2003;

import edu.ntnu.idatt2003.replace.ReplaceFirstTextCommand;
import edu.ntnu.idatt2003.replace.ReplaceTextCommand;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReplaceCommandsTest {

    @Test
    void replaceAll_basic() {
        var cmd = new ReplaceTextCommand("target", "replacement");
        assertEquals("text with replacement and replacement",
                cmd.execute("text with target and target"));
    }

    @Test
    void replaceFirst_basic() {
        var cmd = new ReplaceFirstTextCommand("target", "replacement");
        assertEquals("text with replacement and target",
                cmd.execute("text with target and target"));
    }

    @Test
    void replaceAll_noMatch_unchanged() {
        var cmd = new ReplaceTextCommand("x", "y");
        assertEquals("abc", cmd.execute("abc"));
    }

    @Test
    void nullInput_returnsNull() {
        assertNull(new ReplaceTextCommand("a", "b").execute(null));
        assertNull(new ReplaceFirstTextCommand("a", "b").execute(null));
    }

    @Test
    void specialChars_areHandled() {
        var cmd = new ReplaceFirstTextCommand(".", "$");
        assertEquals("$a.b", cmd.execute(".a.b"));
    }
}