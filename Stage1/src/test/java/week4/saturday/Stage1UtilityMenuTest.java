package week4.saturday;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import month1_syntax_brainstorm.week3.monday.ArrayStatistics;
import month1_syntax_brainstorm.week4.friday.TimedPractice;
import month1_syntax_brainstorm.week4.monday.SecondLargestDistinct;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct;
import month1_syntax_brainstorm.week4.saturday.Stage1UtilityMenu;
import month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator;

/**
 * Bộ kiểm thử tự động cho {@link Stage1UtilityMenu} (Tuần 4 – Thứ Bảy & Mốc A4 cuối Chặng 1):
 * <ul>
 *   <li>Kiểm thử đơn vị các hàm parse đầu vào và kiểm tra tham số {@code null}.</li>
 *   <li>Xác nhận bất biến mảng đầu vào trên toàn bộ chức năng mảng được menu gọi.</li>
 *   <li>Kiểm tra các phiên biên bổ sung (thoát ngay lập tức, EOF ngay ở menu, tham số GCD/LCM sai).</li>
 *   <li>Chạy lại đầy đủ 18 ca kiểm thử đầu-cuối (16 ca chính + 2 ca đầu vào lỗi bổ sung,
 *       mỗi ca là một tiến trình Java độc lập), bao phủ: số học, mảng, chuỗi, chia miền dữ liệu,
 *       rỗng/âm/trùng, nhập sai đa dạng, {@code help}, thoát ({@code 0}, {@code exit}) và EOF đột ngột.</li>
 * </ul>
 */
public class Stage1UtilityMenuTest {
    private record Case(
        String name,
        String input,
        int expectedMenus,
        int expectedErrors,
        String[] expectedLines,
        String[] forbiddenPrefixes
    ) {}

    public static void main(String[] args) throws Exception {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        boolean dumpTranscript = args.length > 0 && "--dump".equals(args[0]);

        testParsingHelpers();
        testRunValidation();
        testArrayImmutability();
        testEdgeMenuSessions();

        Case[] cases = buildCases();
        for (int index = 0; index < cases.length; index++) {
            Case testCase = cases[index];
            String output = executeCase(testCase);
            if (dumpTranscript) {
                out.println("## " + testCase.name());
                out.println();
                out.println("### Input");
                out.println("```text");
                out.print(testCase.input());
                if (!testCase.input().endsWith("\n")) {
                    out.println();
                }
                out.println("```");
                out.println();
                out.println("### Output (stdout thực tế)");
                out.println("```text");
                out.print(output);
                out.println("```");
                out.println();
            } else {
                out.println("PASS: " + testCase.name());
            }
        }

        if (!dumpTranscript) {
            out.println("Đạt " + cases.length + "/" + cases.length
                + " ca đầu-cuối (16 ca chính + 2 ca đầu vào lỗi bổ sung), "
                + "kiểm thử đơn vị bộ parse và bất biến mảng.");
        }
    }

