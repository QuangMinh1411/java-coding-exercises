package month2_oop_errors.week5.review.A1;

import month2_oop_errors.week5.monday.Book;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Mở rộng 2 của A1 tuần 5: mô hình hóa và đánh giá ma trận ca kiểm thử tham số hóa
 * cho {@link Book} (tương ứng {@code @ParameterizedTest} / {@code @MethodSource} trong JUnit Jupiter).
 *
 * <p>Hợp đồng: mọi phương thức đánh giá là thuần túy (không đọc bàn phím, không sửa danh sách đầu vào)
 * và trả về {@link ContractCheckResult} mô tả rõ kỳ vọng hợp lệ hoặc từ chối.</p>
 */
public final class ParameterizedValidationExtension {
    private static final String VALID_ISBN = "9780134685991";

    private ParameterizedValidationExtension() {
    }

    /**
     * Một bộ dữ liệu đầu vào dùng cho kiểm thử tham số hóa hàm dựng 4 đối số của {@link Book}.
     *
     * @param scenario tên ca kiểm thử
     * @param id đầu vào mã sách
     * @param title đầu vào tiêu đề sách
     * @param isbn đầu vào ISBN
     * @param copies đầu vào số bản
     * @param expectValid {@code true} nếu đầu vào phải tạo sách thành công, {@code false} nếu phải bị từ chối
     * @param expectedErrorKeyword từ khóa bắt buộc có trong thông báo lỗi khi {@code expectValid == false}
     */
    public record BookValidationCase(
            String scenario,
            String id,
            String title,
            String isbn,
            int copies,
            boolean expectValid,
            String expectedErrorKeyword) {
        public BookValidationCase {
            if (scenario == null || scenario.trim().isBlank()) {
                throw new IllegalArgumentException("Tên ca kiểm thử không được để trống.");
            }
            if (!expectValid && (expectedErrorKeyword == null || expectedErrorKeyword.trim().isBlank())) {
                throw new IllegalArgumentException("Ca từ chối phải chỉ rõ từ khóa lỗi mong đợi.");
            }
            scenario = scenario.trim();
            expectedErrorKeyword = expectedErrorKeyword == null ? "" : expectedErrorKeyword.trim();
        }
    }

    /**
     * Trả về bộ dữ liệu chuẩn gồm các ca hợp lệ cần chuẩn hóa và các ca biên/lỗi
     * (null, rỗng, khoảng trắng, ký tự điều khiển và số bản âm).
     */
    public static List<BookValidationCase> defaultValidationCases() {
        return List.of(
                new BookValidationCase("Hợp lệ có trim và copies=0", " B1 ", " Java ", " " + VALID_ISBN + " ", 0, true, ""),
                new BookValidationCase("Hợp lệ biên Integer.MAX_VALUE", "B2", "Clean Code", VALID_ISBN, Integer.MAX_VALUE, true, ""),
                new BookValidationCase("ID null", null, "Java", VALID_ISBN, 0, false, "id"),
                new BookValidationCase("ID khoảng trắng", " ", "Java", VALID_ISBN, 0, false, "id"),
                new BookValidationCase("Tiêu đề rỗng", "B1", "", VALID_ISBN, 0, false, "title"),
                new BookValidationCase("Tiêu đề tab/xuống dòng", "B1", "\t\n", VALID_ISBN, 0, false, "title"),
                new BookValidationCase("ISBN null", "B1", "Java", null, 0, false, "ISBN"),
                new BookValidationCase("ISBN khoảng trắng", "B1", "Java", " ", 0, false, "ISBN"),
                new BookValidationCase("Số bản bằng -1", "B1", "Java", VALID_ISBN, -1, false, "Số bản"),
                new BookValidationCase("Số bản Integer.MIN_VALUE", "B1", "Java", VALID_ISBN, Integer.MIN_VALUE, false, "Số bản")
        );
    }

    /**
     * Đánh giá một {@link BookValidationCase} trên hàm dựng 4 đối số của {@link Book}.
     *
     * @param testCase ca kiểm thử đầu vào (khác {@code null})
     * @return {@link ContractCheckResult} phản ánh kết quả khớp hợp đồng hay không
     * @throws IllegalArgumentException nếu {@code testCase == null}
     */
    public static ContractCheckResult evaluateCase(BookValidationCase testCase) {
        if (testCase == null) {
            throw new IllegalArgumentException("Ca kiểm thử không được là null.");
        }
        if (testCase.expectValid()) {
            return evaluateValidCase(testCase);
        }
        return evaluateRejectedCase(testCase);
    }

    /**
     * Đánh giá toàn bộ danh sách {@link BookValidationCase} theo thứ tự đầu vào.
     *
     * @param cases danh sách ca kiểm thử không rỗng và không chứa phần tử {@code null}
     * @return bản sao chỉ đọc các {@link ContractCheckResult}
     * @throws IllegalArgumentException nếu {@code cases} là {@code null}, rỗng hoặc chứa {@code null}
     */
    public static List<ContractCheckResult> evaluateAll(List<BookValidationCase> cases) {
        if (cases == null || cases.isEmpty()) {
            throw new IllegalArgumentException("Danh sách ca kiểm thử không được null hoặc rỗng.");
        }
        List<ContractCheckResult> results = new ArrayList<>(cases.size());
        for (BookValidationCase testCase : cases) {
            results.add(evaluateCase(testCase));
        }
        return List.copyOf(results);
    }

    private static ContractCheckResult evaluateValidCase(BookValidationCase testCase) {
        try {
            Book book = BookInventoryExtension.createInventoryBook(
                    testCase.id(), testCase.title(), testCase.isbn(), testCase.copies());
            boolean normalized = Objects.equals(testCase.id().trim(), book.getId())
                    && Objects.equals(testCase.title().trim(), book.getTitle())
                    && Objects.equals(testCase.isbn().trim(), book.getIsbn())
                    && testCase.copies() == book.getCopies();
            return new ContractCheckResult(
                    testCase.scenario(),
                    normalized,
                    BookInventoryExtension.formatBook(book));
        } catch (IllegalArgumentException unexpected) {
            return new ContractCheckResult(
                    testCase.scenario(),
                    false,
                    "Bị từ chối ngoài mong đợi: " + unexpected.getMessage());
        }
    }

    private static ContractCheckResult evaluateRejectedCase(BookValidationCase testCase) {
        try {
            BookInventoryExtension.createInventoryBook(
                    testCase.id(), testCase.title(), testCase.isbn(), testCase.copies());
            return new ContractCheckResult(
                    testCase.scenario(),
                    false,
                    "Không ném IllegalArgumentException như hợp đồng.");
        } catch (IllegalArgumentException expected) {
            String message = expected.getMessage() == null ? "" : expected.getMessage();
            boolean matchesKeyword = message.contains(testCase.expectedErrorKeyword());
            return new ContractCheckResult(
                    testCase.scenario(),
                    matchesKeyword,
                    "Từ chối đúng (" + message + ")");
        }
    }

    /** Chạy demo Mở rộng 2 với ma trận dữ liệu cố định, không đọc bàn phím. */
    public static void runDemo(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Luồng in out không được là null.");
        }
        List<ContractCheckResult> results = evaluateAll(defaultValidationCases());
        int passed = 0;
        for (ContractCheckResult result : results) {
            if (result.passed()) {
                passed++;
            }
            out.println(result.formatLine());
        }
        out.println("Tổng kết ma trận tham số hóa: " + passed + "/" + results.size() + " ca đạt");
    }

    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== Mở rộng 2: Ma trận kiểm thử tham số hóa (Book & JUnit) ===");
        runDemo(out);
    }
}
