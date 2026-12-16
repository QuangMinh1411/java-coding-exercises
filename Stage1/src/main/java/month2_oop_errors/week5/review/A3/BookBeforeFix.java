package month2_oop_errors.week5.review.A3;

import month2_oop_errors.week5.monday.Book;

/**
 * Phiên bản lỗi có chủ đích cho hồ sơ debug A3 ("Bảo vệ bất biến Book").
 *
 * <p>Hàm dựng kiểm tra hợp lệ {@code id} và {@code title} thông qua {@link Book},
 * nhưng {@link #setTitle(String)} gán trực tiếp tham số mà không gọi kiểm tra và {@code trim()},
 * làm hỏng bất biến tiêu đề khác rỗng của đối tượng sau khi khởi tạo.</p>
 */
public final class BookBeforeFix {
    private final String id;
    private String title;

    public BookBeforeFix(String id, String title) {
        Book validated = new Book(id, title);
        this.id = validated.getId();
        this.title = validated.getTitle();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    /** Lỗi có chủ đích: gán trực tiếp mà không kiểm tra null/blank và không chuẩn hóa trim(). */
    public void setTitle(String title) {
        this.title = title;
    }
}
