package month1_syntax_brainstorm.month_project;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import month1_syntax_brainstorm.month_project.ArrayStatsCalculator.ArrayStats;
import month1_syntax_brainstorm.month_project.StringAnalyzer.StringAnalysis;

/**
 * Bộ kiểm thử tự động cho Dự án tháng 1 ({@link CliUtilityApp}):
 * <ul>
 *   <li>Kiểm thử đơn vị {@link ArithmeticCalculator}, {@link ArrayStatsCalculator},
 *       {@link StringAnalyzer} và các hàm parse của {@link CliUtilityApp}.</li>
 *   <li>Xác nhận bất biến mảng đầu vào và phân loại ký tự chuỗi.</li>
 *   <li>Chạy thực tế 18 bộ input/output đầu-cuối (mỗi ca trên một tiến trình Java độc lập),
 *       kiểm tra mã thoát {@code 0}, {@code stderr} rỗng, số lần hiện menu, số lỗi và từng dòng kết quả.</li>
 * </ul>
 */
public final class CliUtilityAppTest {
    private record TestCase(
        String name,
        String input,
        int expectedMenus,
        int expectedErrors,
        String[] expectedLines,
        String[] forbiddenPrefixes
    ) {
    }

    public static void main(String[] args) throws Exception {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        boolean dumpTranscript = args.length > 0 && "--dump".equals(args[0]);

        testArithmeticCalculator();
        testArrayStatsCalculator();
        testStringAnalyzer();
        testCliParsingAndEdgeSessions();

        TestCase[] cases = buildCases();
        for (TestCase testCase : cases) {
            String stdout = executeCase(testCase);
            if (dumpTranscript) {
                out.println("## " + testCase.name());
                out.println();
                out.println("### Input");
                out.println("```text");
                out.print(testCase.input());
                if (!testCase.input().isEmpty() && !testCase.input().endsWith("\n")) {
                    out.println();
                }
                out.println("```");
                out.println();
                out.println("### Output (stdout thực tế)");
                out.println("```text");
                out.print(stdout);
                out.println("```");
                out.println();
            } else {
                out.println("PASS: " + testCase.name());
            }
        }

        if (!dumpTranscript) {
            out.println("Đạt toàn bộ kiểm thử đơn vị và " + cases.length + "/" + cases.length
                + " bộ input/output đầu-cuối (mã thoát 0, stderr rỗng).");
        }
    }

    // =========================================================================
    // 1. KIỂM THỬ ĐƠN VỊ CÁC LỚP XỬ LÝ
    // =========================================================================

    private static void testArithmeticCalculator() {
        assertDoubleEquals(15.0, ArithmeticCalculator.calculate(10, "+", 5), "10 + 5");
        assertDoubleEquals(-15.0, ArithmeticCalculator.calculate(10, "-", 25), "10 - 25");
        assertDoubleEquals(50.0, ArithmeticCalculator.calculate(-12.5, "*", -4), "-12.5 * -4");
        assertDoubleEquals(-3.75, ArithmeticCalculator.calculate(-15, "/", 4), "-15 / 4");
        assertDoubleEquals(-1.0, ArithmeticCalculator.calculate(-7, "%", 3), "-7 % 3");
        assertDoubleEquals(-8.0, ArithmeticCalculator.calculate(-2, "^", 3), "(-2)^3");
        assertDoubleEquals(0.25, ArithmeticCalculator.calculate(2, "^", -2), "2^-2");
        assertDoubleEquals(1.0, ArithmeticCalculator.calculate(0, "^", 0), "0^0");
        assertDoubleEquals(3.0, ArithmeticCalculator.calculate(9, "^", 0.5), "9^0.5");
        assertEquals("0", ArithmeticCalculator.formatNumber(-0.0), "chuẩn hóa -0.0");
        assertEquals("15", ArithmeticCalculator.formatNumber(15.0), "định dạng số nguyên");
        assertEquals("-3.75", ArithmeticCalculator.formatNumber(-3.75), "định dạng số thập phân");

        assertThrows(ArithmeticException.class, () -> ArithmeticCalculator.calculate(10, "/", 0), "chia 0");
        assertThrows(ArithmeticException.class, () -> ArithmeticCalculator.calculate(10, "%", 0), "lấy dư 0");
        assertThrows(ArithmeticException.class, () -> ArithmeticCalculator.calculate(0, "^", -2), "0^-2");
        assertThrows(ArithmeticException.class, () -> ArithmeticCalculator.calculate(-4, "^", 0.5), "(-4)^0.5");
        assertThrows(ArithmeticException.class, () -> ArithmeticCalculator.calculate(1e308, "*", 10), "tràn double");
        assertThrows(IllegalArgumentException.class, () -> ArithmeticCalculator.calculate(Double.NaN, "+", 1), "NaN");
        assertThrows(IllegalArgumentException.class, () -> ArithmeticCalculator.calculate(1, "&", 2), "toán tử lạ");
        assertThrows(IllegalArgumentException.class, () -> ArithmeticCalculator.calculate(1, null, 2), "toán tử null");
    }

