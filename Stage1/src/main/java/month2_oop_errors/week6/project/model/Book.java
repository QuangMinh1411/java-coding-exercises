package month2_oop_errors.week6.project.model;

/** Mỗi mã ứng với một bản sách vật lý. */
public record Book(String id, String title) {
    public Book {
        id = Text.required(id, "Mã sách");
        title = Text.required(title, "Tên sách");
    }
}
