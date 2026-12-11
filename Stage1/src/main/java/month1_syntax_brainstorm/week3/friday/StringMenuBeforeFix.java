package month1_syntax_brainstorm.week3.friday;

/**
 * Bản lỗi có chủ đích: dùng toán tử {@code ==} để so sánh chuỗi trong điều kiện menu.
 *
 * <p>Khi {@code choice} được tạo bằng {@code new String("java")} hoặc đọc từ {@code Scanner},
 * {@code choice == "java"} so sánh địa chỉ tham chiếu thay vì nội dung nên trả về {@code false}
 * và rơi vào nhánh lựa chọn không hợp lệ.</p>
 */
public class StringMenuBeforeFix {
    public static final String OPTION_JAVA = "java";
    public static final String OPTION_ARRAY = "array";
    public static final String OPTION_EXIT = "exit";
    public static final String INVALID_CHOICE_MESSAGE =
        "Lựa chọn không hợp lệ. Hãy chọn java, array hoặc exit.";

    /**
     * Điều phối menu bằng toán tử {@code ==} (lỗi so sánh tham chiếu).
     *
     * @param choice lựa chọn người dùng nhập vào
     * @return thông báo kết quả xử lý lựa chọn
     */
    public static String handleMenuChoice(String choice) {
        if (choice == OPTION_JAVA) {
            return "Đã chọn [java]: So sánh nội dung String bằng equals.";
        } else if (choice == OPTION_ARRAY) {
            return "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).";
        } else if (choice == OPTION_EXIT) {
            return "Thoát menu.";
        } else {
            return INVALID_CHOICE_MESSAGE;
        }
    }
}
