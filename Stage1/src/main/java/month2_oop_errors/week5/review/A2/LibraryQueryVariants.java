package month2_oop_errors.week5.review.A2;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;

/**
 * Hoàn tất hợp đồng {@link LibraryService} thêm/tìm sách và các biến thể Bài 2 của Thứ Năm
 * trên {@link List}: tìm không phân biệt hoa/thường, lọc theo từ khóa tiêu đề và thêm hàng loạt
 * nguyên tử (all-or-nothing), kèm phản ví dụ so sánh tham chiếu và thêm nửa chừng.
 */
public final class LibraryQueryVariants {
    private LibraryQueryVariants() {
    }

    /**
     * Biến thể Bài 2 Thứ Năm: tìm sách đầu tiên theo mã không phân biệt hoa/thường sau {@code trim()}.
     *
     * <p>Hợp đồng: {@code books != null} và không chứa phần tử {@code null};
     * nếu {@code id == null} hoặc toàn khoảng trắng trả {@link Optional#empty()};
     * không làm thay đổi danh sách đầu vào.</p>
     *
     * @param books danh sách sách cần tìm
     * @param id mã sách cần đối chiếu
     * @return {@link Optional} chứa {@link Book} khớp đầu tiên hoặc rỗng nếu không tìm thấy
     * @throws IllegalArgumentException nếu {@code books == null} hoặc chứa phần tử {@code null}
     */
    public static Optional<Book> findByIdCaseInsensitive(List<Book> books, String id) {
        requireNonNullBookList(books);
        if (id == null || id.trim().isBlank()) {
            return Optional.empty();
        }
        String normalizedId = id.trim();
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(normalizedId)) {
                return Optional.of(book);
            }
        }
        return Optional.empty();
    }

    /**
     * Biến thể Bài 2 Thứ Năm: lọc danh sách sách có tiêu đề chứa {@code keyword}
     * (không phân biệt hoa/thường sau {@code trim()}), giữ nguyên thứ tự gốc.
     *
     * <p>Hợp đồng: {@code books != null} (không chứa {@code null}), {@code keyword} khác {@code null}
     * và không toàn khoảng trắng; trả về {@link List} bất biến qua {@link List#copyOf}.</p>
     *
     * @param books danh sách sách cần lọc
     * @param keyword từ khóa tìm kiếm trong tiêu đề
     * @return bản sao chỉ đọc chứa các sách khớp
     * @throws IllegalArgumentException nếu {@code books == null}, chứa {@code null}, hoặc {@code keyword} rỗng/null
     */
    public static List<Book> findByTitleKeyword(List<Book> books, String keyword) {
        requireNonNullBookList(books);
        if (keyword == null || keyword.trim().isBlank()) {
            throw new IllegalArgumentException("Từ khóa tìm kiếm không được để trống.");
        }
        String needle = keyword.trim().toLowerCase(Locale.ROOT);
        List<Book> matches = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(needle)) {
                matches.add(book);
            }
        }
        return List.copyOf(matches);
    }

    /**
     * Biến thể Bài 2 Thứ Năm: thêm danh sách sách vào {@link LibraryService} theo cơ chế nguyên tử
     * (all-or-nothing): kiểm tra toàn bộ lô trước khi thêm bất kỳ cuốn nào.
     *
     * <p>Hợp đồng: chấp nhận {@code batch} rỗng (trả về {@code 0}); ném {@link IllegalArgumentException}
     * nếu {@code library == null}, {@code batch == null}, có phần tử {@code null}, mã trùng ngay trong
     * {@code batch}, hoặc mã đã tồn tại trong {@code library}. Khi bị từ chối, trạng thái
     * {@code library} giữ nguyên hoàn toàn.</p>
     *
     * @param library dịch vụ thư viện đích
     * @param batch danh sách sách cần thêm
     * @return số sách đã được thêm vào thư viện
     * @throws IllegalArgumentException nếu bất kỳ điều kiện tiền kiểm nào bị vi phạm
     */
    public static int addBooksAtomically(LibraryService library, List<Book> batch) {
        if (library == null) {
            throw new IllegalArgumentException("Thư viện không được là null.");
        }
        if (batch == null) {
            throw new IllegalArgumentException("Danh sách sách cần thêm không được là null.");
        }
        Set<String> seenIds = new HashSet<>();
        for (Book book : batch) {
            if (book == null) {
                throw new IllegalArgumentException("Sách trong lô không được là null.");
            }
            if (!seenIds.add(book.getId())) {
                throw new IllegalArgumentException("Mã sách bị trùng trong cùng lô: " + book.getId());
            }
            if (library.findById(book.getId()) != null) {
                throw new IllegalArgumentException("Mã sách đã tồn tại trong thư viện: " + book.getId());
            }
        }
        for (Book book : batch) {
            library.addBook(book);
        }
        return batch.size();
    }

    /**
     * Trả về bản sao bất biến của danh sách sách để tránh rò rỉ tham chiếu nội bộ.
     *
     * @param books danh sách nguồn (khác {@code null}, không chứa {@code null})
     * @return {@link List} chỉ đọc tạo bởi {@link List#copyOf}
     * @throws IllegalArgumentException nếu {@code books == null} hoặc chứa {@code null}
     */
    public static List<Book> immutableSnapshot(List<Book> books) {
        requireNonNullBookList(books);
        return List.copyOf(books);
    }

    /**
     * Phản ví dụ 2 (so sánh chuỗi bằng {@code ==}): kiểm tra {@code book.getId() == id}
     * thay vì {@code equals()}. Khi {@code id} là một đối tượng {@link String} mới
     * ({@code new String("B1")}), hàm trả {@code null} dù {@code "B1"} có trong danh sách.
     */
    public static Book wrongFindByIdUsingReferenceEquality(List<Book> books, String id) {
        requireNonNullBookList(books);
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    /**
     * Phản ví dụ 3 (thêm lô không kiểm tra trước): gọi thẳng {@link LibraryService#addBook}
     * trong vòng lặp khiến các sách đứng trước bị thêm dở dang vào {@code library} trước khi
     * phần tử lỗi phía sau ném ngoại lệ.
     */
    public static void wrongNonAtomicBatchAdd(LibraryService library, List<Book> batch) {
        if (library == null || batch == null) {
            throw new IllegalArgumentException("Thư viện và lô sách không được là null.");
        }
        for (Book book : batch) {
            library.addBook(book);
        }
    }

    private static void requireNonNullBookList(List<Book> books) {
        if (books == null) {
            throw new IllegalArgumentException("Danh sách sách không được là null.");
        }
        for (Book book : books) {
            if (book == null) {
                throw new IllegalArgumentException("Danh sách sách không được chứa phần tử null.");
            }
        }
    }
}
