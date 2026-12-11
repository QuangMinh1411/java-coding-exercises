package week4.a2;

import java.io.ByteArrayInputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import month1_syntax_brainstorm.week4.a2.BoundaryVariantsModule;
import month1_syntax_brainstorm.week4.thursday.ConsoleMenu;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer.NormalizationResult;
import month1_syntax_brainstorm.week4.wednesday.WordLimiter;

/** Ca biên, biến thể Bài 2 và các phản ví dụ đối chiếu cho A2 tuần 4; chạy bằng main. */
public class BoundaryVariantsTest {
    private static int checks;
    private static final PrintStream OUT = new PrintStream(System.out, true, StandardCharsets.UTF_8);

    public static void main(String[] args) {
        checks = 0;

        // 1. Thứ Tư – Bài 1: Chuẩn hóa khoảng trắng ASCII và đếm từ (WhitespaceNormalizer)
        verifyNormalize(" Java\t is\n fun ", "Java is fun", 3);
        verifyNormalize("   \t\n  ", "", 0);
        verifyNormalize("   ", "", 0);
        verifyNormalize("\t\n\r", "", 0);
        verifyNormalize("", "", 0);
        verifyNormalize("Java", "Java", 1);
        verifyNormalize("\r\n\tJava\r\n", "Java", 1);
        verifyNormalize("one\r\ntwo\rtwo\nthree", "one two two three", 4);
        verifyNormalize("  hello,   world!\t2026  ", "hello, world! 2026", 3);

        // Ký tự form-feed (\f) không nằm trong 4 ký tự ASCII space/tab/LF/CR của hợp đồng nên được giữ nguyên như ký tự thường
        verifyNormalize("a\fb", "a\fb", 1);

        rejects("WhitespaceNormalizer.normalize(null)", () -> WhitespaceNormalizer.normalize(null));
        rejects("WhitespaceNormalizer.countWords(null)", () -> WhitespaceNormalizer.countWords(null));
        rejects("WhitespaceNormalizer.normalizeAndCount(null)", () -> WhitespaceNormalizer.normalizeAndCount(null));

        // 2. Thứ Tư – Bài 2 (Biến thể): Giới hạn chuỗi ở n từ đầu (WordLimiter)
        String sample = "  Java\t\tis  \n fun   every\r\nday  ";
        verifyLimit(sample, 0, "", 0);
        verifyLimit(sample, 1, "Java", 1);
        verifyLimit(sample, 2, "Java is", 2);
        verifyLimit(sample, 5, "Java is fun every day", 5);
        verifyLimit(sample, 100, "Java is fun every day", 5);
        verifyLimit(sample, Integer.MAX_VALUE, "Java is fun every day", 5);
        verifyLimit("   \t\n\r  ", 3, "", 0);
        verifyLimit("", 0, "", 0);
        verifyLimit("", 5, "", 0);

        rejects("WordLimiter.limitWords(null, 0)", () -> WordLimiter.limitWords(null, 0));
        rejects("WordLimiter.limitWords(\"Java\", -1)", () -> WordLimiter.limitWords("Java", -1));
        rejects("WordLimiter.limitWords(\"\", Integer.MIN_VALUE)",
            () -> WordLimiter.limitWords("", Integer.MIN_VALUE));

        // 3. Thứ Năm – Bài 1: Menu lặp và nhập sai (ConsoleMenu)
        String recoverySession = BoundaryVariantsModule.runMenuSession("x\n99\n1\n5 5 3\n0\n");
        check("Menu lặp x -> 99 -> 1 -> 0 báo đúng 2 lỗi và tính kết quả lớn thứ hai = 3",
            countOccurrences(recoverySession, "Lỗi:") == 2
                && recoverySession.contains("\"x\"")
                && recoverySession.contains("Lựa chọn 99 không tồn tại")
                && recoverySession.contains("Kết quả lớn thứ hai phân biệt: 3")
                && recoverySession.endsWith("Kết thúc chương trình.\n"));

        String emptyAndOverflowChoices = BoundaryVariantsModule.runMenuSession(
            "\n   \n-1\n2147483648\n  2  \n-3 -1 0\n 0 \n");
        check("Menu từ chối rỗng, toàn khoảng trắng, số âm, tràn int rồi chạy mục 2",
            countOccurrences(emptyAndOverflowChoices, "Lỗi:") == 4
                && emptyAndOverflowChoices.contains("Kết quả hai số nhỏ nhất phân biệt: -3, -1")
                && emptyAndOverflowChoices.endsWith("Kết thúc chương trình.\n"));

        String invalidFeatureArgs = BoundaryVariantsModule.runMenuSession(
            "3\n1 2 3 4 5\n-2\n5\nJava fun\n-1\n0\n");
        check("Menu từ chối tham số âm k=-2 và n=-1 bên trong chức năng mà không crash",
            countOccurrences(invalidFeatureArgs, "Lỗi:") == 2
                && invalidFeatureArgs.endsWith("Kết thúc chương trình.\n"));

        String eofSession = BoundaryVariantsModule.runMenuSession("4\n");
        check("Menu gặp EOF đột ngột giữa thao tác thoát an toàn",
            eofSession.contains("Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.")
                && eofSession.endsWith("Kết thúc chương trình.\n"));

        rejects("ConsoleMenu.parseIntLine(null, \"x\")", () -> ConsoleMenu.parseIntLine(null, "x"));
        rejects("ConsoleMenu.parseIntLine(\"  \", \"x\")", () -> ConsoleMenu.parseIntLine("  ", "x"));
        rejects("ConsoleMenu.parseIntLine(\"2147483648\", \"x\")",
            () -> ConsoleMenu.parseIntLine("2147483648", "x"));
        rejects("ConsoleMenu.parseIntArrayLine(null)", () -> ConsoleMenu.parseIntArrayLine(null));
        rejects("ConsoleMenu.parseIntArrayLine(\"1,2,3\")", () -> ConsoleMenu.parseIntArrayLine("1,2,3"));
        rejects("BoundaryVariantsModule.runMenuSession(null)",
            () -> BoundaryVariantsModule.runMenuSession(null));

        // 4. Thứ Năm – Bài 2 (Biến thể): sai -> help -> exit, hoa/thường & không vướng newline
        String invalidHelpExit = BoundaryVariantsModule.runMenuSession("sai\nhelp\nexit\n");
        check("Biến thể sai -> help -> exit báo đúng 1 lỗi, in hướng dẫn và thoát",
            countOccurrences(invalidHelpExit, "Lỗi:") == 1
                && invalidHelpExit.contains("\"sai\"")
                && invalidHelpExit.contains("--- HƯỚNG DẪN SỬ DỤNG MENU ---")
                && invalidHelpExit.endsWith("Kết thúc chương trình.\n"));

        String caseInsensitiveAndTextAfterNumber = BoundaryVariantsModule.runMenuSession(
            "  HELP  \n4\n  Java\t is   fun  \n5\n  one   two   three  \n2\n  EXIT  \n");
        check("Biến thể HELP/EXIT không phân biệt hoa/thường và đọc chuỗi ngay sau số không nuốt newline",
            countOccurrences(caseInsensitiveAndTextAfterNumber, "Lỗi:") == 0
                && caseInsensitiveAndTextAfterNumber.contains("--- HƯỚNG DẪN SỬ DỤNG MENU ---")
                && caseInsensitiveAndTextAfterNumber.contains("Chuỗi chuẩn hóa: 'Java is fun' (3 từ)")
                && caseInsensitiveAndTextAfterNumber.contains("Kết quả giới hạn 2 từ: 'one two'")
                && caseInsensitiveAndTextAfterNumber.endsWith("Kết thúc chương trình.\n"));

        // 5. Các phản ví dụ được giữ lại để đối chiếu quy tắc sai vs quy tắc đúng
        // Phản ví dụ 1: dùng text.trim().split(" ") thay cho chuẩn hóa/đếm từ ASCII
        int wrongEmptyCount = wrongCountWordsBySingleSpaceSplit("");
        int wrongBlankTabCount = wrongCountWordsBySingleSpaceSplit("   \t\n  ");
        int wrongDoubleSpaceCount = wrongCountWordsBySingleSpaceSplit("a  b");
        check("Phản ví dụ 1a (trim().split(\" \") trên \"\"): sai=1, đúng=0",
            wrongEmptyCount == 1 && WhitespaceNormalizer.countWords("") == 0);
        check("Phản ví dụ 1b (trim().split(\" \") trên \"   \\t\\n  \"): sai=1, đúng=0",
            wrongBlankTabCount == 1 && WhitespaceNormalizer.countWords("   \t\n  ") == 0);
        check("Phản ví dụ 1c (trim().split(\" \") trên \"a  b\"): sai=3, đúng=2",
            wrongDoubleSpaceCount == 3 && WhitespaceNormalizer.countWords("a  b") == 2);

        // Phản ví dụ 2: WordLimiter dừng sớm ngay khi bắt đầu từ thứ n (cắt cụt từ cuối)
        String wrongEarlyCut = wrongLimitWordsCutAtWordStart("  Java\t\tis  \n fun  ", 2);
        check("Phản ví dụ 2 (dừng sớm ở ký tự đầu của từ thứ n): sai=\"Java i\", đúng=\"Java is\"",
            "Java i".equals(wrongEarlyCut)
                && "Java is".equals(WordLimiter.limitWords("  Java\t\tis  \n fun  ", 2)));

        // Phản ví dụ 3a: dùng Scanner.nextInt() rồi nextLine() bị nuốt '\n' còn sót
        String swallowedText = wrongReadTextAfterNextInt("4\n  Java   is   fun  \n");
        String menuNormalized = BoundaryVariantsModule.runMenuSession("4\n  Java   is   fun  \n0\n");
        check("Phản ví dụ 3a (nextInt() + nextLine() nuốt '\\n'): sai=\"\", đúng=\"Java is fun\"",
            "".equals(swallowedText)
                && menuNormalized.contains("Chuỗi chuẩn hóa: 'Java is fun' (3 từ)"));

        // Phản ví dụ 3b: so sánh lệnh "help" bằng == thay vì equalsIgnoreCase trên String đọc từ Scanner
        String scannedHelp = readSingleLineWithScanner("help\n");
        boolean wrongRefEqual = (scannedHelp == ConsoleMenu.COMMAND_HELP);
        check("Phản ví dụ 3b (so sánh lệnh == trên String từ Scanner): sai=false, đúng=true",
            !wrongRefEqual && ConsoleMenu.COMMAND_HELP.equalsIgnoreCase(scannedHelp));

        OUT.println("Đạt " + checks + "/" + checks + " ca kiểm tra A2 (biến thể, ca biên và 3 nhóm phản ví dụ).");
    }