    private static void testArrayStatsCalculator() {
        // Mảng rỗng
        ArrayStats emptyStats = ArrayStatsCalculator.analyze(new int[0]);
        assertTrue(emptyStats.isEmpty(), "mảng rỗng isEmpty");
        assertEquals(0, emptyStats.count(), "mảng rỗng count");
        assertEquals(0L, emptyStats.sum(), "mảng rỗng sum");
        assertTrue(emptyStats.min() == null && emptyStats.max() == null
            && emptyStats.average() == null && emptyStats.range() == null, "mảng rỗng không có min/max/avg/range");
        assertEquals(0L, ArrayStatsCalculator.sum(new int[0]), "sum mảng rỗng");

        assertThrows(IllegalArgumentException.class, () -> ArrayStatsCalculator.min(new int[0]), "min rỗng");
        assertThrows(IllegalArgumentException.class, () -> ArrayStatsCalculator.max(new int[0]), "max rỗng");
        assertThrows(IllegalArgumentException.class, () -> ArrayStatsCalculator.average(new int[0]), "avg rỗng");
        assertThrows(IllegalArgumentException.class, () -> ArrayStatsCalculator.range(new int[0]), "range rỗng");
        assertThrows(IllegalArgumentException.class, () -> ArrayStatsCalculator.analyze(null), "analyze null");

        // Mảng toàn số âm & kiểm tra bất biến mảng gốc
        int[] negatives = {-10, -3, -25, -3};
        int[] snapshot = Arrays.copyOf(negatives, negatives.length);
        ArrayStats negStats = ArrayStatsCalculator.analyze(negatives);
        assertEquals(4, negStats.count(), "neg count");
        assertEquals(-41L, negStats.sum(), "neg sum");
        assertEquals(-25, negStats.min(), "neg min");
        assertEquals(-3, negStats.max(), "neg max");
        assertDoubleEquals(-10.25, negStats.average(), "neg avg");
        assertEquals(22L, negStats.range(), "neg range");
        assertEquals(4, negStats.negativeCount(), "neg negativeCount");
        assertEquals(0, negStats.zeroCount(), "neg zeroCount");
        assertEquals(0, negStats.positiveCount(), "neg positiveCount");
        assertEquals(1, negStats.evenCount(), "neg evenCount");
        assertEquals(3, negStats.oddCount(), "neg oddCount");
        assertTrue(Arrays.equals(snapshot, negatives), "không thay đổi mảng gốc");

        // Biên Integer.MIN_VALUE và Integer.MAX_VALUE không tràn int
        int[] extremes = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        ArrayStats extremeStats = ArrayStatsCalculator.analyze(extremes);
        assertEquals(-1L, extremeStats.sum(), "extreme sum");
        assertEquals(4294967295L, extremeStats.range(), "extreme range");
        assertDoubleEquals(-0.5, extremeStats.average(), "extreme avg");
    }