    private static Case[] buildCases() {
        return new Case[]{
            new Case(
                "Ca 1 - Số học isPrime: chia miền (âm, 0, 1, 2, hợp số 49, Integer.MAX_VALUE) rồi thoát 0",
                "1\n-7\n1\n0\n1\n1\n1\n2\n1\n49\n1\n2147483647\n0\n",
                7,
                0,
                new String[]{
                    "Kết quả isPrime(-7) = false",
                    "Kết quả isPrime(0) = false",
                    "Kết quả isPrime(1) = false",
                    "Kết quả isPrime(2) = true",
                    "Kết quả isPrime(49) = false",
                    "Kết quả isPrime(2147483647) = true"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 2 - Số học GCD/LCM: chia miền dương (1 dòng), có 0 (2 dòng) và (0, 0)",
                "2\n48 18\n2\n0\n15\n2\n0 0\n0\n",
                4,
                0,
                new String[]{
                    "Kết quả gcd(48, 18) = 6",
                    "Kết quả lcm(48, 18) = 144",
                    "Kết quả gcd(0, 15) = 15",
                    "Kết quả lcm(0, 15) = 0",
                    "Kết quả gcd(0, 0) = 0",
                    "Kết quả lcm(0, 0) = 0"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 3 - Số học GCD/LCM: từ chối số âm và xử lý tràn LCM không làm dừng menu",
                "2\n-4 6\n2\n3000000000 4000000001\n0\n",
                3,
                2,
                new String[]{
                    "Lỗi: a và b phải là số không âm.",
                    "Kết quả gcd(3000000000, 4000000001) = 1",
                    "Lỗi: BCNN lcm(3000000000, 4000000001) vượt quá Long.MAX_VALUE."
                },
                new String[]{"Kết quả lcm(-4", "Kết quả lcm(3000000000"}
            ),
            new Case(
                "Ca 4 - Số học tổng số chẵn 1..n: chia miền (âm bị từ chối, 0, 1, lẻ 9, chẵn 10, lớn 1000000)",
                "3\n-5\n3\n0\n3\n1\n3\n9\n3\n10\n3\n1000000\n0\n",
                7,
                1,
                new String[]{
                    "Lỗi: n phải >= 0, nhận được: -5",
                    "Tổng các số chẵn trong đoạn 1..0 = 0",
                    "Tổng các số chẵn trong đoạn 1..1 = 0",
                    "Tổng các số chẵn trong đoạn 1..9 = 20",
                    "Tổng các số chẵn trong đoạn 1..10 = 30",
                    "Tổng các số chẵn trong đoạn 1..1000000 = 250000500000"
                },
                new String[]{"Tổng các số chẵn trong đoạn 1..-5"}
            ),
            new Case(
                "Ca 5 - Mảng thống kê: mảng dương, toàn số âm, 1 phần tử và biên Integer.MIN/MAX",
                "4\n2 4 6\n4\n  -3   -8  -1  \n4\n-5\n4\n-2147483648 2147483647\n0\n",
                5,
                0,
                new String[]{
                    "Thống kê mảng [2, 4, 6] -> min = 2, max = 6, avg = 4.0, range = 4",
                    "Thống kê mảng [-3, -8, -1] -> min = -8, max = -1, avg = -4.0, range = 7",
                    "Thống kê mảng [-5] -> min = -5, max = -5, avg = -5.0, range = 0",
                    "Thống kê mảng [-2147483648, 2147483647] -> min = -2147483648, max = 2147483647, avg = -0.5, range = 4294967295"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 6 - Mảng thống kê: từ chối rỗng, chấp nhận toàn trùng, từ chối dấu phẩy/chữ/tràn int",
                "4\n\n4\n4 4 4\n4\n1,2,3\n4\n1 abc 3\n4\n2147483648\n0\n",
                6,
                4,
                new String[]{
                    "Lỗi: Mảng phải có ít nhất một phần tử.",
                    "Thống kê mảng [4, 4, 4] -> min = 4, max = 4, avg = 4.0, range = 0",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"1,2,3\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"abc\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"2147483648\"."
                },
                new String[]{"Thống kê mảng []"}
            ),
            new Case(
                "Ca 7 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: trùng, toàn số âm và biên int",
                "5\n5 5 3\n5\n-1 -2 -2\n5\n-2147483648 0 2147483647\n0\n",
                4,
                0,
                new String[]{
                    "Mảng [5, 5, 3] -> lớn thứ hai phân biệt: 3 | hai nhỏ nhất phân biệt: 3, 5",
                    "Mảng [-1, -2, -2] -> lớn thứ hai phân biệt: -2 | hai nhỏ nhất phân biệt: -2, -1",
                    "Mảng [-2147483648, 0, 2147483647] -> lớn thứ hai phân biệt: 0 | hai nhỏ nhất phân biệt: -2147483648, 0"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 8 - Mảng lớn thứ hai & hai nhỏ nhất phân biệt: rỗng, 1 phần tử và toàn phần tử trùng",
                "5\n\n5\n7\n5\n7 7 7\n0\n",
                4,
                0,
                new String[]{
                    "Mảng [] -> lớn thứ hai phân biệt: không có | hai nhỏ nhất phân biệt: không có",
                    "Mảng [7] -> lớn thứ hai phân biệt: không có | hai nhỏ nhất phân biệt: không có",
                    "Mảng [7, 7, 7] -> lớn thứ hai phân biệt: không có | hai nhỏ nhất phân biệt: không có"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 9 - Mảng xoay phải k bước: chia miền k (0, = length, > length, âm bị từ chối) và mảng rỗng",
                "6\n1 2 3 4 5\n0\n6\n1 2 3 4 5\n5\n6\n1 2 3 4 5\n7\n6\n1 2 3 4 5\n-2\n6\n\n4\n0\n",
                6,
                1,
                new String[]{
                    "Mảng sau khi xoay phải 0 bước: [1, 2, 3, 4, 5]",
                    "Mảng sau khi xoay phải 5 bước: [1, 2, 3, 4, 5]",
                    "Mảng sau khi xoay phải 7 bước: [4, 5, 1, 2, 3]",
                    "Lỗi: Số bước xoay k phải >= 0, nhận được: -2",
                    "Mảng sau khi xoay phải 4 bước: []"
                },
                new String[]{"Mảng sau khi xoay phải -2"}
            ),
            new Case(
                "Ca 10 - Mảng chỉ số đầu tiên của phần tử lớn nhất: rỗng, trùng cực đại, toàn âm trùng",
                "7\n\n7\n3 9 9\n7\n-10 -2 -2 -5\n7\n9 9 9\n0\n",
                5,
                0,
                new String[]{
                    "Chỉ số đầu tiên của phần tử lớn nhất: -1 (mảng rỗng)",
                    "Chỉ số đầu tiên của phần tử lớn nhất trong [3, 9, 9]: 1 (giá trị = 9)",
                    "Chỉ số đầu tiên của phần tử lớn nhất trong [-10, -2, -2, -5]: 1 (giá trị = -2)",
                    "Chỉ số đầu tiên của phần tử lớn nhất trong [9, 9, 9]: 0 (giá trị = 9)"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 11 - Chuỗi chuẩn hóa khoảng trắng & đếm từ: nhiều khoảng trắng/tab, chuỗi rỗng và toàn khoảng trắng",
                "8\n  Java\t  is   fun  \n8\n\n8\n   \t   \n0\n",
                4,
                0,
                new String[]{
                    "Chuỗi chuẩn hóa: 'Java is fun' (3 từ)",
                    "Chuỗi chuẩn hóa: '' (0 từ)"
                },
                new String[]{"Lỗi:"}
            ),
            new Case(
                "Ca 12 - Chuỗi giới hạn n từ: chia miền n (0, nhỏ hơn, lớn hơn số từ, âm bị từ chối) và chuỗi rỗng",
                "9\n  one   two  three  four \n0\n9\n  one   two  three  four \n2\n9\n  one   two  three  four \n10\n9\n  one   two  three  four \n-1\n9\n\n3\n0\n",
                6,
                1,
                new String[]{
                    "Kết quả giới hạn 0 từ: ''",
                    "Kết quả giới hạn 2 từ: 'one two'",
                    "Kết quả giới hạn 10 từ: 'one two three four'",
                    "Lỗi: Số từ tối đa n phải >= 0, nhận được: -1",
                    "Kết quả giới hạn 3 từ: ''"
                },
                new String[]{"Kết quả giới hạn -1"}
            ),
            new Case(
                "Ca 13 - Chuỗi phân tích ASCII: palindrome hợp lệ, chuỗi rỗng, có dấu câu và từ chối ngoài ASCII",
                "10\nNever odd or even\n10\n\n10\n! a\n10\nTiếng Việt\n0\n",
                5,
                1,
                new String[]{
                    "Phân tích ASCII \"Never odd or even\" -> nguyên âm: 6, palindrome: true",
                    "Phân tích ASCII \"\" -> nguyên âm: 0, palindrome: true",
                    "Phân tích ASCII \"! a\" -> nguyên âm: 1, palindrome: false",
                    "Lỗi: Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127)."
                },
                new String[]{"Phân tích ASCII \"Tiếng Việt\""}
            ),
            new Case(
                "Ca 14 - Nhập sai lựa chọn menu liên tiếp (chữ, vượt miền, âm, rỗng, tràn int) rồi khôi phục và thoát 0",
                "x\n99\n-1\n\n999999999999\n  1  \n29\n 0 \n",
                7,
                5,
                new String[]{
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: \"x\". Hãy nhập số 0-10, \"help\" hoặc \"exit\".",
                    "Lỗi: Lựa chọn 99 không tồn tại. Hãy nhập số 0-10, \"help\" hoặc \"exit\".",
                    "Lỗi: Lựa chọn -1 không tồn tại. Hãy nhập số 0-10, \"help\" hoặc \"exit\".",
                    "Lỗi: Chưa nhập lựa chọn menu. Hãy nhập số 0-10, \"help\" hoặc \"exit\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: \"999999999999\". Hãy nhập số 0-10, \"help\" hoặc \"exit\".",
                    "Kết quả isPrime(29) = true"
                },
                new String[]{}
            ),
            new Case(
                "Ca 15 - Điều khiển sai -> HELP -> chạy chuỗi không vướng newline -> EXIT (không phân biệt hoa/thường)",
                "sai\n  HELP  \n8\n  Hello   Stage1  \n  EXIT  \n",
                4,
                1,
                new String[]{
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: \"sai\". Hãy nhập số 0-10, \"help\" hoặc \"exit\".",
                    "--- HƯỚNG DẪN SỬ DỤNG MENU STAGE 1 ---",
                    "Chuỗi chuẩn hóa: 'Hello Stage1' (2 từ)"
                },
                new String[]{}
            ),
            new Case(
                "Ca 16 - Thiếu dữ liệu đột ngột (EOF giữa thao tác mảng) thoát an toàn với mã 0 và stderr rỗng",
                "4\n",
                1,
                1,
                new String[]{
                    "Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác."
                },
                new String[]{"Thống kê mảng"}
            ),
            new Case(
                "Ca 17 (Lỗi bổ sung 1) - Tham số sai định dạng trên cả 3 nhóm (số thực, dư token, dòng trống, tràn int k, chữ n) rồi phục hồi hợp lệ",
                "1\n3.14\n1\n10 20\n2\n\n2\n1 2 3\n2\n48\nxyz\n6\n1 2 3\n2147483648\n9\nJava Stage 1\nhai\n2\n24 36\n0\n",
                9,
                7,
                new String[]{
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: \"3.14\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: \"10 20\".",
                    "Lỗi: Cần nhập hai số nguyên long a và b (không được để trống).",
                    "Lỗi: Cần nhập đúng hai số nguyên long a và b.",
                    "Lỗi: Giá trị không phải số nguyên long hợp lệ cho b: \"xyz\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho k: \"2147483648\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho n: \"hai\".",
                    "Kết quả gcd(24, 36) = 12",
                    "Kết quả lcm(24, 36) = 72"
                },
                new String[]{"Kết quả isPrime(", "Mảng sau khi xoay phải", "Kết quả giới hạn"}
            ),
            new Case(
                "Ca 18 (Lỗi bổ sung 2) - Thiếu dữ liệu đột ngột (EOF) ở bước 2 của thao tác xoay phải mảng (đã nhập mảng nhưng thiếu k)",
                "6\n1 2 3 4\n",
                1,
                1,
                new String[]{
                    "Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác."
                },
                new String[]{"Mảng sau khi xoay phải"}
            )
        };
    }

    private static void testParsingHelpers() {
        if (Stage1UtilityMenu.parseIntLine("  42 ", "test") != 42
            || Stage1UtilityMenu.parseIntLine("-2147483648", "test") != Integer.MIN_VALUE) {
            throw new AssertionError("parseIntLine trả kết quả sai.");
        }
        rejects(() -> Stage1UtilityMenu.parseIntLine(null, "test"), "parseIntLine(null)");
        rejects(() -> Stage1UtilityMenu.parseIntLine("   ", "test"), "parseIntLine(blank)");
        rejects(() -> Stage1UtilityMenu.parseIntLine("abc", "test"), "parseIntLine(abc)");
        rejects(() -> Stage1UtilityMenu.parseIntLine("2147483648", "test"), "parseIntLine(overflow)");

        if (Stage1UtilityMenu.parseLongLine("  9223372036854775807 ", "test") != Long.MAX_VALUE) {
            throw new AssertionError("parseLongLine trả kết quả sai.");
        }
        rejects(() -> Stage1UtilityMenu.parseLongLine(null, "test"), "parseLongLine(null)");
        rejects(() -> Stage1UtilityMenu.parseLongLine("", "test"), "parseLongLine(empty)");
        rejects(() -> Stage1UtilityMenu.parseLongLine("12.5", "test"), "parseLongLine(decimal)");

        checkArray("mảng bình thường", new int[]{2, 4, 6}, Stage1UtilityMenu.parseIntArrayLine("2 4 6"));
        checkArray("mảng âm và khoảng trắng", new int[]{-3, -8, -1},
            Stage1UtilityMenu.parseIntArrayLine("  -3   -8\t-1  "));
        checkArray("mảng rỗng từ dòng trống", new int[]{}, Stage1UtilityMenu.parseIntArrayLine(""));
        checkArray("mảng rỗng từ khoảng trắng", new int[]{}, Stage1UtilityMenu.parseIntArrayLine("   "));
        rejects(() -> Stage1UtilityMenu.parseIntArrayLine(null), "parseIntArrayLine(null)");
        rejects(() -> Stage1UtilityMenu.parseIntArrayLine("1,2,3"), "parseIntArrayLine(comma)");
        rejects(() -> Stage1UtilityMenu.parseIntArrayLine("1 abc 3"), "parseIntArrayLine(text)");
        rejects(() -> Stage1UtilityMenu.parseIntArrayLine("2147483648"), "parseIntArrayLine(overflow)");
    }

    private static void testRunValidation() {
        rejects(() -> Stage1UtilityMenu.run(null, System.out), "run(null, out)");
        try (Scanner scanner = new Scanner("")) {
            rejects(() -> Stage1UtilityMenu.run(scanner, null), "run(input, null)");
        }
    }

    private static void testArrayImmutability() {
        int[] original = {5, -3, 9, 9, -8, 1};
        int[] snapshot = Arrays.copyOf(original, original.length);

        ArrayStatistics.min(original);
        ArrayStatistics.max(original);
        ArrayStatistics.average(original);
        ArrayStatistics.range(original);
        SecondLargestDistinct.formatResult(original);
        TwoSmallestDistinct.formatResult(original);
        int[] rotated = ArrayRightRotator.rotateRight(original, 2);
        int firstMaxIndex = TimedPractice.firstIndexOfMax(original);

        checkArray("Mọi chức năng mảng trong menu không được làm thay đổi mảng đầu vào", snapshot, original);
        checkArray("Kết quả xoay phải 2 bước phải khớp", new int[]{-8, 1, 5, -3, 9, 9}, rotated);
        if (firstMaxIndex != 2) {
            throw new AssertionError("firstIndexOfMax phải giữ chỉ số đầu tiên (2), nhận: " + firstMaxIndex);
        }
    }

    private static void testEdgeMenuSessions() {
        String immediateExit = runInProcess("0\n");
        if (immediateExit.contains("Lỗi:") || !immediateExit.endsWith(Stage1UtilityMenu.EXIT_MESSAGE + "\n")) {
            throw new AssertionError("Phiên thoát ngay bằng 0 không sạch:\n" + immediateExit);
        }

        String immediateEof = runInProcess("");
        if (!immediateEof.contains("Lỗi: Hết dữ liệu đầu vào trước khi chọn 0 hoặc exit để thoát.")
            || !immediateEof.endsWith(Stage1UtilityMenu.EXIT_MESSAGE + "\n")) {
            throw new AssertionError("Phiên EOF ngay ở menu không sạch:\n" + immediateEof);
        }

        String invalidGcd = runInProcess("2\n\n2\n1 2 3\n2\n48\nxyz\n0\n");
        long errorCount = invalidGcd.lines().filter(line -> line.startsWith("Lỗi:")).count();
        if (errorCount != 3 || !invalidGcd.endsWith(Stage1UtilityMenu.EXIT_MESSAGE + "\n")) {
            throw new AssertionError("Phiên nhập sai tham số GCD/LCM phải báo đúng 3 lỗi:\n" + invalidGcd);
        }
    }

    private static String runInProcess(String inputText) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(inputText.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputBuffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8);
             PrintStream out = new PrintStream(outputBuffer, true, StandardCharsets.UTF_8)) {
            Stage1UtilityMenu.run(scanner, out);
        }
        return outputBuffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static String executeCase(Case testCase) throws Exception {
        String javaBinary = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        Process process = new ProcessBuilder(
            javaBinary,
            "-Dfile.encoding=UTF-8",
            "-Dstdout.encoding=UTF-8",
            "-Dstderr.encoding=UTF-8",
            "-cp", System.getProperty("java.class.path"),
            "week4.saturday.Stage1UtilityMenu"
        ).start();

        try {
            var stdoutFuture = java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    return new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8)
                        .replace("\r\n", "\n");
                } catch (Exception exception) {
                    throw new RuntimeException(exception);
                }
            });
            var stderrFuture = java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    return new String(process.getErrorStream().readAllBytes(), StandardCharsets.UTF_8);
                } catch (Exception exception) {
                    throw new RuntimeException(exception);
                }
            });

