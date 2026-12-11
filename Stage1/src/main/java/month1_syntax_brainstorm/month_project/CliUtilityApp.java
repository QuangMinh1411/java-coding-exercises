package month1_syntax_brainstorm.month_project;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;
import month1_syntax_brainstorm.month_project.ArrayStatsCalculator.ArrayStats;
import month1_syntax_brainstorm.month_project.StringAnalyzer.StringAnalysis;

/**
 * Dự án tháng 1: Bộ tiện ích Java trên dòng lệnh gồm 3 chức năng với menu đơn giản:
 * <ol>
 *   <li>Máy tính số học ({@code +}, {@code -}, {@code *}, {@code /}, {@code %}, {@code ^})</li>
 *   <li>Thống kê mảng số nguyên</li>
 *   <li>Phân tích chuỗi</li>
 * </ol>
 *
 * <p>Mọi dòng nhập đều đọc bằng {@link Scanner#nextLine()} rồi phân tích tách biệt,
 * giúp tránh lỗi tồn đọng ký tự xuống dòng {@code '\n'}, phục hồi an toàn khi nhập sai
 * và thoát sạch khi gặp hết dữ liệu (EOF).</p>
 */
public final class CliUtilityApp {
    public static final int OPTION_EXIT = 0;
    public static final int OPTION_CALCULATOR = 1;
    public static final int OPTION_ARRAY_STATS = 2;
    public static final int OPTION_STRING_ANALYZER = 3;

    public static final String COMMAND_EXIT = "exit";
    public static final String MENU_HEADER = "=== BỘ TIỆN ÍCH JAVA TRÊN DÒNG LỆNH ===";
    public static final String EXIT_MESSAGE = "Kết thúc chương trình.";

    private CliUtilityApp() {
    }