    private static void testStringAnalyzer() {
        // Chuỗi trống
        StringAnalysis empty = StringAnalyzer.analyze("");
        assertTrue(empty.isEmpty() && empty.isBlank(), "chuỗi trống");
        assertEquals(0, empty.length(), "empty length");
        assertEquals(0, empty.wordCount(), "empty words");
        assertEquals("", empty.normalized(), "empty normalized");
        assertEquals("", empty.reversed(), "empty reversed");
        assertTrue(empty.palindrome(), "empty palindrome");

        // Chuỗi toàn khoảng trắng
        StringAnalysis blank = StringAnalyzer.analyze("  \t  ");
        assertTrue(!blank.isEmpty() && blank.isBlank(), "chuỗi khoảng trắng");
        assertEquals(5, blank.length(), "blank length");
        assertEquals(0, blank.nonWhitespaceCount(), "blank nonWhitespace");
        assertEquals(0, blank.wordCount(), "blank words");
        assertEquals("", blank.normalized(), "blank normalized");
        assertTrue(blank.palindrome(), "blank palindrome");

        // Chuỗi bình thường + bất biến tổng ký tự không khoảng trắng
        StringAnalysis mixed = StringAnalyzer.analyze("  Java 25   is   fun!  ");
        assertEquals(23, mixed.length(), "mixed length");
        assertEquals(12, mixed.nonWhitespaceCount(), "mixed nonWhitespace");
        assertEquals(4, mixed.wordCount(), "mixed words");
        assertEquals(4, mixed.vowelCount(), "mixed vowels");
        assertEquals(5, mixed.consonantCount(), "mixed consonants");
        assertEquals(2, mixed.digitCount(), "mixed digits");
        assertEquals(1, mixed.otherCount(), "mixed others");
        assertEquals(mixed.nonWhitespaceCount(),
            mixed.vowelCount() + mixed.consonantCount() + mixed.digitCount() + mixed.otherCount(),
            "bất biến phân loại ký tự");
        assertEquals("Java 25 is fun!", mixed.normalized(), "mixed normalized");
        assertEquals("  !nuf   si   52 avaJ  ", mixed.reversed(), "mixed reversed");
        assertTrue(!mixed.palindrome(), "mixed not palindrome");

        // Palindrome có khoảng trắng & hoa/thường
        assertTrue(StringAnalyzer.isPalindrome("Never odd or even"), "palindrome ASCII");
        assertTrue(StringAnalyzer.isPalindrome("À á à"), "palindrome Unicode");
        assertTrue(!StringAnalyzer.isPalindrome("Hello"), "not palindrome");
        assertThrows(IllegalArgumentException.class, () -> StringAnalyzer.analyze(null), "analyze null");
    }

    private static void testCliParsingAndEdgeSessions() {
        assertEquals(-42, CliUtilityApp.parseInt(" -42 ", "x"), "parseInt âm");
        assertDoubleEquals(-3.5, CliUtilityApp.parseDouble(" -3.5 ", "x"), "parseDouble âm");
        assertTrue(Arrays.equals(new int[0], CliUtilityApp.parseIntArray("   ")), "parseIntArray rỗng");
        assertTrue(Arrays.equals(new int[]{-1, 0, 2}, CliUtilityApp.parseIntArray(" -1   0 2 ")), "parseIntArray");

        assertThrows(IllegalArgumentException.class, () -> CliUtilityApp.parseInt("abc", "x"), "parseInt chữ");
        assertThrows(IllegalArgumentException.class, () -> CliUtilityApp.parseInt("2147483648", "x"), "parseInt tràn");
        assertThrows(IllegalArgumentException.class, () -> CliUtilityApp.parseDouble("NaN", "x"), "parseDouble NaN");
        assertThrows(IllegalArgumentException.class, () -> CliUtilityApp.parseDouble("Infinity", "x"), "parseDouble Inf");
        assertThrows(IllegalArgumentException.class, () -> CliUtilityApp.parseIntArray("1,2,3"), "parseIntArray dấu phẩy");
        assertThrows(IllegalArgumentException.class, () -> CliUtilityApp.run(null, System.out), "run null scanner");
        assertThrows(IllegalArgumentException.class,
            () -> CliUtilityApp.run(new Scanner(""), null), "run null out");

        // EOF ngay tại menu
        String eofAtMenu = runInProcess("");
        assertTrue(eofAtMenu.contains("Lỗi: Hết dữ liệu đầu vào trước khi chọn 0 hoặc exit để thoát."),
            "EOF ngay tại menu");
        assertTrue(eofAtMenu.contains(CliUtilityApp.EXIT_MESSAGE), "EOF tại menu vẫn kết thúc sạch");
    }