    private static void verifyNormalize(String input, String expectedText, int expectedWords) {
        NormalizationResult result = WhitespaceNormalizer.normalizeAndCount(input);
        check("normalizeAndCount(" + formatLiteral(input) + ") = '" + expectedText + "' (" + expectedWords + " từ)",
            expectedText.equals(result.normalized())
                && result.wordCount() == expectedWords
                && expectedText.equals(WhitespaceNormalizer.normalize(input))
                && WhitespaceNormalizer.countWords(input) == expectedWords
                && expectedText.equals(WhitespaceNormalizer.normalize(result.normalized())));
    }

    private static void verifyLimit(String input, int maxWords, String expected, int expectedWords) {
        String actual = WordLimiter.limitWords(input, maxWords);
        check("limitWords(" + formatLiteral(input) + ", " + maxWords + ") = '" + expected + "'",
            expected.equals(actual) && WhitespaceNormalizer.countWords(actual) == expectedWords);
    }

    private static int wrongCountWordsBySingleSpaceSplit(String text) {
        // Quy tắc sai có chủ đích: split(" ") trả mảng 1 phần tử [""] khi chuỗi rỗng/toàn khoảng trắng,
        // và tạo phần tử rỗng ở giữa khi có nhiều dấu cách liên tiếp.
        return text.trim().split(" ").length;
    }

