package month2_oop_errors.week5.review.A3;

import month2_oop_errors.week5.monday.Book;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Trình đối chiếu trực tiếp hành vi giữa bản lỗi ({@link BookBeforeFix}) và bản sửa ({@link Book})
 * cho hồ sơ debug A3 tuần 5.
 */
public final class BookInvariantDossier {
    private BookInvariantDossier() {
    }

    /**
     * Chạy thử {@code setTitle(candidateTitle)} trên cả bản lỗi và bản sửa để đối chiếu bảo toàn bất biến.
     *
     * @param initialTitle tiêu đề khởi tạo hợp lệ
     * @param candidateTitle tiêu đề thử cập nhật (có thể là {@code null}, rỗng hoặc có khoảng trắng)
     * @return dòng mô tả kết quả trên bản lỗi và bản sửa
     * @throws IllegalArgumentException nếu {@code initialTitle} không hợp lệ
     */
    public static String compareBrokenAndFixedSetter(String initialTitle, String candidateTitle) {
        BookBeforeFix broken = new BookBeforeFix("B1", initialTitle);
        Book fixed = new Book("B1", initialTitle);

        broken.setTitle(candidateTitle);
        String brokenState = renderValue(broken.getTitle());

        String fixedOutcome;
        try {
            fixed.setTitle(candidateTitle);
            fixedOutcome = "chấp nhận -> " + renderValue(fixed.getTitle());
        } catch (IllegalArgumentException rejected) {
            fixedOutcome = "từ chối (" + rejected.getMessage() + "), giữ nguyên -> " + renderValue(fixed.getTitle());
        }

        return "Đầu vào " + renderValue(candidateTitle)
                + " | Bản lỗi: " + brokenState
                + " | Bản sửa: " + fixedOutcome;
    }

    private static String renderValue(String value) {
        if (value == null) {
            return "<null>";
        }
        return "'" + value.replace("\t", "\\t").replace("\n", "\\n") + "'";
    }

    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== A3: Đối chiếu BookBeforeFix (lỗi) và Book (đã sửa) ===");
        List<String> inputs = java.util.Arrays.asList(" Core Java ", null, "", " ", "\t\n");
        for (String candidate : inputs) {
            out.println(compareBrokenAndFixedSetter("Java", candidate));
        }
    }
}
