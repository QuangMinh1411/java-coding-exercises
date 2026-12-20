package month2_oop_errors.week6.friday;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MethodDispatchDemoTest {
    @Test
    void printsThePredictedDispatchResultsInOrder() {
        assertEquals(List.of(
                "describe(Object)",
                "describe(String)",
                "10",
                "4",
                "Parent.label()",
                "Child.label()"
        ), runDemo());
    }

    @Test
    void objectReferenceKeepsTheObjectOverload() {
        List<String> lines = runDemo();
        assertEquals("describe(Object)", lines.getFirst());
        assertEquals("describe(String)", lines.get(1));
    }

    private static List<String> runDemo() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream out = new PrintStream(output, false, UTF_8)) {
            MethodDispatchDemo.run(out);
        }
        return output.toString(UTF_8).lines().toList();
    }
}