    private static String wrongLimitWordsCutAtWordStart(String text, int maxWords) {
        // Quy tắc sai có chủ đích: thoát vòng lặp ngay sau khi đếm từ thứ maxWords ở ký tự đầu tiên của từ đó.
        StringBuilder result = new StringBuilder();
        int wordCount = 0;
        boolean inWord = false;
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if (current == ' ' || current == '\t' || current == '\n' || current == '\r') {
                inWord = false;
            } else {
                if (!inWord) {
                    if (wordCount > 0) {
                        result.append(' ');
                    }
                    wordCount++;
                    inWord = true;
                }
                result.append(current);
                if (wordCount == maxWords) {
                    break;
                }
            }
        }
        return result.toString();
    }

    private static String wrongReadTextAfterNextInt(String rawInput) {
        // Quy tắc sai có chủ đích: dùng nextInt() để lại '\n' khiến nextLine() đọc dòng rỗng.
        try (Scanner scanner = new Scanner(
            new ByteArrayInputStream(rawInput.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8)) {
            scanner.nextInt();
            return scanner.nextLine();
        }
    }

    private static String readSingleLineWithScanner(String rawInput) {
        try (Scanner scanner = new Scanner(
            new ByteArrayInputStream(rawInput.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8)) {
            return scanner.nextLine();
        }
    }

    private static int countOccurrences(String text, String token) {
        int count = 0;
        int fromIndex = 0;
        while ((fromIndex = text.indexOf(token, fromIndex)) != -1) {
            count++;
            fromIndex += token.length();
        }
        return count;
    }

    private static String formatLiteral(String text) {
        return "\"" + text
            .replace("\t", "\\t")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\f", "\\f") + "\"";
    }

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAIL: " + name);
        }
        checks++;
        OUT.println("PASS: " + name);
    }

    private static void rejects(String name, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || expected.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng: " + name);
            }
            checks++;
            OUT.println("PASS: " + name + " bị từ chối (" + expected.getMessage() + ")");
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException cho " + name);
    }
}