            try (var stdin = process.getOutputStream()) {
                stdin.write(testCase.input().getBytes(StandardCharsets.UTF_8));
            }
            if (!process.waitFor(10, TimeUnit.SECONDS)) {
                throw new AssertionError(testCase.name() + " không kết thúc trong 10 giây.");
            }

            String stdout = stdoutFuture.get(5, TimeUnit.SECONDS);
            String stderr = stderrFuture.get(5, TimeUnit.SECONDS);

            require(process.exitValue() == 0 && stderr.isEmpty(), testCase,
                "Tiến trình thoát mã " + process.exitValue() + ", stderr: " + stderr);

            long menuCount = stdout.lines().filter(Stage1UtilityMenu.MENU_HEADER::equals).count();
            require(menuCount == testCase.expectedMenus(), testCase,
                "Sai số lần hiện menu (mong đợi " + testCase.expectedMenus() + ", thực tế " + menuCount + ").");

            long errorCount = stdout.lines().filter(line -> line.startsWith("Lỗi:")).count();
            require(errorCount == testCase.expectedErrors(), testCase,
                "Sai số thông báo lỗi (mong đợi " + testCase.expectedErrors() + ", thực tế " + errorCount + ").\n"
                    + stdout);

            for (String expectedLine : testCase.expectedLines()) {
                require(stdout.lines().anyMatch(expectedLine::equals), testCase,
                    "Thiếu dòng kết quả mong đợi: " + expectedLine + "\nOutput thực tế:\n" + stdout);
            }
            for (String forbiddenPrefix : testCase.forbiddenPrefixes()) {
                require(stdout.lines().noneMatch(line -> line.startsWith(forbiddenPrefix)), testCase,
                    "Xuất hiện dòng không mong đợi bắt đầu bằng: " + forbiddenPrefix + "\nOutput thực tế:\n" + stdout);
            }

            require(stdout.endsWith(Stage1UtilityMenu.EXIT_MESSAGE + "\n"), testCase,
                "Chưa kết thúc đúng bằng thông báo thoát.");
            long exitCount = stdout.lines().filter(Stage1UtilityMenu.EXIT_MESSAGE::equals).count();
            require(exitCount == 1, testCase,
                "Thông báo kết thúc phải xuất hiện đúng 1 lần (thực tế " + exitCount + ").");
            return stdout;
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

    private static void require(boolean condition, Case testCase, String message) {
        if (!condition) {
            throw new AssertionError(testCase.name() + ": " + message);
        }
    }
}
