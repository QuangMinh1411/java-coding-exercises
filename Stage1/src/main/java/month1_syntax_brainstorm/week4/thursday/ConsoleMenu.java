package month1_syntax_brainstorm.week4.thursday;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;
import month1_syntax_brainstorm.week4.monday.SecondLargestDistinct;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct;
import month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer.NormalizationResult;
import month1_syntax_brainstorm.week4.wednesday.WordLimiter;

/**
 * Menu dòng lệnh lặp cho đến khi chọn {@code 0} (Chương 5 – Loops).
 *
 * <p>Mọi thao tác nhập liệu đều đọc trọn một dòng bằng {@link Scanner#nextLine()}
 * rồi mới parse sang số nguyên để tránh tồn đọng ký tự xuống dòng ({@code '\n'}).
 * Khi người dùng nhập chữ hoặc chọn chức năng không tồn tại, chương trình báo lỗi
 * và tiếp tục vòng lặp thay vì dừng đột ngột.</p>
 */
public class ConsoleMenu {
    public static final int OPTION_EXIT = 0;
    public static final int OPTION_SECOND_LARGEST = 1;
    public static final int OPTION_TWO_SMALLEST = 2;
    public static final int OPTION_ROTATE_RIGHT = 3;
    public static final int OPTION_NORMALIZE_TEXT = 4;
    public static final int OPTION_LIMIT_WORDS = 5;
    public static final String COMMAND_HELP = "help";
    public static final String COMMAND_EXIT = "exit";

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            run(input, System.out);
        }
    }

    /**
     * Chạy vòng lặp menu đọc từng dòng từ {@code input} và in kết quả ra {@code out}
     * cho tới khi nhận lựa chọn {@code 0}, lệnh {@code exit} hoặc hết luồng dữ liệu.
     *
     * @param input luồng đọc dữ liệu đầu vào
     * @param out luồng ghi menu, lỗi và kết quả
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
                if (COMMAND_EXIT.equalsIgnoreCase(rawChoice)) {
                    break;
                }
                if (COMMAND_HELP.equalsIgnoreCase(rawChoice)) {
                    showHelp(out);
                    continue;
                }

                int choice;
                try {
                    choice = parseIntLine(rawChoice, "lựa chọn menu");
                } catch (IllegalArgumentException exception) {
                    out.println("Lỗi: " + exception.getMessage()
                        + " Hãy nhập số 0-5, \"help\" hoặc \"exit\".");
                    continue;
                }

                if (choice == OPTION_EXIT) {
                    break;
                }

                try {
                    dispatchChoice(choice, input, out);
                } catch (IllegalArgumentException exception) {
                    out.println("Lỗi: " + exception.getMessage());
                }
            }
        } catch (NoSuchElementException exception) {
            out.println("Lỗi: Hết dữ liệu đầu vào trước khi hoàn tất thao tác.");
        }

        out.println("Kết thúc chương trình.");
    }

    /**
     * Parse một dòng văn bản thành số nguyên {@code int}.
     *
     * @param line chuỗi đã đọc từ một dòng nhập liệu
     * @param fieldName tên trường để đưa vào thông báo lỗi
     * @return giá trị số nguyên đã parse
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
                "Giá trị không phải số nguyên hợp lệ cho " + fieldName + ": \"" + trimmed + "\".");
        }
    }

    /**
     * Chuyển một dòng số nguyên cách nhau bằng khoảng trắng thành mảng {@code int[]}.
     * Dòng rỗng hoặc toàn khoảng trắng tương ứng mảng rỗng {@code []}.
     *
     * @param line dòng nhập mảng
     * @return mảng số nguyên tương ứng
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
        for (int i = 0; i < tokens.length; i++) {
            numbers[i] = parseIntLine(tokens[i], "phần tử mảng");
        }
        return numbers;
    }

    private static void dispatchChoice(int choice, Scanner input, PrintStream out) {
        switch (choice) {
            case OPTION_SECOND_LARGEST -> handleSecondLargest(input, out);
            case OPTION_TWO_SMALLEST -> handleTwoSmallest(input, out);
            case OPTION_ROTATE_RIGHT -> handleRotateRight(input, out);
            case OPTION_NORMALIZE_TEXT -> handleNormalizeText(input, out);
            case OPTION_LIMIT_WORDS -> handleLimitWords(input, out);
            default -> out.println("Lỗi: Lựa chọn " + choice
                + " không tồn tại. Hãy chọn số 0-5, \"help\" hoặc \"exit\".");
        }
    }

    private static void handleSecondLargest(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readLine(input, out,
            "Nhập mảng số nguyên (cách nhau bằng dấu cách, để trống cho mảng rỗng): "));
        out.println("Kết quả lớn thứ hai phân biệt: " + SecondLargestDistinct.formatResult(numbers));
    }

    private static void handleTwoSmallest(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readLine(input, out,
            "Nhập mảng số nguyên (cách nhau bằng dấu cách, để trống cho mảng rỗng): "));
        out.println("Kết quả hai số nhỏ nhất phân biệt: " + TwoSmallestDistinct.formatResult(numbers));
    }

    private static void handleRotateRight(Scanner input, PrintStream out) {
        int[] numbers = parseIntArrayLine(readLine(input, out,
            "Nhập mảng số nguyên (cách nhau bằng dấu cách, để trống cho mảng rỗng): "));
        int k = parseIntLine(readLine(input, out, "Nhập số bước xoay phải k (>= 0): "), "k");
        int[] rotated = ArrayRightRotator.rotateRight(numbers, k);
        out.println("Mảng sau khi xoay phải " + k + " bước: " + Arrays.toString(rotated));
    }

    private static void handleNormalizeText(Scanner input, PrintStream out) {
        String text = readLine(input, out, "Nhập chuỗi cần chuẩn hóa khoảng trắng: ");
        NormalizationResult result = WhitespaceNormalizer.normalizeAndCount(text);
        out.println("Chuỗi chuẩn hóa: '" + result.normalized() + "' (" + result.wordCount() + " từ)");
    }

    private static void handleLimitWords(Scanner input, PrintStream out) {
        String text = readLine(input, out, "Nhập chuỗi cần giới hạn từ: ");
        int maxWords = parseIntLine(readLine(input, out, "Nhập số từ tối đa n (>= 0): "), "n");
        out.println("Kết quả giới hạn " + maxWords + " từ: '" + WordLimiter.limitWords(text, maxWords) + "'");
    }

    private static String readLine(Scanner input, PrintStream out, String prompt) {
        out.print(prompt);
        if (!input.hasNextLine()) {
            throw new NoSuchElementException("Thiếu dòng dữ liệu cho: " + prompt);
        }
        return input.nextLine();
    }

    private static void showHelp(PrintStream out) {
        out.println("--- HƯỚNG DẪN SỬ DỤNG MENU ---");
        out.println("Nhập số 1-5 để chọn chức năng, \"help\" để xem hướng dẫn, hoặc \"0\" / \"exit\" để thoát.");
        out.println("  1: Nhập dãy số nguyên cách nhau bởi dấu cách -> tìm số lớn thứ hai phân biệt.");
        out.println("  2: Nhập dãy số nguyên cách nhau bởi dấu cách -> tìm hai số nhỏ nhất phân biệt.");
        out.println("  3: Nhập dãy số nguyên và k >= 0 -> xoay phải mảng k bước.");
        out.println("  4: Nhập một dòng văn bản -> chuẩn hóa khoảng trắng ASCII và đếm từ.");
        out.println("  5: Nhập một dòng văn bản và n >= 0 -> giữ tối đa n từ đầu tiên.");
        out.println("  help: Hiển thị hướng dẫn này.");
        out.println("  0 / exit: Kết thúc chương trình.");
    }

    private static void showMenu(PrintStream out) {
        out.println("=== MENU TIỆN ÍCH TUẦN 4 ===");
        out.println("1. Tìm số lớn thứ hai phân biệt");
        out.println("2. Tìm hai số nhỏ nhất phân biệt");
        out.println("3. Xoay phải mảng k bước");
        out.println("4. Chuẩn hóa khoảng trắng và đếm từ");
        out.println("5. Giới hạn chuỗi ở n từ đầu");
        out.println("help. Xem hướng dẫn");
        out.println("0 / exit. Thoát");
        out.print("Chọn chức năng (0-5, help, exit): ");
    }
}
