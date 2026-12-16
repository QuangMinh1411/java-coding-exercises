package month2_oop_errors.week5.friday;

import month2_oop_errors.week5.monday.Book;

/** Phiên bản lỗi có chủ đích để tái hiện setter thiếu kiểm tra. */
final class BookWithUncheckedTitle {
    private final String id;
    private String title;

    BookWithUncheckedTitle(String id, String title) {
        Book validatedBook = new Book(id, title);
        this.id = validatedBook.getId();
        this.title = validatedBook.getTitle();
    }

    String getId() {
        return id;
    }

    String getTitle() {
        return title;
    }

    void setTitle(String title) {
        this.title = title;
    }
}
