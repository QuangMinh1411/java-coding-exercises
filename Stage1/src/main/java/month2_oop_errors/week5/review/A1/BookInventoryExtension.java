package month2_oop_errors.week5.review.A1;

import month2_oop_errors.week5.monday.Book;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Mở rộng 1 của A1 tuần 5: mở rộng {@link Book} với hàm dựng 4 đối số
 * ({@code id, title, isbn, copies}) và bảo toàn bất biến khi cập nhật tiêu đề.
 *
 * <p>Hợp đồng lớp: mọi phương thức công khai kiểm tra tham số đầu vào trước khi ủy quyền
 * cho {@link Book}, không đọc bàn phím, không sửa trạng thái bên ngoài nếu thao tác
 * cập nhật bị từ chối.</p>
 */
public final class BookInventoryExtension {
    private BookInventoryExtension() {
    }

    /**
     * Báo cáo kết quả thử cập nhật tiêu đề sách theo hợp đồng bảo toàn bất biến.
     *
     * @param accepted {@code true} nếu tiêu đề mới hợp lệ và đã được cập nhật
     * @param id mã sách sau thao tác (luôn giữ nguyên)
     * @param title tiêu đề sách sau thao tác (giữ nguyên giá trị cũ nếu bị từ chối)
     * @param detail mô tả kết quả hoặc thông báo lỗi từ {@link Book#setTitle(String)}
     */
    public record TitleUpdateReport(boolean accepted, String id, String title, String detail) {
    }

    /**
     * Tạo bản ghi {@link Book} đầy đủ thông tin tồn kho qua hàm dựng 4 đối số.
     *
     * <p>Hợp đồng: chuẩn hóa {@code trim()} cho {@code id}, {@code title}, {@code isbn};
     * chấp nhận {@code copies >= 0}; ném {@link IllegalArgumentException} nếu bất kỳ chuỗi nào
     * là {@code null}/rỗng/chỉ có khoảng trắng hoặc {@code copies < 0}.</p>
     *
     * @param id mã sách
     * @param title tiêu đề sách
     * @param isbn mã ISBN
     * @param copies số bản lưu kho ({@code >= 0})
     * @return đối tượng {@link Book} hợp lệ đã chuẩn hóa
     * @throws IllegalArgumentException nếu đầu vào vi phạm quy tắc kiểm tra
     */
    public static Book createInventoryBook(String id, String title, String isbn, int copies) {
        return new Book(id, title, isbn, copies);
    }

    /**
     * Cập nhật tiêu đề của {@code book} và bảo đảm giữ nguyên trạng thái cũ nếu thất bại.
     *
     * <p>Hợp đồng: ném {@link IllegalArgumentException} nếu {@code book == null} hoặc
     * {@code newTitle} rỗng/chỉ chứa khoảng trắng; khi ném ngoại lệ, {@code book.getId()} và
     * {@code book.getTitle()} trước đó được giữ nguyên.</p>
     *
     * @param book đối tượng sách cần cập nhật
     * @param newTitle tiêu đề mới
     * @return chính đối tượng {@code book} sau khi cập nhật thành công
     * @throws IllegalArgumentException nếu {@code book == null} hoặc {@code newTitle} không hợp lệ
     */
    public static Book updateTitlePreservingInvariant(Book book, String newTitle) {
        requireBook(book);
        book.setTitle(newTitle);
        return book;
    }

    /**
     * Thử cập nhật tiêu đề và trả về báo cáo bất biến mà không làm gián đoạn luồng gọi.
     *
     * @param book đối tượng sách cần cập nhật (khác {@code null})
     * @param newTitle tiêu đề mới cần thử
     * @return {@link TitleUpdateReport} phản ánh trạng thái sau thao tác
     * @throws IllegalArgumentException nếu {@code book == null}
     */
    public static TitleUpdateReport tryUpdateTitle(Book book, String newTitle) {
        requireBook(book);
        try {
            book.setTitle(newTitle);
            return new TitleUpdateReport(true, book.getId(), book.getTitle(), "Đã cập nhật tiêu đề");
        } catch (IllegalArgumentException rejected) {
            return new TitleUpdateReport(false, book.getId(), book.getTitle(), rejected.getMessage());
        }
    }

    /**
     * Định dạng thông tin {@link Book} thành chuỗi tóm tắt cố định.
     *
     * @param book đối tượng sách cần định dạng (khác {@code null})
     * @return chuỗi dạng {@code Book[id=..., title=..., isbn=..., copies=...]}
     * @throws IllegalArgumentException nếu {@code book == null}
     */
    public static String formatBook(Book book) {
        requireBook(book);
        return "Book[id=" + book.getId()
                + ", title=" + book.getTitle()
                + ", isbn=" + book.getIsbn()
                + ", copies=" + book.getCopies() + "]";
    }

    /** Chạy demo Mở rộng 1 với các ca cố định, không đọc bàn phím. */
    public static void runDemo(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Luồng in out không được là null.");
        }
        Book zeroCopyBook = createInventoryBook(" B2 ", "  Core Java  ", " 9780134685991 ", 0);
        out.println("Khởi tạo biên copies=0: " + formatBook(zeroCopyBook));

        Book multiCopyBook = createInventoryBook("B3", "Effective Java", "9780134685991", 3);
        out.println("Khởi tạo tồn kho hợp lệ: " + formatBook(multiCopyBook));

        TitleUpdateReport validUpdate = tryUpdateTitle(multiCopyBook, "  Effective Java 3rd  ");
        out.println("Đổi tiêu đề hợp lệ -> accepted=" + validUpdate.accepted()
                + ", state=" + validUpdate.id() + " - " + validUpdate.title());

        TitleUpdateReport invalidUpdate = tryUpdateTitle(multiCopyBook, " \t ");
        out.println("Đổi tiêu đề trống -> accepted=" + invalidUpdate.accepted()
                + ", lý do=" + invalidUpdate.detail()
                + ", giữ nguyên=" + invalidUpdate.id() + " - " + invalidUpdate.title());

        printRejectedCreation(out, "ISBN trống", "B4", "Java", "   ", 1);
        printRejectedCreation(out, "Số bản âm (-1)", "B4", "Java", "9780134685991", -1);
    }

    private static void printRejectedCreation(
            PrintStream out, String label, String id, String title, String isbn, int copies) {
        try {
            createInventoryBook(id, title, isbn, copies);
        } catch (IllegalArgumentException rejected) {
            out.println("Từ chối (" + label + "): " + rejected.getMessage());
        }
    }

    private static void requireBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Sách không được là null.");
        }
    }

    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== Mở rộng 1: Book(id, title, isbn, copies) và bảo toàn bất biến ===");
        runDemo(out);
    }
}
