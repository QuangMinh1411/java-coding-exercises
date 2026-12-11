package week3.saturday;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import month1_syntax_brainstorm.week3.monday.ArrayStatistics;
import month1_syntax_brainstorm.week3.saturday.UtilityMenu;
import month1_syntax_brainstorm.week3.tuesday.ArrayReverseAndSearch;

/**
 * Kiểm thử đơn vị cho bộ phân tích cú pháp mảng, bất biến mảng ngoài chức năng đảo,
 * và chạy 10 ca input/output chính cùng 2 ca lỗi Bài 2 D6 của {@link UtilityMenu}
 * trong các tiến trình Java riêng biệt.
 */
public class UtilityMenuTest {
    private record Case(
        String name,
        String input,
        int menus,
        String[] expectedLines,
        String[] forbiddenPrefixes
    ) {}

    public static void main(String[] args) throws Exception {
        boolean dumpTranscript = args.length > 0 && "--dump".equals(args[0]);

        testParseIntArray();
        testNoMutationOutsideReverse();
        testRunValidation();

        Case[] cases = {
            new Case(
                "Ca 1 - Min/max/avg mảng số nguyên dương",
                "5\n2 4 6\n0\n",
                2,
                new String[]{"Mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0"},
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 2 - Min/max/avg mảng số âm và nhiều khoảng trắng",
                "5\n  -3   -8  -1  \n0\n",
                2,
                new String[]{"Mảng [-3, -8, -1] -> min = -8, max = -1, avg = -4.0"},
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 3 - Min/max/avg mảng rỗng rồi nhập lại mảng 1 phần tử",
                "5\n\n5\n-5\n0\n",
                3,
                new String[]{
                    "Lỗi: Mảng phải có ít nhất một phần tử.",
                    "Mảng [-5] -> min = -5, max = -5, avg = -5.0"
                },
                new String[]{"Mảng [] ->"}
            ),
            new Case(
                "Ca 4 - Đảo ngược mảng độ dài chẵn và lẻ",
                "6\n1 2 3 4\n6\n10 20 30\n0\n",
                3,
                new String[]{
                    "Mảng sau khi đảo: [4, 3, 2, 1]",
                    "Mảng sau khi đảo: [30, 20, 10]"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 5 - Đảo ngược mảng rỗng và nhập sai cú pháp mảng (dấu phẩy)",
                "6\n\n6\n1,2,3\n0\n",
                3,
                new String[]{
                    "Mảng sau khi đảo: []",
                    "Lỗi: Phần tử không phải số nguyên int hợp lệ: \"1,2,3\". Hãy nhập các số nguyên cách nhau bằng khoảng trắng."
                },
                new String[]{}
            ),
            new Case(
                "Ca 6 - Đếm nguyên âm trên chuỗi ASCII và chuỗi rỗng",
                "7\nHello Java\n7\n\n0\n",
                3,
                new String[]{
                    "Số nguyên âm trong \"Hello Java\": 4",
                    "Số nguyên âm trong \"\": 0"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 7 - Kiểm tra palindrome (hợp lệ, sai và có dấu câu)",
                "8\nNever odd or even\n8\nJava\n8\n! a\n0\n",
                4,
                new String[]{
                    "isPalindrome(\"Never odd or even\") = true",
                    "isPalindrome(\"Java\") = false",
                    "isPalindrome(\"! a\") = false"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 8 - Từ chối chuỗi ngoài ASCII ở đếm nguyên âm và palindrome",
                "7\nTiếng Việt\n8\nTiếng Việt\n0\n",
                3,
                new String[]{"Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127)."},
                new String[]{"Số nguyên âm trong", "isPalindrome("}
            ),
            new Case(
                "Ca 9 - Phiên tổng hợp Tuần 1-2-3 (nhiệt độ, diện tích, isPrime, GCD, min/max/avg)",
                "1\n0\n2\n3 4\n3\n49\n4\n48 18\n5\n1 2 3 4\n0\n",
                6,
                new String[]{
                    "Kết quả: 0.0 °C = 32.0 °F",
                    "Diện tích hình chữ nhật: 12.0",
                    "isPrime(49) = false",
                    "gcd(48, 18) = 6",
                    "Mảng [1, 2, 3, 4] -> min = 1, max = 4, avg = 2.5"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 10 - Lựa chọn ngoài menu (chữ và số), palindrome chuỗi rỗng rồi thoát",
                "abc\n9\n8\n\n0\n",
                4,
                new String[]{
                    UtilityMenu.INVALID_CHOICE_MESSAGE,
                    "isPalindrome(\"\") = true"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "D6 Lỗi 1 - Nhập chữ và tràn int trong mảng rồi nhập lại hợp lệ",
                "5\n1 abc 3\n5\n2147483648\n5\n-10 0 10\n0\n",
                4,
                new String[]{
                    "Lỗi: Phần tử không phải số nguyên int hợp lệ: \"abc\". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.",
                    "Lỗi: Phần tử không phải số nguyên int hợp lệ: \"2147483648\". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.",
                    "Mảng [-10, 0, 10] -> min = -10, max = 10, avg = 0.0"
                },
                new String[]{"Mảng [1,"}
            ),
            new Case(
                "D6 Lỗi 2 - Thiếu dữ liệu giữa chừng (EOF sau khi chọn chức năng mảng)",
                "5\n",
                1,
                new String[]{"Lỗi: Thiếu dữ liệu đầu vào trước khi kết thúc."},
                new String[]{"Mảng ["}
            )
        };

        for (int i = 0; i < cases.length; i++) {
            Case test = cases[i];
            String output = check(test);
            if (dumpTranscript) {
                System.out.println("=== CASE " + (i + 1) + ": " + test.name() + " ===");
                System.out.println("--- INPUT ---");
                System.out.print(test.input());
                System.out.println("--- OUTPUT ---");
                System.out.print(output);
                System.out.println("--- END ---");
            } else {
                System.out.println("PASS: " + test.name());
            }
        }
        if (!dumpTranscript) {
            System.out.println("Đạt 12/12 ca (10 ca input/output + 2 ca lỗi Bài 2 D6), "
                + "kiểm thử parseIntArray và bất biến mảng ngoài chức năng đảo.");
        }
    }

    private static void testParseIntArray() {
        checkArray("mảng bình thường", new int[]{2, 4, 6}, UtilityMenu.parseIntArray("2 4 6"));
        checkArray("mảng âm và khoảng trắng dư", new int[]{-3, -8, -1}, UtilityMenu.parseIntArray("  -3   -8\t-1  "));
        checkArray("mảng rỗng từ dòng trống", new int[]{}, UtilityMenu.parseIntArray(""));
        checkArray("mảng rỗng từ khoảng trắng", new int[]{}, UtilityMenu.parseIntArray("   "));
        rejects(() -> UtilityMenu.parseIntArray(null), "parseIntArray(null)");
        rejects(() -> UtilityMenu.parseIntArray("1,2,3"), "parseIntArray(\"1,2,3\")");
        rejects(() -> UtilityMenu.parseIntArray("1 abc 3"), "parseIntArray(\"1 abc 3\")");
        rejects(() -> UtilityMenu.parseIntArray("2147483648"), "parseIntArray tràn int");
    }

    private static void testNoMutationOutsideReverse() {
        int[] original = {5, -3, 9, -8, 1};
        int[] snapshot = Arrays.copyOf(original, original.length);

        if (ArrayStatistics.min(original) != -8
            || ArrayStatistics.max(original) != 9
            || ArrayStatistics.average(original) != 0.8
            || ArrayStatistics.range(original) != 17L) {
            throw new AssertionError("Kết quả ArrayStatistics không khớp mong đợi.");
        }
        checkArray("ArrayStatistics không được làm thay đổi mảng đầu vào", snapshot, original);

        if (ArrayReverseAndSearch.indexOf(original, 9) != 2
            || !Arrays.equals(new int[]{2}, ArrayReverseAndSearch.indicesOf(original, 9))) {
            throw new AssertionError("Kết quả tìm kiếm tuyến tính không khớp mong đợi.");
        }
        checkArray("Tìm kiếm mảng không được làm thay đổi mảng đầu vào", snapshot, original);

        ArrayReverseAndSearch.reverseInPlace(original);
        checkArray("Chỉ reverseInPlace mới đảo trực tiếp mảng đầu vào",
            new int[]{1, -8, 9, -3, 5}, original);
    }

    private static void testRunValidation() {
        rejects(() -> UtilityMenu.run(null, System.out), "run(null, out)");
        rejects(() -> UtilityMenu.run(new Scanner(""), null), "run(input, null)");
    }

    private static String check(Case test) throws Exception {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        Process process = new ProcessBuilder(
            java, "-Dfile.encoding=UTF-8", "-cp", System.getProperty("java.class.path"),
            "week3.saturday.UtilityMenu"
        ).start();
        try {
            try (var input = process.getOutputStream()) {
                input.write(test.input().getBytes(StandardCharsets.UTF_8));
            }
            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                throw new AssertionError(test.name() + " không kết thúc trong 5 giây.");
            }
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8)
                .replace("\r\n", "\n");
            String error = new String(process.getErrorStream().readAllBytes(), StandardCharsets.UTF_8);

            require(process.exitValue() == 0 && error.isEmpty(), test, "Tiến trình có lỗi: " + error);
            require(output.lines().filter("=== MENU ==="::equals).count() == test.menus(),
                test, "Sai số lần hiện menu (mong đợi " + test.menus() + ").");
            for (String expected : test.expectedLines()) {
                require(output.lines().anyMatch(expected::equals), test, "Thiếu dòng mong đợi: " + expected);
            }
            for (String forbidden : test.forbiddenPrefixes()) {
                require(output.lines().noneMatch(line -> line.startsWith(forbidden)),
                    test, "Xuất hiện dòng không mong đợi bắt đầu bằng: " + forbidden);
            }
            require(output.endsWith("Kết thúc chương trình.\n"), test, "Chưa kết thúc đúng.");
            require(output.lines().filter("Kết thúc chương trình."::equals).count() == 1,
                test, "Thông báo kết thúc phải xuất hiện đúng một lần.");
            return output;
        } finally {
            if (process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }

    private static void checkArray(String label, int[] expected, int[] actual) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + ": mong đợi " + Arrays.toString(expected)
                + ", nhận " + Arrays.toString(actual));
        }
    }

    private static void rejects(Runnable action, String label) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || expected.getMessage().isBlank()) {
                throw new AssertionError(label + ": thông báo lỗi không được rỗng.");
            }
            return;
        }
        throw new AssertionError(label + ": phải ném IllegalArgumentException.");
    }

    private static void require(boolean condition, Case test, String message) {
        if (!condition) {
            throw new AssertionError(test.name() + ": " + message);
        }
    }
}
