package month1_syntax_brainstorm.week3.friday;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Minh họa sự khác biệt giữa {@code ==} và {@code equals} với {@code new String},
 * và sửa điều kiện menu bằng cách so sánh hằng số trước ({@code CONSTANT.equals(choice)}).
 */
public class StringMenu {
    public static final String OPTION_JAVA = "java";
    public static final String OPTION_ARRAY = "array";
    public static final String OPTION_EXIT = "exit";
    public static final String INVALID_CHOICE_MESSAGE =
        "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit.";

    /**
     * So sánh tham chiếu hai chuỗi bằng toán tử {@code ==}.
     *
     * <p>Hợp đồng: trả về {@code true} khi và chỉ khi {@code first} và {@code second}
     * trỏ tới cùng một đối tượng trên bộ nhớ (hoặc cả hai cùng là {@code null}).</p>
     *
     * @param first chuỗi thứ nhất (có thể {@code null})
     * @param second chuỗi thứ hai (có thể {@code null})
     * @return {@code true} nếu cùng tham chiếu, ngược lại {@code false}
     */
    public static boolean isSameReference(String first, String second) {
        return first == second;
    }

    /**
     * So sánh nội dung hai chuỗi, phân biệt chữ hoa/thường và an toàn với {@code null}.
     *
     * <p>Hợp đồng xử lý {@code null}:
     * <ul>
     *   <li>Cả hai đều {@code null} → trả về {@code true}.</li>
     *   <li>Chỉ một chuỗi {@code null} → trả về {@code false} (không ném {@code NullPointerException}).</li>
     *   <li>Cả hai khác {@code null} → so sánh từng ký tự bằng {@link String#equals(Object)}
     *       (phân biệt hoa/thường, ví dụ {@code "java"} khác {@code "Java"}).</li>
     * </ul></p>
     *
     * @param first chuỗi thứ nhất (có thể {@code null})
     * @param second chuỗi thứ hai (có thể {@code null})
     * @return {@code true} nếu cùng nội dung hoặc cùng {@code null}, ngược lại {@code false}
     */
    public static boolean hasSameContent(String first, String second) {
        if (first == second) {
            return true;
        }
        if (first == null || second == null) {
            return false;
        }
        return first.equals(second);
    }

    /**
     * Kiểm tra {@code input} có khớp lệnh menu {@code constantOption} hay không bằng
     * cách gọi {@code constantOption.equals(input)} (so sánh constant trước).
     *
     * <p>Hợp đồng:
     * <ul>
     *   <li>{@code constantOption} không được {@code null}; nếu {@code null} ném
     *       {@link IllegalArgumentException}.</li>
     *   <li>{@code input} có thể {@code null}; khi đó trả về {@code false} an toàn,
     *       không ném {@code NullPointerException}.</li>
     *   <li>Phân biệt chữ hoa/thường ({@code "Java"} không khớp {@code "java"}).</li>
     * </ul></p>
     *
     * @param input chuỗi đầu vào cần kiểm tra (có thể {@code null})
     * @param constantOption hằng lệnh mong đợi (khác {@code null})
     * @return {@code true} nếu {@code input} khớp chính xác {@code constantOption}
     * @throws IllegalArgumentException nếu {@code constantOption} là {@code null}
     */
    public static boolean matchesMenuOption(String input, String constantOption) {
        if (constantOption == null) {
            throw new IllegalArgumentException("Hằng lệnh menu không được null.");
        }
        return constantOption.equals(input);
    }

    /**
     * Điều phối lựa chọn menu bằng so sánh hằng số trước ({@code CONSTANT.equals(choice)}).
     *
     * <p>Hợp đồng xử lý {@code null}: nếu {@code choice} là {@code null}, mọi điều kiện
     * {@code CONSTANT.equals(null)} đều trả về {@code false} an toàn (không ném
     * {@code NullPointerException}) và phương thức trả về {@link #INVALID_CHOICE_MESSAGE}.</p>
     *
     * @param choice lựa chọn người dùng nhập vào (có thể {@code null})
     * @return thông báo kết quả tương ứng với lựa chọn hoặc {@link #INVALID_CHOICE_MESSAGE}
     */
    public static String handleMenuChoice(String choice) {
        if (OPTION_JAVA.equals(choice)) {
            return "Đã chọn [java]: So sánh nội dung String bằng equals.";
        } else if (OPTION_ARRAY.equals(choice)) {
            return "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).";
        } else if (OPTION_EXIT.equals(choice)) {
            return "Thoát menu.";
        } else {
            return INVALID_CHOICE_MESSAGE;
        }
    }

    /**
     * Chạy vòng lặp menu đọc từng dòng từ {@code input} và in phản hồi ra {@code out}.
     *
     * @param input luồng đọc lựa chọn
     * @param out luồng in menu và kết quả
     * @throws IllegalArgumentException nếu {@code input} hoặc {@code out} là {@code null}
     */
    public static void runMenu(Scanner input, PrintStream out) {
        if (input == null || out == null) {
            throw new IllegalArgumentException("Scanner và PrintStream không được null.");
        }

        while (true) {
            printMenu(out);
            if (!input.hasNextLine()) {
                out.println("Kết thúc luồng nhập.");
                return;
            }
            String choice = input.nextLine();
            out.println(handleMenuChoice(choice));
            if (OPTION_EXIT.equals(choice)) {
                return;
            }
        }
    }

    private static void printMenu(PrintStream out) {
        out.println("=== MENU STRING ===");
        out.println("java  - Xem kiểm tra equals");
        out.println("array - Ôn tập mảng một chiều");
        out.println("exit  - Thoát");
        out.print("Nhập lựa chọn: ");
    }

    public static void main(String[] args) {
        if (args.length > 0 && "--interactive".equals(args[0])) {
            try (Scanner scanner = new Scanner(System.in)) {
                runMenu(scanner, System.out);
            }
            return;
        }

        // 1. Tạo hai String bằng new String có cùng nội dung trên Heap.
        String first = new String("java");
        String second = new String("java");

        System.out.println("=== Dự đoán & Kiểm tra new String(\"java\") ===");
        System.out.println("Dự đoán: first == second là false (hai đối tượng Heap khác tham chiếu); "
            + "first.equals(second) là true (cùng nội dung).");
        System.out.println("Thực tế first == second: " + isSameReference(first, second));
        System.out.println("Thực tế hasSameContent(first, second): " + hasSameContent(first, second));
        System.out.println("So sánh với \"Java\" (phân biệt hoa/thường): "
            + hasSameContent(first, "Java"));
        System.out.println("Xử lý null theo hợp đồng hasSameContent(first, null): "
            + hasSameContent(first, null));
        System.out.println("Xử lý null theo hợp đồng hasSameContent(null, null): "
            + hasSameContent(null, null));

        System.out.println("\n=== Kiểm tra điều kiện menu (constant.equals(choice)) ===");
        System.out.println("Menu với new String(\"java\"): " + handleMenuChoice(first));
        System.out.println("Menu với \"Java\": " + handleMenuChoice("Java"));
        System.out.println("Menu với null: " + handleMenuChoice(null));
        System.out.println("Menu với new String(\"exit\"): " + handleMenuChoice(new String("exit")));
    }
}
