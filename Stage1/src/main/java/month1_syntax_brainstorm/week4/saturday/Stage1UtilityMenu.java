package month1_syntax_brainstorm.week4.saturday;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;
import month1_syntax_brainstorm.week2.thursday.EuclideanGcd;
import month1_syntax_brainstorm.week2.thursday.LeastCommonMultiple;
import month1_syntax_brainstorm.week2.wednesday.PrimeNumbers;
import month1_syntax_brainstorm.week3.monday.ArrayStatistics;
import month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer;
import month1_syntax_brainstorm.week4.friday.TimedPractice;
import month1_syntax_brainstorm.week4.monday.SecondLargestDistinct;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct;
import month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer.NormalizationResult;
import month1_syntax_brainstorm.week4.wednesday.WordLimiter;

/**
 * Menu dòng lệnh chốt tổng hợp Stage 1 (Tuần 4 – Thứ Bảy), gồm 3 nhóm chức năng:
 * <ol>
 *   <li><b>Số học:</b> kiểm tra số nguyên tố, tìm ƯCLN/BCNN (GCD/LCM), tính tổng số chẵn {@code 1..n}.</li>
 *   <li><b>Mảng số nguyên:</b> thống kê {@code min/max/avg/range}, tìm lớn thứ hai và hai số nhỏ nhất
 *       phân biệt, xoay phải {@code k} bước, tìm chỉ số đầu tiên của phần tử lớn nhất.</li>
 *   <li><b>Chuỗi:</b> chuẩn hóa khoảng trắng &amp; đếm từ, giới hạn {@code n} từ đầu, phân tích chuỗi ASCII
 *       (đếm nguyên âm và kiểm tra palindrome).</li>
 * </ol>
 *
 * <p><b>Tổ chức trách nhiệm rõ ràng:</b> lớp này chỉ đảm nhiệm điều phối vòng lặp menu, đọc trọn từng dòng
 * bằng {@link Scanner#nextLine()} (tránh lỗi tồn đọng ký tự xuống dòng {@code '\n'}), phân tích/kiểm tra
 * dữ liệu nhập và định dạng đầu ra; toàn bộ thuật toán tính toán được ủy quyền trực tiếp cho các lớp đã kiểm
 * thử của Tuần 2–4.</p>
 */
public class Stage1UtilityMenu {
    public static final int OPTION_EXIT = 0;

    // Nhóm 1: Số học
    public static final int OPTION_PRIME = 1;
    public static final int OPTION_GCD_LCM = 2;
    public static final int OPTION_SUM_EVEN = 3;

    // Nhóm 2: Mảng số nguyên
    public static final int OPTION_ARRAY_STATS = 4;
    public static final int OPTION_DISTINCT_EXTREMES = 5;
    public static final int OPTION_ROTATE_RIGHT = 6;
    public static final int OPTION_FIRST_INDEX_OF_MAX = 7;

    // Nhóm 3: Chuỗi
    public static final int OPTION_NORMALIZE_TEXT = 8;
    public static final int OPTION_LIMIT_WORDS = 9;
    public static final int OPTION_ASCII_ANALYSIS = 10;

    public static final String COMMAND_HELP = "help";
    public static final String COMMAND_EXIT = "exit";
    public static final String MENU_HEADER = "=== MENU TIỆN ÍCH STAGE 1 (SỐ HỌC - MẢNG - CHUỖI) ===";
    public static final String EXIT_MESSAGE = "Kết thúc chương trình.";