    private static String runInProcess(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(in, StandardCharsets.UTF_8);
             PrintStream ps = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            CliUtilityApp.run(scanner, ps);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    // =========================================================================
    // 2. 18 BỘ INPUT/OUTPUT ĐẦU-CUỐI
    // =========================================================================

    private static TestCase[] buildCases() {
        return new TestCase[]{
            new TestCase(
                "Ca 1 - Máy tính số học: các phép toán cơ bản (+, -, *, /)",
                "1\n10 + 5\n1\n10 - 25\n1\n3.5 * 2\n1\n15 / 4\n0\n",
                5, 0,
                new String[]{
                    "Kết quả: 10 + 5 = 15",
                    "Kết quả: 10 - 25 = -15",
                    "Kết quả: 3.5 * 2 = 7",
                    "Kết quả: 15 / 4 = 3.75"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 2 - Máy tính số học: số âm, chia lấy dư (%) và lũy thừa (^)",
                "1\n-12.5 * -4\n1\n-7 % 3\n1\n-2 ^ 3\n1\n2 ^ -2\n1\n0 ^ 0\n0\n",
                6, 0,
                new String[]{
                    "Kết quả: -12.5 * -4 = 50",
                    "Kết quả: -7 % 3 = -1",
                    "Kết quả: -2 ^ 3 = -8",
                    "Kết quả: 2 ^ -2 = 0.25",
                    "Kết quả: 0 ^ 0 = 1"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 3 - Máy tính số học: biên toán học (chia 0, lấy dư 0, 0 mũ âm, căn số âm, tràn số)",
                "1\n10 / 0\n1\n10 % 0\n1\n0 ^ -2\n1\n-4 ^ 0.5\n1\n1e308 * 10\n0\n",
                6, 5,
                new String[]{
                    "Lỗi: Không thể chia cho 0.",
                    "Lỗi: Không thể chia lấy dư cho 0.",
                    "Lỗi: Không thể tính 0 lũy thừa số âm (chia cho 0).",
                    "Lỗi: Không thể tính lũy thừa số mũ không nguyên cho cơ số âm trong tập số thực.",
                    "Lỗi: Kết quả vượt quá phạm vi biểu diễn số thực."
                },
                new String[]{"Kết quả:"}
            ),
            new TestCase(
                "Ca 4 - Máy tính số học: nhập sai định dạng biểu thức rồi phục hồi tính đúng",
                "1\n\n1\n10 +\n1\n1 + 2 + 3\n1\nabc + 2\n1\n10 & 2\n1\nNaN + 1\n1\n8 * 9\n0\n",
                8, 6,
                new String[]{
                    "Lỗi: Chưa nhập biểu thức cần tính.",
                    "Lỗi: Biểu thức phải gồm đúng 3 phần cách nhau bằng dấu cách: <số1> <phép_toán> <số2>.",
                    "Lỗi: Giá trị không phải số hợp lệ cho số thứ nhất: \"abc\".",
                    "Lỗi: Toán tử không hỗ trợ: \"&\". Chỉ hỗ trợ: +, -, *, /, %, ^.",
                    "Lỗi: Giá trị phải là số thực hữu hạn cho số thứ nhất: \"NaN\".",
                    "Kết quả: 8 * 9 = 72"
                },
                new String[]{}
            ),
            new TestCase(
                "Ca 5 - Thống kê mảng: mảng số dương thông thường",
                "2\n2 4 6 8 10\n0\n",
                2, 0,
                new String[]{
                    "Mảng: [2, 4, 6, 8, 10]",
                    "Số phần tử: 5 | Tổng: 30 | Trung bình: 6",
                    "Nhỏ nhất (min): 2 | Lớn nhất (max): 10 | Biên độ (range): 8",
                    "Phân loại dấu: 0 âm, 0 bằng 0, 5 dương | Chẵn/lẻ: 5 chẵn, 0 lẻ"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 6 - Thống kê mảng: mảng toàn số âm (tránh lỗi khởi tạo max = 0)",
                "2\n-10 -3 -25 -3\n0\n",
                2, 0,
                new String[]{
                    "Mảng: [-10, -3, -25, -3]",
                    "Số phần tử: 4 | Tổng: -41 | Trung bình: -10.25",
                    "Nhỏ nhất (min): -25 | Lớn nhất (max): -3 | Biên độ (range): 22",
                    "Phân loại dấu: 4 âm, 0 bằng 0, 0 dương | Chẵn/lẻ: 1 chẵn, 3 lẻ"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 7 - Thống kê mảng: xử lý mảng rỗng (dòng trống và dòng chỉ có dấu cách)",
                "2\n\n2\n    \n0\n",
                3, 0,
                new String[]{
                    "Mảng: []",
                    "Mảng rỗng (0 phần tử): không có giá trị min, max, trung bình và biên độ."
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 8 - Thống kê mảng: mảng 1 phần tử âm, toàn số 0 và toàn phần tử trùng nhau",
                "2\n-7\n2\n0 0 0\n2\n5 5 5\n0\n",
                4, 0,
                new String[]{
                    "Mảng: [-7]",
                    "Số phần tử: 1 | Tổng: -7 | Trung bình: -7",
                    "Nhỏ nhất (min): -7 | Lớn nhất (max): -7 | Biên độ (range): 0",
                    "Mảng: [0, 0, 0]",
                    "Phân loại dấu: 0 âm, 3 bằng 0, 0 dương | Chẵn/lẻ: 3 chẵn, 0 lẻ",
                    "Mảng: [5, 5, 5]",
                    "Phân loại dấu: 0 âm, 0 bằng 0, 3 dương | Chẵn/lẻ: 0 chẵn, 3 lẻ"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 9 - Thống kê mảng: biên Integer.MIN_VALUE và Integer.MAX_VALUE không tràn int",
                "2\n-2147483648 2147483647\n2\n2147483647 2147483647\n0\n",
                3, 0,
                new String[]{
                    "Mảng: [-2147483648, 2147483647]",
                    "Số phần tử: 2 | Tổng: -1 | Trung bình: -0.5",
                    "Nhỏ nhất (min): -2147483648 | Lớn nhất (max): 2147483647 | Biên độ (range): 4294967295",
                    "Mảng: [2147483647, 2147483647]",
                    "Số phần tử: 2 | Tổng: 4294967294 | Trung bình: 2147483647"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 10 - Thống kê mảng: nhập sai định dạng (dấu phẩy, chữ, số thực, tràn int) rồi phục hồi",
                "2\n1,2,3\n2\n10 abc 20\n2\n3.14\n2\n2147483648\n2\n-5 0 5\n0\n",
                6, 4,
                new String[]{
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"1,2,3\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"abc\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"3.14\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho phần tử mảng: \"2147483648\".",
                    "Mảng: [-5, 0, 5]",
                    "Phân loại dấu: 1 âm, 1 bằng 0, 1 dương | Chẵn/lẻ: 1 chẵn, 2 lẻ"
                },
                new String[]{}
            ),
            new TestCase(
                "Ca 11 - Phân tích chuỗi: chuỗi có nhiều khoảng trắng, chữ số và dấu câu",
                "3\n  Java 25   is   fun!  \n0\n",
                2, 0,
                new String[]{
                    "Chuỗi gốc: \"  Java 25   is   fun!  \"",
                    "Độ dài: 23 | Ký tự không khoảng trắng: 12 | Số từ: 4",
                    "Nguyên âm (a,e,i,o,u): 4 | Phụ âm (ASCII): 5 | Chữ số: 2 | Ký tự khác: 1",
                    "Chuẩn hóa khoảng trắng: \"Java 25 is fun!\"",
                    "Chuỗi đảo ngược: \"  !nuf   si   52 avaJ  \"",
                    "Đối xứng (palindrome, bỏ khoảng trắng): false"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 12 - Phân tích chuỗi: xử lý chuỗi trống (nhấn Enter ngay)",
                "3\n\n0\n",
                2, 0,
                new String[]{
                    "Chuỗi gốc: \"\" (chuỗi trống)",
                    "Độ dài: 0 | Ký tự không khoảng trắng: 0 | Số từ: 0",
                    "Nguyên âm (a,e,i,o,u): 0 | Phụ âm (ASCII): 0 | Chữ số: 0 | Ký tự khác: 0",
                    "Chuẩn hóa khoảng trắng: \"\"",
                    "Chuỗi đảo ngược: \"\"",
                    "Đối xứng (palindrome, bỏ khoảng trắng): true"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 13 - Phân tích chuỗi: chuỗi chỉ gồm khoảng trắng và ký tự tab",
                "3\n   \t  \n0\n",
                2, 0,
                new String[]{
                    "Chuỗi gốc: \"   \t  \" (chỉ gồm khoảng trắng)",
                    "Độ dài: 6 | Ký tự không khoảng trắng: 0 | Số từ: 0",
                    "Chuẩn hóa khoảng trắng: \"\"",
                    "Đối xứng (palindrome, bỏ khoảng trắng): true"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 14 - Phân tích chuỗi: kiểm tra Palindrome (có khoảng trắng, hoa/thường, 1 ký tự, không đối xứng)",
                "3\nNever odd or even\n3\nMadam\n3\na\n3\nHello World\n0\n",
                5, 0,
                new String[]{
                    "Chuỗi gốc: \"Never odd or even\"",
                    "Đối xứng (palindrome, bỏ khoảng trắng): true",
                    "Chuỗi gốc: \"Madam\"",
                    "Chuỗi gốc: \"a\"",
                    "Chuỗi gốc: \"Hello World\"",
                    "Đối xứng (palindrome, bỏ khoảng trắng): false"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 15 - Phân tích chuỗi: chuỗi tiếng Việt Unicode và ký hiệu đặc biệt",
                "3\nXin chào 2026!\n3\nÀ á à\n0\n",
                3, 0,
                new String[]{
                    "Chuỗi gốc: \"Xin chào 2026!\"",
                    "Độ dài: 14 | Ký tự không khoảng trắng: 12 | Số từ: 3",
                    "Nguyên âm (a,e,i,o,u): 2 | Phụ âm (ASCII): 4 | Chữ số: 4 | Ký tự khác: 2",
                    "Chuỗi gốc: \"À á à\"",
                    "Đối xứng (palindrome, bỏ khoảng trắng): true"
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 16 - Điều khiển menu: nhập sai lựa chọn liên tiếp rồi khôi phục và thoát bằng 0",
                "abc\n\n-1\n9\n999999999999\n1\n6 * 7\n0\n",
                7, 5,
                new String[]{
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: \"abc\". Hãy nhập 0, 1, 2, 3 hoặc \"exit\".",
                    "Lỗi: Chưa nhập lựa chọn menu. Hãy nhập 0, 1, 2, 3 hoặc \"exit\".",
                    "Lỗi: Lựa chọn -1 không hợp lệ. Hãy nhập 0, 1, 2, 3 hoặc \"exit\".",
                    "Lỗi: Lựa chọn 9 không hợp lệ. Hãy nhập 0, 1, 2, 3 hoặc \"exit\".",
                    "Lỗi: Giá trị không phải số nguyên int hợp lệ cho lựa chọn menu: \"999999999999\". Hãy nhập 0, 1, 2, 3 hoặc \"exit\".",
                    "Kết quả: 6 * 7 = 42"
                },
                new String[]{}
            ),
            new TestCase(
                "Ca 17 - Điều khiển menu: chạy liên hoàn cả 3 tiện ích (không vướng '\\n') và thoát bằng EXIT",
                "1\n20 / 8\n2\n-4 0 4 8\n3\n  Java CLI  \n  EXIT  \n",
                4, 0,
                new String[]{
                    "Kết quả: 20 / 8 = 2.5",
                    "Mảng: [-4, 0, 4, 8]",
                    "Số phần tử: 4 | Tổng: 8 | Trung bình: 2",
                    "Chuẩn hóa khoảng trắng: \"Java CLI\""
                },
                new String[]{"Lỗi:"}
            ),
            new TestCase(
                "Ca 18 - Điều khiển menu: hết dữ liệu đột ngột (EOF) giữa thao tác không làm crash",
                "1\n",
                1, 1,
                new String[]{
                    "Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác."
                },
                new String[]{"Kết quả:"}
            )
        };
    }

    private static String executeCase(TestCase testCase) throws Exception {
        String javaBin = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        String classpath = System.getProperty("java.class.path");

        ProcessBuilder builder = new ProcessBuilder(
            javaBin,
            "-Dfile.encoding=UTF-8",
            "-Dstdout.encoding=UTF-8",
            "-Dstderr.encoding=UTF-8",
            "-cp",
            classpath,
            CliUtilityApp.class.getName()
        );

        Process process = builder.start();
        try (OutputStream stdin = process.getOutputStream()) {
            stdin.write(testCase.input().getBytes(StandardCharsets.UTF_8));
            stdin.flush();
        }

        CompletableFuture<String> stdoutFuture = CompletableFuture.supplyAsync(
            () -> readAllUtf8(process.getInputStream()));
        CompletableFuture<String> stderrFuture = CompletableFuture.supplyAsync(
            () -> readAllUtf8(process.getErrorStream()));

        boolean finished = process.waitFor(10, TimeUnit.SECONDS);
        if (!finished) {
            process.destroyForcibly();
            throw new AssertionError("Quá thời gian chờ ở: " + testCase.name());
        }

        String stdout = stdoutFuture.get(5, TimeUnit.SECONDS).replace("\r\n", "\n");
        String stderr = stderrFuture.get(5, TimeUnit.SECONDS);

        if (process.exitValue() != 0) {
            throw new AssertionError("Mã thoát != 0 ở " + testCase.name()
                + ": " + process.exitValue() + "\nstderr: " + stderr);
        }
        if (!stderr.isEmpty()) {
            throw new AssertionError("stderr không rỗng ở " + testCase.name() + ":\n" + stderr);
        }

        String[] lines = stdout.split("\n");
        int menuCount = countExactLine(lines, CliUtilityApp.MENU_HEADER);
        int errorCount = countLinesWithPrefix(lines, "Lỗi:");
        int exitCount = countExactLine(lines, CliUtilityApp.EXIT_MESSAGE);

        assertEquals(testCase.expectedMenus(), menuCount, testCase.name() + " (số lần hiện menu)");
        assertEquals(testCase.expectedErrors(), errorCount, testCase.name() + " (số dòng lỗi)");
        assertEquals(1, exitCount, testCase.name() + " (số dòng kết thúc)");

        for (String expectedLine : testCase.expectedLines()) {
            if (!containsExactLine(lines, expectedLine)) {
                throw new AssertionError("Thiếu dòng mong đợi ở " + testCase.name()
                    + ":\n  Mong đợi: " + expectedLine + "\n  Thực tế:\n" + stdout);
            }
        }
        for (String forbidden : testCase.forbiddenPrefixes()) {
            if (countLinesWithPrefix(lines, forbidden) > 0) {
                throw new AssertionError("Xuất hiện tiền tố cấm \"" + forbidden + "\" ở "
                    + testCase.name() + ":\n" + stdout);
            }
        }
        return stdout;
    }

    private static String readAllUtf8(InputStream stream) {
        try (InputStream in = stream) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static int countExactLine(String[] lines, String target) {
        int count = 0;
        for (String line : lines) {
            if (target.equals(line)) {
                count++;
            }
        }
        return count;
    }

    private static int countLinesWithPrefix(String[] lines, String prefix) {
        int count = 0;
        for (String line : lines) {
            if (line.startsWith(prefix)) {
                count++;
            }
        }
        return count;
    }

    private static boolean containsExactLine(String[] lines, String target) {
        return countExactLine(lines, target) > 0;
    }

    // =========================================================================
    // 3. CÁC HÀM KHẲNG ĐỊNH ĐƠN GIẢN
    // =========================================================================

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Kiểm tra thất bại: " + message);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " -> mong đợi: " + expected + ", thực tế: " + actual);
        }
    }

    private static void assertDoubleEquals(double expected, double actual, String message) {
        if (Math.abs(expected - actual) > 1e-9) {
            throw new AssertionError(message + " -> mong đợi: " + expected + ", thực tế: " + actual);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String message) {
        try {
            action.run();
        } catch (Throwable thrown) {
            if (expectedType.isInstance(thrown)) {
                return;
            }
            throw new AssertionError(message + " -> mong đợi ngoại lệ " + expectedType.getSimpleName()
                + ", nhưng nhận được: " + thrown.getClass().getSimpleName());
        }
        throw new AssertionError(message + " -> mong đợi ngoại lệ " + expectedType.getSimpleName()
            + ", nhưng không ném ra ngoại lệ.");
    }
}
