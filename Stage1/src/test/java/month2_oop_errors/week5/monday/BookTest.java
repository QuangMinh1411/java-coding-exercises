package month2_oop_errors.week5.monday;

import java.util.Objects;

public class BookTest {
    public static void main(String[] args) {
        Book bookWithoutIsbn = new Book("B1", "Java");
        expectBook(bookWithoutIsbn, "B1", "Java");
        expectInventory(bookWithoutIsbn, null, 0);
        expectBook(new Book(" B1 ", "  Core Java  "), "B1", "Core Java");
        Book bookWithIsbn = new Book("B1", "Java", " 9780134685991 ", 2);
        expectBook(bookWithIsbn, "B1", "Java");
        expectInventory(bookWithIsbn, "9780134685991", 2);
        expectInventory(new Book("B1", "Java", "9780134685991", 0), "9780134685991", 0);

        for (String invalid : new String[]{null, "", " ", "\t\n"}) {
            expectRejected(() -> new Book(invalid, "Java"), "id");
            expectRejected(() -> new Book("B1", invalid), "title");
            expectRejected(() -> new Book("B1", "Java", invalid, 2), "ISBN");
        }
        expectRejected(() -> new Book("B1", "Java", "9780134685991", -1), "Số bản");

        System.out.println("PASS: BookTest");
    }

    private static void expectBook(Book book, String id, String title) {
        if (!id.equals(book.getId()) || !title.equals(book.getTitle())) {
            throw new AssertionError("Getter phải trả về đúng mã và tiêu đề đã lưu.");
        }
    }

    private static void expectInventory(Book book, String isbn, int copies) {
        if (!Objects.equals(isbn, book.getIsbn()) || copies != book.getCopies()) {
            throw new AssertionError("Getter phải trả về đúng ISBN và số bản đã lưu.");
        }
    }

    private static void expectRejected(Runnable createBook, String field) {
        try {
            createBook.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || !expected.getMessage().contains(field)) {
                throw new AssertionError("Thông báo lỗi phải chỉ ra trường " + field, expected);
            }
            return;
        }
        throw new AssertionError("Hàm dựng phải từ chối giá trị sai cho " + field);
    }
}