    public static void main(String[] args) {
        PrintStream utf8Out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            run(input, utf8Out);
        }
    }

    // =========================================================================
    // 1. VÒNG LẶP ĐIỀU KHIỂN VÀ PHÂN PHỐI LỰA CHỌN
    // =========================================================================

    /**
     * Chạy vòng lặp menu cho tới khi người dùng chọn {@code 0}, nhập {@code exit}
     * hoặc luồng đầu vào kết thúc (EOF).
     *
     * @param input luồng đọc dữ liệu đầu vào theo từng dòng
     * @param out luồng ghi menu, thông báo lỗi và kết quả
     * @throws IllegalArgumentException nếu {@code input} hoặc {@code out} là {@code null}
     */
    public static void run(Scanner input, PrintStream out) {
        if (input == null || out == null) {
            throw new IllegalArgumentException("Scanner và PrintStream không được null.");
        }

        try {
            while (true) {
                showMenu(out);
                if (!input.hasNextLine()) {
                    out.println("Lỗi: Hết dữ liệu đầu vào trước khi chọn 0 hoặc exit để thoát.");
                    break;
                }

                String rawChoice = input.nextLine().trim();
                if (isExitCommand(rawChoice)) {
                    break;
                }
                if (isHelpCommand(rawChoice)) {
                    showHelp(out);
                    continue;
                }

                int choice;
                try {
                    choice = parseIntLine(rawChoice, "lựa chọn menu");
                } catch (IllegalArgumentException exception) {
                    out.println("Lỗi: " + exception.getMessage()
                        + " Hãy nhập số 0-10, \"help\" hoặc \"exit\".");
                    continue;
                }

                if (choice == OPTION_EXIT) {
                    break;
                }

                try {
                    dispatchChoice(choice, input, out);
                } catch (IllegalArgumentException | ArithmeticException exception) {
                    out.println("Lỗi: " + exception.getMessage());
                }
            }
        } catch (NoSuchElementException exception) {
            out.println("Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.");
        }

        out.println(EXIT_MESSAGE);
    }

    private static boolean isExitCommand(String rawChoice) {
        return COMMAND_EXIT.equalsIgnoreCase(rawChoice);
    }

    private static boolean isHelpCommand(String rawChoice) {
        return COMMAND_HELP.equalsIgnoreCase(rawChoice);
    }

    private static void dispatchChoice(int choice, Scanner input, PrintStream out) {
        switch (choice) {
            // Nhóm 1: Số học
            case OPTION_PRIME -> handlePrimeCheck(input, out);
            case OPTION_GCD_LCM -> handleGcdLcm(input, out);
            case OPTION_SUM_EVEN -> handleSumEven(input, out);
            // Nhóm 2: Mảng số nguyên
            case OPTION_ARRAY_STATS -> handleArrayStats(input, out);
            case OPTION_DISTINCT_EXTREMES -> handleDistinctExtremes(input, out);
            case OPTION_ROTATE_RIGHT -> handleRotateRight(input, out);
            case OPTION_FIRST_INDEX_OF_MAX -> handleFirstIndexOfMax(input, out);
            // Nhóm 3: Chuỗi
            case OPTION_NORMALIZE_TEXT -> handleNormalizeText(input, out);
            case OPTION_LIMIT_WORDS -> handleLimitWords(input, out);
            case OPTION_ASCII_ANALYSIS -> handleAsciiAnalysis(input, out);
            default -> out.println("Lỗi: Lựa chọn " + choice
                + " không tồn tại. Hãy nhập số 0-10, \"help\" hoặc \"exit\".");
        }
    }

    // =========================================================================
    // 2. BỘ PHÂN TÍCH VÀ KIỂM TRA ĐẦU VÀO (PARSING HELPERS)
    // =========================================================================

    /**
     * Parse một dòng văn bản thành số nguyên {@code int}.
     *
     * @param line dòng nhập cần chuyển đổi
     * @param fieldName tên trường để đưa vào thông báo lỗi
     * @return giá trị {@code int} hợp lệ
     * @throws IllegalArgumentException nếu {@code line} là {@code null}, rỗng hoặc không phải {@code int}
     */
    public static int parseIntLine(String line, String fieldName) {
        if (line == null) {
            throw new IllegalArgumentException("Dòng nhập " + fieldName + " không được null.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập " + fieldName + ".");
        }
        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                "Giá trị không phải số nguyên int hợp lệ cho " + fieldName + ": \"" + trimmed + "\".");
        }
    }

    /**
     * Parse một dòng hoặc token văn bản thành số nguyên {@code long}.
     *
     * @param line dòng/token cần chuyển đổi
     * @param fieldName tên trường để đưa vào thông báo lỗi
     * @return giá trị {@code long} hợp lệ
     * @throws IllegalArgumentException nếu {@code line} là {@code null}, rỗng hoặc không phải {@code long}
     */
    public static long parseLongLine(String line, String fieldName) {
        if (line == null) {
            throw new IllegalArgumentException("Dòng nhập " + fieldName + " không được null.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập " + fieldName + ".");
        }
        try {
            return Long.parseLong(trimmed);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                "Giá trị không phải số nguyên long hợp lệ cho " + fieldName + ": \"" + trimmed + "\".");
        }
    }

    /**
     * Chuyển một dòng các số nguyên cách nhau bằng khoảng trắng thành mảng {@code int[]}.
     * Dòng rỗng hoặc chỉ chứa khoảng trắng biểu thị mảng rỗng {@code []}.
     *
     * @param line dòng nhập mảng
     * @return mảng {@code int[]} tương ứng
     * @throws IllegalArgumentException nếu {@code line} là {@code null} hoặc có phần tử không phải {@code int}
     */
    public static int[] parseIntArrayLine(String line) {
        if (line == null) {
            throw new IllegalArgumentException("Dòng nhập mảng không được null.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }

        String[] tokens = trimmed.split("\\s+");
        int[] numbers = new int[tokens.length];
        for (int index = 0; index < tokens.length; index++) {
            numbers[index] = parseIntLine(tokens[index], "phần tử mảng");
        }
        return numbers;
    }

    /**
     * Đọc hai số nguyên {@code long} từ một dòng (cách nhau bằng khoảng trắng)
     * hoặc từ hai dòng liên tiếp.
     */
    private static long[] readTwoLongs(Scanner input, PrintStream out, String prompt) {
        String firstLine = readRequiredLine(input, out, prompt).trim();
        if (firstLine.isEmpty()) {
            throw new IllegalArgumentException("Cần nhập hai số nguyên long a và b (không được để trống).");
        }

        String[] firstTokens = firstLine.split("\\s+");
        if (firstTokens.length > 2) {
            throw new IllegalArgumentException("Cần nhập đúng hai số nguyên long a và b.");
        }

        long first = parseLongLine(firstTokens[0], "a");
        long second;
        if (firstTokens.length == 2) {
            second = parseLongLine(firstTokens[1], "b");
        } else {
            String secondLine = readRequiredLine(input, out, "Nhập số nguyên long thứ hai b (>= 0): ");
            second = parseLongLine(secondLine, "b");
        }
        return new long[]{first, second};
    }

    private static String readRequiredLine(Scanner input, PrintStream out, String prompt) {
        out.println(prompt);
        if (!input.hasNextLine()) {
            throw new NoSuchElementException("Thiếu dòng dữ liệu cho: " + prompt);
        }
        return input.nextLine();
    }

    // =========================================================================
    // 3. NHÓM 1 – XỬ LÝ SỐ HỌC (ARITHMETIC HANDLERS)
    // =========================================================================

    private static void handlePrimeCheck(Scanner input, PrintStream out) {
        int n = parseIntLine(
            readRequiredLine(input, out,
                "Nhập số nguyên int n (-2147483648 đến 2147483647; n < 2 trả false):"),
            "n");
        out.println("Kết quả isPrime(" + n + ") = " + PrimeNumbers.isPrime(n));
    }

    private static void handleGcdLcm(Scanner input, PrintStream out) {
        long[] pair = readTwoLongs(input, out,
            "Nhập hai số nguyên long không âm a và b (cùng dòng cách nhau bằng dấu cách hoặc 2 dòng):");
        long a = pair[0];
        long b = pair[1];

        long gcdValue = EuclideanGcd.gcd(a, b);
        out.println("Kết quả gcd(" + a + ", " + b + ") = " + gcdValue);
        try {
            long lcmValue = LeastCommonMultiple.lcm(a, b);
            out.println("Kết quả lcm(" + a + ", " + b + ") = " + lcmValue);
        } catch (ArithmeticException exception) {
            out.println("Lỗi: BCNN lcm(" + a + ", " + b + ") vượt quá Long.MAX_VALUE.");
        }
    }

    private static void handleSumEven(Scanner input, PrintStream out) {
        int n = parseIntLine(
            readRequiredLine(input, out, "Nhập số nguyên không âm n (>= 0) để tính tổng số chẵn 1..n:"),
            "n");
        long sum = TimedPractice.sumEvenUpTo(n);
        out.println("Tổng các số chẵn trong đoạn 1.." + n + " = " + sum);
    }

    // =========================================================================
    // 4. NHÓM 2 – XỬ LÝ MẢNG SỐ NGUYÊN (ARRAY HANDLERS)
    // =========================================================================

    private static void handleArrayStats(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readRequiredLine(input, out,
            "Nhập mảng số nguyên int (>= 1 phần tử, cách nhau bằng dấu cách):"));
        int min = ArrayStatistics.min(numbers);
        int max = ArrayStatistics.max(numbers);
        double avg = ArrayStatistics.average(numbers);
        long range = ArrayStatistics.range(numbers);
        out.println("Thống kê mảng " + Arrays.toString(numbers)
            + " -> min = " + min + ", max = " + max + ", avg = " + avg + ", range = " + range);
    }

    private static void handleDistinctExtremes(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readRequiredLine(input, out,
            "Nhập mảng số nguyên int (cách nhau bằng dấu cách, để trống cho mảng rỗng):"));
        String secondLargest = SecondLargestDistinct.formatResult(numbers);
        String twoSmallest = TwoSmallestDistinct.formatResult(numbers);
        out.println("Mảng " + Arrays.toString(numbers)
            + " -> lớn thứ hai phân biệt: " + secondLargest
            + " | hai nhỏ nhất phân biệt: " + twoSmallest);
    }

    private static void handleRotateRight(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readRequiredLine(input, out,
            "Nhập mảng số nguyên int (cách nhau bằng dấu cách, để trống cho mảng rỗng):"));
        int k = parseIntLine(
            readRequiredLine(input, out, "Nhập số bước xoay phải k (>= 0):"),
            "k");
        int[] rotated = ArrayRightRotator.rotateRight(numbers, k);
        out.println("Mảng sau khi xoay phải " + k + " bước: " + Arrays.toString(rotated));
    }

    private static void handleFirstIndexOfMax(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readRequiredLine(input, out,
            "Nhập mảng số nguyên int (cách nhau bằng dấu cách, để trống cho mảng rỗng):"));
        int index = TimedPractice.firstIndexOfMax(numbers);
        if (index == -1) {
            out.println("Chỉ số đầu tiên của phần tử lớn nhất: -1 (mảng rỗng)");
        } else {
            out.println("Chỉ số đầu tiên của phần tử lớn nhất trong " + Arrays.toString(numbers)
                + ": " + index + " (giá trị = " + numbers[index] + ")");
        }
    }

    // =========================================================================
    // 5. NHÓM 3 – XỬ LÝ CHUỖI (STRING HANDLERS)
    // =========================================================================

    private static void handleNormalizeText(Scanner input, PrintStream out) {
        String text = readRequiredLine(input, out, "Nhập chuỗi cần chuẩn hóa khoảng trắng:");
        NormalizationResult result = WhitespaceNormalizer.normalizeAndCount(text);
        out.println("Chuỗi chuẩn hóa: '" + result.normalized() + "' (" + result.wordCount() + " từ)");
    }

    private static void handleLimitWords(Scanner input, PrintStream out) {
        String text = readRequiredLine(input, out, "Nhập chuỗi cần giới hạn từ:");
        int maxWords = parseIntLine(
            readRequiredLine(input, out, "Nhập số từ tối đa n (>= 0):"),
            "n");
        String limited = WordLimiter.limitWords(text, maxWords);
        out.println("Kết quả giới hạn " + maxWords + " từ: '" + limited + "'");
    }

    private static void handleAsciiAnalysis(Scanner input, PrintStream out) {
        String text = readRequiredLine(input, out,
            "Nhập chuỗi ASCII (mã 0..127) để đếm nguyên âm và kiểm tra palindrome:");
        int vowelCount = AsciiTextAnalyzer.countVowels(text);
        boolean palindrome = AsciiTextAnalyzer.isPalindrome(text);
        out.println("Phân tích ASCII \"" + text + "\" -> nguyên âm: " + vowelCount
            + ", palindrome: " + palindrome);
    }

    // =========================================================================
    // 6. HIỂN THỊ MENU VÀ HƯỚNG DẪN (UI DISPLAY)
    // =========================================================================

    private static void showMenu(PrintStream out) {
        out.println(MENU_HEADER);
        out.println("[Nhóm 1: Số học]");
        out.println("  1. Kiểm tra số nguyên tố (isPrime)");
        out.println("  2. Tìm ƯCLN và BCNN (GCD / LCM)");
        out.println("  3. Tính tổng các số chẵn trong đoạn 1..n");
        out.println("[Nhóm 2: Mảng số nguyên]");
        out.println("  4. Thống kê mảng (min, max, avg, range)");
        out.println("  5. Tìm số lớn thứ hai và hai số nhỏ nhất phân biệt");
        out.println("  6. Xoay phải mảng k bước");
        out.println("  7. Tìm chỉ số đầu tiên của phần tử lớn nhất");
        out.println("[Nhóm 3: Chuỗi]");
        out.println("  8. Chuẩn hóa khoảng trắng và đếm từ");
        out.println("  9. Giới hạn chuỗi ở n từ đầu");
        out.println(" 10. Phân tích chuỗi ASCII (đếm nguyên âm & palindrome)");
        out.println("[Điều khiển]");
        out.println("  help. Xem hướng dẫn và miền dữ liệu");
        out.println("  0 / exit. Thoát chương trình");
        out.println("Chọn chức năng (0-10, help, exit):");
    }

    private static void showHelp(PrintStream out) {
        out.println("--- HƯỚNG DẪN SỬ DỤNG MENU STAGE 1 ---");
        out.println("Quy ước chung: nhập từng dòng rồi nhấn Enter; mảng nhập trên 1 dòng cách nhau bằng dấu cách (dòng trống = []).");
        out.println("  1 (isPrime)       : int bất kỳ; n < 2 trả false.");
        out.println("  2 (GCD / LCM)     : 2 số long >= 0 (1 dòng hoặc 2 dòng); gcd(0,0)=0, lcm(0,0)=0; từ chối số âm.");
        out.println("  3 (Tổng số chẵn)  : int n >= 0; tính tổng số chẵn trong [1, n] bằng long.");
        out.println("  4 (Thống kê mảng) : mảng int >= 1 phần tử (từ chối mảng rỗng); không đổi mảng gốc.");
        out.println("  5 (Phân biệt)     : mảng int (cho phép rỗng); trả \"không có\" nếu < 2 giá trị phân biệt.");
        out.println("  6 (Xoay phải)     : mảng int (cho phép rỗng) và k >= 0; áp dụng k % length.");
        out.println("  7 (Max đầu tiên)  : mảng int (cho phép rỗng -> -1); giữ chỉ số đầu khi trùng cực đại.");
        out.println("  8 (Chuẩn hóa)     : chuỗi bất kỳ (cho phép rỗng); gom khoảng trắng ASCII và đếm từ.");
        out.println("  9 (Giới hạn từ)   : chuỗi bất kỳ và n >= 0; giữ tối đa n từ đầu.");
        out.println(" 10 (ASCII)         : chuỗi ASCII (mã 0..127); đếm a/e/i/o/u và kiểm tra palindrome.");
        out.println("  help              : xem lại hướng dẫn này.");
        out.println("  0 / exit          : thoát chương trình an toàn.");
    }
}
