package month2_oop_errors.week1.friday;

import month2_oop_errors.week1.monday.Book;

public class BookInvariantDemo {
    public static void main(String[] args) {
        Book book = new Book("B1", "Java");
        book.setTitle("Core Java");

        System.out.println("Trước khi thử đổi tiêu đề: " + book.getId() + " - " + book.getTitle());
        try {
            book.setTitle("   ");
        } catch (IllegalArgumentException exception) {
            System.out.println("Từ chối cập nhật. " + exception.getMessage());
        }
        System.out.println("Sau khi thử đổi tiêu đề: " + book.getId() + " - " + book.getTitle());
    }
}
