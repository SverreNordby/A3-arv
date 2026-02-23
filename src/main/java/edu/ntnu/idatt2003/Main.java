package edu.ntnu.idatt2003;

import edu.ntnu.idatt2003.replace.ReplaceFirstTextCommand;
import edu.ntnu.idatt2003.capitalize.CapitalizeWordsTextCommand;
import edu.ntnu.idatt2003.wrap.WrapTextCommand;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        var script = new Script(List.of(
                new ReplaceFirstTextCommand("hello", "aften"),
                new CapitalizeWordsTextCommand(),
                new WrapTextCommand("[", "]")
        ));

        String result = script.execute("hello world");
        System.out.println(result);
    }
}