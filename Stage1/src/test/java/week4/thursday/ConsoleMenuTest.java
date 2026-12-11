package week4.thursday;

import month1_syntax_brainstorm.week4.thursday.ConsoleMenu;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Chạy main để kiểm tra vòng lặp menu: không crash khi nhập chữ hoặc số không tồn tại,
 * không vướng newline khi đọc chuỗi sau lựa chọn số, và dừng đúng ở lựa chọn 0.
 */
public class ConsoleMenuTest {
    public static void main(String[] args) {
        testRequiredErrorRecoverySession();
        testInvalidHelpExitSequence();
        testCaseInsensitiveHelpAndExit();
        testNoNewlinePitfallWithTextOptions();
        testInvalidFeatureArgumentsContinueLoop();
        testEmptyAndOutOfRangeChoices();
        testUnexpectedEofExitsCleanly();
        testNullArgumentsRejected();

        System.out.println("PASS: 8 kịch bản kiểm thử vòng lặp menu (gồm x -> 99 -> hợp lệ -> 0 và sai -> help -> exit).");
    }

    /** Kịch bản bắt buộc: x -> 99 -> chọn chức năng hợp lệ -> 0. */
    private static void testRequiredErrorRecoverySession() {
        String session = String.join("\n",
            "x",
            "99",
            "1",
            "5 5 3",
            "0"
        ) + "\n";

        String output = runSession(session);
        assertOccurrences(output, "Lỗi:", 2, "Phiên x -> 99 -> 1 -> 0 phải báo đúng 2 lỗi.");
        assertContains(output, "\"x\"", "Phải báo lỗi cho lựa chọn nhập chữ 'x'.");
        assertContains(output, "Lựa chọn 99 không tồn tại", "Phải báo lỗi cho lựa chọn 99.");
        assertContains(output, "Kết quả lớn thứ hai phân biệt: 3",
            "Sau 2 lỗi vẫn phải thực hiện được chức năng hợp lệ.");
        assertContains(output, "Kết thúc chương trình.", "Phải thoát sạch khi nhập 0.");
    }

    /** Kịch bản bắt buộc mới: chuỗi lệnh sai -> help -> exit phải báo lỗi, in hướng dẫn và kết thúc. */
    private static void testInvalidHelpExitSequence() {
        String session = String.join("\n",
            "sai",
            "help",
            "exit"
        ) + "\n";

        String output = runSession(session);
        assertOccurrences(output, "Lỗi:", 1, "Chuỗi sai -> help -> exit chỉ được báo đúng 1 lỗi cho 'sai'.");
        assertContains(output, "\"sai\"", "Phải báo lỗi cho lệnh 'sai'.");
        assertContains(output, "--- HƯỚNG DẪN SỬ DỤNG MENU ---", "Lệnh 'help' phải hiển thị hướng dẫn.");
        assertContains(output, "Kết thúc chương trình.", "Lệnh 'exit' phải kết thúc chương trình.");
    }

    /** Kiểm tra help/exit không phân biệt hoa thường và bỏ khoảng trắng hai đầu. */
    private static void testCaseInsensitiveHelpAndExit() {
        String session = String.join("\n",
            "  HELP  ",
            "4",
            "  Hello   World ",
            "  EXIT  "
        ) + "\n";

        String output = runSession(session);
        assertOccurrences(output, "Lỗi:", 0, "Chuỗi HELP -> 4 -> EXIT không được phát sinh lỗi.");
        assertContains(output, "--- HƯỚNG DẪN SỬ DỤNG MENU ---", "Lệnh '  HELP  ' phải in hướng dẫn.");
        assertContains(output, "Chuỗi chuẩn hóa: 'Hello World' (2 từ)",
            "Sau lệnh help vẫn phải chạy được chức năng bình thường.");
        assertContains(output, "Kết thúc chương trình.", "Lệnh '  EXIT  ' phải kết thúc vòng lặp.");
    }

