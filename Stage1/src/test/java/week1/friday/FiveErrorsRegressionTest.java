package week1.friday;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import javax.tools.ToolProvider;

/**
 * Regression test độc lập, không cần thư viện ngoài; chạy từ thư mục gốc dự án:
 * java Stage1/src/test/java/week1/friday/FiveErrorsRegressionTest.java
 * Thêm đường dẫn thư mục broken để tái hiện cùng test trên bản lỗi.
 */
public class FiveErrorsRegressionTest {
    public static void main(String[] args) throws Exception {
        Path sources = args.length == 0
                ? Path.of("Stage1/src/main/java/week1/friday")
                : Path.of(args[0]);
        String[][] cases = {
                {"MissingSemicolon", "Hello Java"},
                {"WrongMainCase", "Hello Java"},
                {"UndeclaredVariable", "18"},
                {"LossyConversion", "19.99"},
                {"MissingBrace", "Hello Java"}
        };
        int failures = 0;
        for (String[] testCase : cases) {
            try {
                checkProgram(sources, testCase[0], testCase[1]);
                System.out.println("PASS " + testCase[0]);
            } catch (AssertionError e) {
                failures++;
                System.out.println("FAIL " + testCase[0] + ": " + e.getMessage());
            }
        }
        System.out.println("Results: " + (cases.length - failures) + " passed, "
                + failures + " failed");
        if (failures > 0) {
            throw new AssertionError("Regression test failed: " + failures + " case(s)");
        }
    }

    private static void checkProgram(Path sources, String name, String expected) throws Exception {
        Path original = sources.resolve(name + ".java");
        if (!Files.exists(original)) {
            original = sources.resolve(name + ".java.txt");
        }
        Path temp = Files.createTempDirectory("friday-regression-");
        try {
            Path source = temp.resolve(name + ".java");
            Files.copy(original, source);
            Path classes = Files.createDirectory(temp.resolve("classes"));
            var compiler = ToolProvider.getSystemJavaCompiler();
            if (compiler == null) {
                throw new IllegalStateException("Cần chạy test bằng JDK, không phải JRE.");
            }
            var diagnostics = new ByteArrayOutputStream();
            int compiled = compiler.run(null, diagnostics, diagnostics,
                    "-encoding", "UTF-8", "-d", classes.toString(), source.toString());
            if (compiled != 0) {
                throw new AssertionError("javac exit=" + compiled + "\n"
                        + diagnostics.toString(StandardCharsets.UTF_8));
            }
            String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
            Process process = new ProcessBuilder(java, "-cp", classes.toString(),
                    "week1.friday." + name).redirectErrorStream(true).start();
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8)
                    .replace("\r\n", "\n");
            int exit = process.waitFor();
            if (exit != 0) {
                throw new AssertionError("java exit=" + exit + "\n" + output);
            }
            if (!output.equals(expected + "\n")) {
                throw new AssertionError("expected <" + expected + "> but was <"
                        + output.stripTrailing() + ">");
            }
        } finally {
            try (var paths = Files.walk(temp)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                    Files.delete(path);
                }
            }
        }
    }
}
