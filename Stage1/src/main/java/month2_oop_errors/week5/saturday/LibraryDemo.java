package month2_oop_errors.week5.saturday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;
import month2_oop_errors.week5.wednesday.Member;

public class LibraryDemo {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();

        Book book = new Book("B1", "Core Java");
        library.addBook(book);
        System.out.println("Đã thêm sách " + book.getId());

        Member member = new Member("M1", "An");
        library.registerMember(member);
        System.out.println("Đã đăng ký thành viên " + member.getId());

        String bookId = "B1";
        Book found = library.findById(bookId);
        if (found == null) {
            System.out.println("Không tìm thấy sách " + bookId);
        } else {
            System.out.println("Tìm thấy " + found.getId() + " - " + found.getTitle());
        }
    }
}
