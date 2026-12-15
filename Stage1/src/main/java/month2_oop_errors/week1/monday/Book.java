package month2_oop_errors.week1.monday;

public final class Book {
    private final String id;
    private String title;
    private final String isbn;
    private final int copies;

    /** Tạo bản ghi chỉ có mã và tiêu đề, chưa gán ISBN và có 0 bản. */
    public Book(String id, String title) {
        this.id = requireText(id, "id");
        this.title = requireText(title, "title");
        this.isbn = null;
        this.copies = 0;
    }

    /** Tạo bản ghi có ISBN và số bản không âm. */
    public Book(String id, String title, String isbn, int copies) {
        this.id = requireText(id, "id");
        this.title = requireText(title, "title");
        this.isbn = requireText(isbn, "ISBN");
        if (copies < 0) {
            throw new IllegalArgumentException("Số bản không được âm.");
        }
        this.copies = copies;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    /** Cập nhật tiêu đề sau khi kiểm tra hợp lệ. */
    public void setTitle(String title) {
        this.title = requireText(title, "title");
    }

    /** Trả về null nếu sách được tạo bằng hàm dựng hai đối số. */
    public String getIsbn() {
        return isbn;
    }

    public int getCopies() {
        return copies;
    }

    private static String requireText(String value, String field) {
        String trimmed = value == null ? "" : value.trim();
        if (trimmed.isBlank()) {
            throw new IllegalArgumentException(field + " không được để trống.");
        }
        return trimmed;
    }
}
