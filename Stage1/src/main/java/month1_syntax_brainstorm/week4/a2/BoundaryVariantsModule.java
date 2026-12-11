package month1_syntax_brainstorm.week4.a2;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import month1_syntax_brainstorm.week4.thursday.ConsoleMenu;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer.NormalizationResult;
import month1_syntax_brainstorm.week4.wednesday.WordLimiter;

/**
 * A2 tuần 4: ghép "Chuẩn hóa khoảng trắng và đếm từ" ({@link WhitespaceNormalizer})
 * và "Menu lặp và nhập sai" ({@link ConsoleMenu}), cùng các biến thể Bài 2 của hai ngày
 * ({@link WordLimiter#limitWords(String, int)} và lệnh điều khiển {@code help}/{@code exit}
 * không phân biệt hoa/thường, không vướng ký tự xuống dòng).
 */
public class BoundaryVariantsModule {
    /**
     * Chạy một phiên {@link ConsoleMenu#run(Scanner, PrintStream)} trên dữ liệu đầu vào cố định
     * và trả về toàn bộ văn bản xuất ra với mã hóa UTF-8.
     *
     * @param sessionInput chuỗi dòng lệnh mô phỏng người dùng nhập (không được {@code null})
     * @return toàn bộ output của phiên menu
     * @throws IllegalArgumentException nếu {@code sessionInput} là {@code null}
     */
    public static String runMenuSession(String sessionInput) {
        if (sessionInput == null) {
            throw new IllegalArgumentException("Dữ liệu phiên menu không được null.");
        }
        ByteArrayInputStream inputStream = new ByteArrayInputStream(
            sessionInput.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputBuffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8);
             PrintStream out = new PrintStream(outputBuffer, true, StandardCharsets.UTF_8)) {
            ConsoleMenu.run(scanner, out);
        }
        return outputBuffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    /** In các ca mẫu và ca biên cố định, không đọc bàn phím và không dùng {@code args}. */
    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        out.println("=== Thứ Tư – Bài 1: Chuẩn hóa khoảng trắng và đếm từ (WhitespaceNormalizer) ===");
        String[] textSamples = {
            " Java\t is\n fun ",
            "   \t\n\r  ",
            "",
            "Java",
            "one\r\ntwo\rtwo\nthree"
        };
        for (String sample : textSamples) {
            NormalizationResult result = WhitespaceNormalizer.normalizeAndCount(sample);
            out.println(formatLiteral(sample) + " -> '" + result.normalized()
                + "' (" + result.wordCount() + " từ)");
        }

        out.println("=== Thứ Tư – Bài 2 (Biến thể): Giới hạn chuỗi ở n từ đầu (WordLimiter) ===");
        String limiterSample = "  Java\t\tis  \n fun   every\r\nday  ";
        for (int maxWords : new int[]{0, 1, 2, 5, 10}) {
            out.println("limitWords(sample, " + maxWords + ") -> '"
                + WordLimiter.limitWords(limiterSample, maxWords) + "'");
        }
        out.println("limitWords(\"   \\t\\n\\r  \", 3) -> '"
            + WordLimiter.limitWords("   \t\n\r  ", 3) + "'");

        out.println("=== Thứ Năm – Bài 1: Menu lặp phục hồi nhập sai (x -> 99 -> 1 -> 0) ===");
        String recoveryOutput = runMenuSession("x\n99\n1\n5 5 3\n0\n");
        recoveryOutput.lines()
            .filter(line -> line.contains("Lỗi:")
                || line.contains("Kết quả lớn thứ hai")
                || line.contains("Kết thúc chương trình."))
            .forEach(out::println);

        out.println("=== Thứ Năm – Bài 2 (Biến thể): Điều khiển sai -> HELP -> đọc chuỗi không vướng newline -> EXIT ===");
        String commandOutput = runMenuSession("sai\n  HELP  \n4\n  Hello   Stage1  \n5\n  one   two   three  \n2\n  EXIT  \n");
        commandOutput.lines()
            .filter(line -> line.contains("Lỗi:")
                || line.contains("--- HƯỚNG DẪN")
                || line.contains("Chuỗi chuẩn hóa:")
                || line.contains("Kết quả giới hạn")
                || line.contains("Kết thúc chương trình."))
            .forEach(out::println);
    }

    private static String formatLiteral(String text) {
        return "'" + text
            .replace("\t", "\\t")
            .replace("\n", "\\n")
            .replace("\r", "\\r") + "'";
    }
}