    /** Kiểm tra đọc cả dòng rồi parse không làm vướng newline khi đọc chuỗi tiếp theo. */
    private static void testNoNewlinePitfallWithTextOptions() {
        String session = String.join("\n",
            "4",
            "  Java\t is   fun  ",
            "5",
            "   one   two   three   four  ",
            "2",
            "0"
        ) + "\n";

        String output = runSession(session);
        assertOccurrences(output, "Lỗi:", 0, "Phiên hợp lệ không được phát sinh lỗi.");
        assertContains(output, "Chuỗi chuẩn hóa: 'Java is fun' (3 từ)",
            "Chức năng 4 phải nhận đủ dòng văn bản ngay sau lựa chọn số.");
        assertContains(output, "Kết quả giới hạn 2 từ: 'one two'",
            "Chức năng 5 phải đọc đúng cả dòng chuỗi và số n.");
        assertContains(output, "Kết thúc chương trình.", "Phải kết thúc sau khi chọn 0.");
    }

    /** Nhập sai tham số bên trong chức năng không làm crash mà quay lại menu. */
    private static void testInvalidFeatureArgumentsContinueLoop() {
        String session = String.join("\n",
            "3",
            "1 2 3 4 5",
            "-2",
            "3",
            "1 2 3 4 5",
            "2",
            "0"
        ) + "\n";

        String output = runSession(session);
        assertOccurrences(output, "Lỗi:", 1, "Tham số k=-2 phải báo đúng 1 lỗi.");
        assertContains(output, "Mảng sau khi xoay phải 2 bước: [4, 5, 1, 2, 3]",
            "Lần xoay hợp lệ sau đó phải chạy thành công.");
    }

    /** Kiểm tra dòng trống, số âm, tràn int và khoảng trắng quanh lựa chọn hợp lệ. */
    private static void testEmptyAndOutOfRangeChoices() {
        String session = String.join("\n",
            "",
            "   ",
            "-1",
            "999999999999",
            "  2  ",
            "-3 -1 0",
            " 0 "
        ) + "\n";

        String output = runSession(session);
        assertOccurrences(output, "Lỗi:", 4, "4 lựa chọn sai phải báo đúng 4 lỗi.");
        assertContains(output, "Kết quả hai số nhỏ nhất phân biệt: -3, -1",
            "Lựa chọn '  2  ' sau trim phải chạy được chức năng 2.");
        assertContains(output, "Kết thúc chương trình.", "Lựa chọn ' 0 ' phải kết thúc vòng lặp.");
    }

    /** Hết luồng nhập trước khi chọn 0 không được ném exception ra ngoài. */
    private static void testUnexpectedEofExitsCleanly() {
        String output = runSession("x\n");
        assertContains(output, "Lỗi:", "Phải báo lỗi với 'x'.");
        assertContains(output, "Hết dữ liệu đầu vào", "Phải báo thiếu dữ liệu khi gặp EOF.");
        assertContains(output, "Kết thúc chương trình.", "Phải kết thúc an toàn khi gặp EOF.");
    }

    private static void testNullArgumentsRejected() {
        rejects(() -> ConsoleMenu.run(null, System.out));
        try (Scanner scanner = new Scanner(new ByteArrayInputStream(new byte[0]), StandardCharsets.UTF_8)) {
            rejects(() -> ConsoleMenu.run(scanner, null));
        }
        rejects(() -> ConsoleMenu.parseIntLine(null, "test"));
        rejects(() -> ConsoleMenu.parseIntArrayLine(null));
    }

    private static String runSession(String inputText) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(
            inputText.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputBuffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8);
             PrintStream out = new PrintStream(outputBuffer, true, StandardCharsets.UTF_8)) {
            ConsoleMenu.run(scanner, out);
        }
        return outputBuffer.toString(StandardCharsets.UTF_8);
    }

    private static void assertContains(String actual, String expectedSnippet, String message) {
        if (!actual.contains(expectedSnippet)) {
            throw new AssertionError(message + "\nThiếu đoạn: " + expectedSnippet
                + "\nOutput thực tế:\n" + actual);
        }
    }

    private static void assertOccurrences(String actual, String token, int expectedCount, String message) {
        int count = 0;
        int fromIndex = 0;
        while ((fromIndex = actual.indexOf(token, fromIndex)) != -1) {
            count++;
            fromIndex += token.length();
        }
        if (count != expectedCount) {
            throw new AssertionError(message + " (mong đợi " + expectedCount
                + " lần \"" + token + "\", thực tế " + count + ")\nOutput thực tế:\n" + actual);
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            if (exception.getMessage() == null || exception.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException.");
    }
}