    public static void main(String[] args) {
        PrintStream utf8Out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            run(input, utf8Out);
        }
    }

    // =========================================================================
    // 1. VÒNG LẶP MENU VÀ ĐIỀU PHỐI CHỨC NĂNG
    // =========================================================================

    /**
     * Chạy vòng lặp menu cho tới khi người dùng chọn {@code 0}, nhập {@code exit}
     * hoặc luồng đầu vào kết thúc (EOF).
     */
    public static void run(Scanner input, PrintStream out) {
        if (input == null || out == null) {
            throw new IllegalArgumentException("Scanner và PrintStream không được null.");
        }

        boolean running = true;
        try {
            while (running) {
                showMenu(out);
                if (!input.hasNextLine()) {
                    out.println("Lỗi: Hết dữ liệu đầu vào trước khi chọn 0 hoặc exit để thoát.");
                    break;
                }

                String rawChoice = input.nextLine().trim();
                if (COMMAND_EXIT.equalsIgnoreCase(rawChoice)) {
                    break;
                }

                int choice;
                try {
                    choice = parseInt(rawChoice, "lựa chọn menu");
                } catch (IllegalArgumentException exception) {
                    out.println("Lỗi: " + exception.getMessage() + " Hãy nhập 0, 1, 2, 3 hoặc \"exit\".");
                    continue;
                }

                if (choice == OPTION_EXIT) {
                    running = false;
                } else {
                    try {
                        dispatchChoice(choice, input, out);
                    } catch (IllegalArgumentException | ArithmeticException exception) {
                        out.println("Lỗi: " + exception.getMessage());
                    }
                }
            }
        } catch (NoSuchElementException exception) {
            out.println("Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.");
        }

        out.println(EXIT_MESSAGE);
    }

    private static void showMenu(PrintStream out) {
        out.println(MENU_HEADER);
        out.println("  1. Máy tính số học (+, -, *, /, %, ^)");
        out.println("  2. Thống kê mảng số nguyên");
        out.println("  3. Phân tích chuỗi");
        out.println("  0. Thoát chương trình (hoặc nhập \"exit\")");
        out.println("Chọn chức năng (0-3):");
    }

    private static void dispatchChoice(int choice, Scanner input, PrintStream out) {
        switch (choice) {
            case OPTION_CALCULATOR -> handleCalculator(input, out);
            case OPTION_ARRAY_STATS -> handleArrayStats(input, out);
            case OPTION_STRING_ANALYZER -> handleStringAnalyzer(input, out);
            default -> out.println(
                "Lỗi: Lựa chọn " + choice + " không hợp lệ. Hãy nhập 0, 1, 2, 3 hoặc \"exit\".");
        }
    }

    // =========================================================================
    // 2. XỬ LÝ TỪNG CHỨC NĂNG
    // =========================================================================

    private static void handleCalculator(Scanner input, PrintStream out) {
        String line = readRequiredLine(input, out,
            "Nhập biểu thức dạng \"a phép_toán b\" (+, -, *, /, %, ^; ví dụ: -12.5 / 4):");
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập biểu thức cần tính.");
        }

        String[] tokens = trimmed.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException(
                "Biểu thức phải gồm đúng 3 phần cách nhau bằng dấu cách: <số1> <phép_toán> <số2>.");
        }

        double a = parseDouble(tokens[0], "số thứ nhất");
        String operator = tokens[1];
        double b = parseDouble(tokens[2], "số thứ hai");
        double result = ArithmeticCalculator.calculate(a, operator, b);

        out.println("Kết quả: "
            + ArithmeticCalculator.formatNumber(a) + " " + operator + " "
            + ArithmeticCalculator.formatNumber(b) + " = "
            + ArithmeticCalculator.formatNumber(result));
    }

    private static void handleArrayStats(Scanner input, PrintStream out) {
        String line = readRequiredLine(input, out,
            "Nhập mảng số nguyên int cách nhau bằng dấu cách (nhấn Enter trống cho mảng rỗng):");
        int[] numbers = parseIntArray(line);
        ArrayStats stats = ArrayStatsCalculator.analyze(numbers);

        out.println("Mảng: " + Arrays.toString(numbers));
        if (stats.isEmpty()) {
            out.println("Mảng rỗng (0 phần tử): không có giá trị min, max, trung bình và biên độ.");
            return;
        }

        out.println("Số phần tử: " + stats.count()
            + " | Tổng: " + stats.sum()
            + " | Trung bình: " + ArithmeticCalculator.formatNumber(stats.average()));
        out.println("Nhỏ nhất (min): " + stats.min()
            + " | Lớn nhất (max): " + stats.max()
            + " | Biên độ (range): " + stats.range());
        out.println("Phân loại dấu: " + stats.negativeCount() + " âm, "
            + stats.zeroCount() + " bằng 0, " + stats.positiveCount() + " dương"
            + " | Chẵn/lẻ: " + stats.evenCount() + " chẵn, " + stats.oddCount() + " lẻ");
    }

    private static void handleStringAnalyzer(Scanner input, PrintStream out) {
        String text = readRequiredLine(input, out,
            "Nhập chuỗi cần phân tích (nhấn Enter trống cho chuỗi trống):");
        StringAnalysis analysis = StringAnalyzer.analyze(text);

        String note = "";
        if (analysis.isEmpty()) {
            note = " (chuỗi trống)";
        } else if (analysis.isBlank()) {
            note = " (chỉ gồm khoảng trắng)";
        }

        out.println("Chuỗi gốc: \"" + text + "\"" + note);
        out.println("Độ dài: " + analysis.length()
            + " | Ký tự không khoảng trắng: " + analysis.nonWhitespaceCount()
            + " | Số từ: " + analysis.wordCount());
        out.println("Nguyên âm (a,e,i,o,u): " + analysis.vowelCount()
            + " | Phụ âm (ASCII): " + analysis.consonantCount()
            + " | Chữ số: " + analysis.digitCount()
            + " | Ký tự khác: " + analysis.otherCount());
        out.println("Chuẩn hóa khoảng trắng: \"" + analysis.normalized() + "\"");
        out.println("Chuỗi đảo ngược: \"" + analysis.reversed() + "\"");
        out.println("Đối xứng (palindrome, bỏ khoảng trắng): " + analysis.palindrome());
    }

    // =========================================================================
    // 3. PHÂN TÍCH VÀ KIỂM TRA DỮ LIỆU ĐẦU VÀO
    // =========================================================================

    /**
     * Chuyển chuỗi thành số nguyên {@code int}.
     */
    public static int parseInt(String token, String fieldName) {
        if (token == null) {
            throw new IllegalArgumentException("Dữ liệu " + fieldName + " không được null.");
        }
        String trimmed = token.trim();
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
     * Chuyển chuỗi thành số thực hữu hạn {@code double} (chặn {@code NaN} và {@code Infinity}).
     */
    public static double parseDouble(String token, String fieldName) {
        if (token == null) {
            throw new IllegalArgumentException("Dữ liệu " + fieldName + " không được null.");
        }
        String trimmed = token.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập " + fieldName + ".");
        }
        try {
            double value = Double.parseDouble(trimmed);
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                    "Giá trị phải là số thực hữu hạn cho " + fieldName + ": \"" + trimmed + "\".");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                "Giá trị không phải số hợp lệ cho " + fieldName + ": \"" + trimmed + "\".");
        }
    }

    /**
     * Chuyển một dòng số nguyên cách nhau bằng khoảng trắng thành mảng {@code int[]}.
     * Dòng rỗng hoặc toàn khoảng trắng tương ứng với mảng rỗng {@code []}.
     */
    public static int[] parseIntArray(String line) {
        if (line == null) {
            throw new IllegalArgumentException("Dòng nhập mảng không được null.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }

        String[] tokens = trimmed.split("\\s+");
        int[] numbers = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            numbers[i] = parseInt(tokens[i], "phần tử mảng");
        }
        return numbers;
    }

    private static String readRequiredLine(Scanner input, PrintStream out, String prompt) {
        out.println(prompt);
        if (!input.hasNextLine()) {
            throw new NoSuchElementException("Thiếu dòng dữ liệu cho: " + prompt);
        }
        return input.nextLine();
    }
}
