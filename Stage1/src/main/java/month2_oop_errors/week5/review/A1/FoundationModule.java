package month2_oop_errors.week5.review.A1;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.review.A1.BookInventoryExtension.TitleUpdateReport;
import month2_oop_errors.week5.review.A1.ParameterizedValidationExtension.BookValidationCase;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

/**
 * A1 tuần 5 – Module nền tảng: ghép hai bài nền tảng
 * (<b>Book và constructor validation</b> – {@link Book} và
 * <b>Thiết lập Maven và JUnit</b> – chu trình kiểm chứng Đỏ → Xanh và khẳng định hợp đồng)
 * cùng hai bài mở rộng tương ứng
 * (<b>Mở rộng 1:</b> {@link BookInventoryExtension} với {@code isbn}, {@code copies} và bất biến {@code setTitle};
 * <b>Mở rộng 2:</b> {@link ParameterizedValidationExtension} với ma trận tham số hóa đầu vào và biên).
 *
 * <p>Mọi phương thức hợp đồng thuần túy không đọc bàn phím và kiểm tra tham số đầu vào rõ ràng.</p>
 */
public final class FoundationModule {
    private FoundationModule() {
    }

    /**
     * A1.1: tạo bản ghi {@link Book} cơ bản bằng hàm dựng 2 đối số và chuẩn hóa {@code trim()}.
     *
     * <p>Hợp đồng: trả về {@link Book} có {@code id}, {@code title} đã cắt khoảng trắng hai đầu,
     * {@code isbn == null} và {@code copies == 0}; ném {@link IllegalArgumentException} nếu
     * {@code id} hoặc {@code title} là {@code null}, rỗng hoặc chỉ chứa khoảng trắng.</p>
     *
     * @param id mã sách
     * @param title tiêu đề sách
     * @return {@link Book} hợp lệ
     * @throws IllegalArgumentException nếu {@code id} hoặc {@code title} không hợp lệ
     */
    public static Book createBasicBook(String id, String title) {
        return new Book(id, title);
    }

    /**
     * Định dạng thông tin {@link Book} theo mẫu thống nhất của module.
     *
     * @param book sách cần định dạng (khác {@code null})
     * @return chuỗi {@code Book[id=..., title=..., isbn=..., copies=...]}
     * @throws IllegalArgumentException nếu {@code book == null}
     */
    public static String formatBook(Book book) {
        return BookInventoryExtension.formatBook(book);
    }

    /**
     * A1.2: kiểm chứng hợp đồng chuẩn hóa getter và mô phỏng bước khẳng định Đỏ → Xanh của JUnit.
     *
     * <p>Hợp đồng: tạo {@code new Book(rawId, rawTitle)} rồi đối chiếu với {@code expectedId} và
     * {@code expectedTitle} cùng trạng thái mặc định ({@code isbn == null}, {@code copies == 0}).
     * Nếu {@code expectedId} hoặc {@code expectedTitle} là {@code null}, hoặc đầu vào tạo sách
     * không hợp lệ, trả về kết quả {@code passed = false} hoặc ném lỗi theo hợp đồng rõ ràng.</p>
     *
     * @param scenario tên ca kiểm chứng
     * @param rawId mã sách đầu vào (được tạo qua {@link Book#Book(String, String)})
     * @param rawTitle tiêu đề sách đầu vào
     * @param expectedId mã sách kỳ vọng sau {@code trim()} (khác {@code null})
     * @param expectedTitle tiêu đề kỳ vọng sau {@code trim()} (khác {@code null})
     * @return {@link ContractCheckResult} ghi nhận Đạt (Xanh) hoặc Lệch kỳ vọng (Đỏ)
     * @throws IllegalArgumentException nếu {@code scenario}, {@code expectedId} hoặc {@code expectedTitle} là {@code null}
     */
    public static ContractCheckResult verifyTrimmedBasicContract(
            String scenario, String rawId, String rawTitle, String expectedId, String expectedTitle) {
        if (expectedId == null || expectedTitle == null) {
            throw new IllegalArgumentException("Giá trị kỳ vọng không được là null.");
        }
        Book book = createBasicBook(rawId, rawTitle);
        boolean matches = Objects.equals(expectedId, book.getId())
                && Objects.equals(expectedTitle, book.getTitle())
                && book.getIsbn() == null
                && book.getCopies() == 0;
        String detail = matches
                ? "Khớp kỳ vọng: " + formatBook(book)
                : "expected=<" + expectedId + ", " + expectedTitle
                        + "> nhưng thực tế=<" + book.getId() + ", " + book.getTitle() + ">";
        return new ContractCheckResult(scenario, matches, detail);
    }

