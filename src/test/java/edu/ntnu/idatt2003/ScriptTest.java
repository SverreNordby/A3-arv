package edu.ntnu.idatt2003;

import edu.ntnu.idatt2003.capitalize.CapitalizeWordsTextCommand;
import edu.ntnu.idatt2003.replace.ReplaceFirstTextCommand;
import edu.ntnu.idatt2003.wrap.WrapTextCommand;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScriptTest {

    @Test
    void scriptRunsPipeline() {
        var script = new Script(List.of(
                new ReplaceFirstTextCommand("hello", "hi"),
                new CapitalizeWordsTextCommand(),
                new WrapTextCommand("[", "]")
        ));
        assertEquals("[Hi World]", script.execute("hello world")); // <- fix expected
    }


    @Test
    void scriptHandlesNullCommandsGracefully() {
        var script = new Script(java.util.Arrays.asList(   // allows nulls
                null,
                new WrapTextCommand("<", ">")
        ));
        assertEquals("<abc>", script.execute("abc"));
    }
}