    /**
     * A1.2: kiểm chứng hàm dựng 2 đối số từ chối đầu vào không hợp lệ bằng {@link IllegalArgumentException}.
     *
     * @param scenario tên ca từ chối
     * @param id mã sách đầu vào
     * @param title tiêu đề sách đầu vào
     * @param expectedErrorKeyword từ khóa trường lỗi mong đợi trong thông báo ngoại lệ
     * @return {@link ContractCheckResult} với {@code passed == true} nếu bị từ chối đúng hợp đồng
     * @throws IllegalArgumentException nếu {@code expectedErrorKeyword} trống hoặc {@code null}
     */
    public static ContractCheckResult verifyRejectedBasicBook(
            String scenario, String id, String title, String expectedErrorKeyword) {
        if (expectedErrorKeyword == null || expectedErrorKeyword.trim().isBlank()) {
            throw new IllegalArgumentException("Từ khóa lỗi mong đợi không được để trống.");
        }
        try {
            createBasicBook(id, title);
            return new ContractCheckResult(scenario, false, "Không ném IllegalArgumentException như mong đợi.");
        } catch (IllegalArgumentException expected) {
            String message = expected.getMessage() == null ? "" : expected.getMessage();
            return new ContractCheckResult(
                    scenario,
                    message.contains(expectedErrorKeyword.trim()),
                    "Từ chối đúng (" + message + ")");
        }
    }

    /** Mở rộng 1: ủy quyền tạo {@link Book} đầy đủ 4 đối số với {@code isbn} và {@code copies >= 0}. */
    public static Book createInventoryBook(String id, String title, String isbn, int copies) {
        return BookInventoryExtension.createInventoryBook(id, title, isbn, copies);
    }

    /** Mở rộng 1: ủy quyền thử cập nhật tiêu đề và trả về báo cáo giữ bất biến. */
    public static TitleUpdateReport tryUpdateTitle(Book book, String newTitle) {
        return BookInventoryExtension.tryUpdateTitle(book, newTitle);
    }

    /** Mở rộng 2: ủy quyền chạy toàn bộ ma trận kiểm thử tham số hóa mặc định. */
    public static List<ContractCheckResult> runParameterizedValidationMatrix() {
        return ParameterizedValidationExtension.evaluateAll(
                ParameterizedValidationExtension.defaultValidationCases());
    }

    /** Mở rộng 2: ủy quyền đánh giá một danh sách {@link BookValidationCase} tùy chỉnh. */
    public static List<ContractCheckResult> evaluateValidationMatrix(List<BookValidationCase> cases) {
        return ParameterizedValidationExtension.evaluateAll(cases);
    }

    /** Chạy demo A1.1 với dữ liệu cố định. */
    public static void runBasicBookDemo(PrintStream out) {
        requireOut(out);
        Book simple = createBasicBook("B1", "Java");
        Book trimmed = createBasicBook("  B1  ", "  Core Java  ");
        out.println("Khởi tạo chuẩn: " + formatBook(simple));
        out.println("Chuẩn hóa trim(): " + formatBook(trimmed));
        out.println(verifyRejectedBasicBook("Từ chối id trống", "   ", "Java", "id").formatLine());
        out.println(verifyRejectedBasicBook("Từ chối title null", "B1", null, "title").formatLine());
    }

    /** Chạy demo A1.2 (chu trình khẳng định Đỏ → Xanh cho Maven/JUnit) với dữ liệu cố định. */
    public static void runMavenJUnitContractDemo(PrintStream out) {
        requireOut(out);
        ContractCheckResult redStep = verifyTrimmedBasicContract(
                "Bước Đỏ (kỳ vọng sai như BookJupiterTest ban đầu)", " B1 ", " Java ", "B1", "Python");
        ContractCheckResult greenStep = verifyTrimmedBasicContract(
                "Bước Xanh (khớp quy tắc trim của hàm dựng)", " B1 ", " Java ", "B1", "Java");
        out.println(redStep.formatLine());
        out.println(greenStep.formatLine());
    }

    private static void requireOut(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Luồng in out không được là null.");
        }
    }

    /** Điểm chạy chung A1 tuần 5: in lần lượt hai phần nền tảng và hai phần mở rộng. */
    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== A1.1: Book và constructor validation (2 đối số) ===");
        runBasicBookDemo(out);
        out.println("=== A1.2: Thiết lập Maven và JUnit (Chu trình Đỏ -> Xanh) ===");
        runMavenJUnitContractDemo(out);
        out.println("=== Mở rộng 1: Book(id, title, isbn, copies) và bảo toàn bất biến ===");
        BookInventoryExtension.runDemo(out);
        out.println("=== Mở rộng 2: Ma trận kiểm thử tham số hóa (Book & JUnit) ===");
        ParameterizedValidationExtension.runDemo(out);
    }
}
