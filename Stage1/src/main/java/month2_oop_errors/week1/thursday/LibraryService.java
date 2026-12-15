package month2_oop_errors.week1.thursday;

import month2_oop_errors.week1.monday.Book;
import month2_oop_errors.week1.wednesday.Member;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    /**
     * Thêm sách vào kho sau khi kiểm tra mã trùng.
     *
     * @throws IllegalArgumentException nếu sách là {@code null} hoặc mã sách đã tồn tại
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Sách không được là null.");
        }
        if (findById(book.getId()) != null) {
            throw new IllegalArgumentException("Mã sách đã tồn tại: " + book.getId());
        }
        books.add(book);
    }

    /**
     * Đăng ký thành viên theo mã riêng trong danh sách thành viên.
     *
     * @throws IllegalArgumentException nếu thành viên là {@code null} hoặc mã đã tồn tại
     */
    public void registerMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Thành viên không được là null.");
        }
        for (Member registered : members) {
            if (registered.getId().equals(member.getId())) {
                throw new IllegalArgumentException("Mã thành viên đã tồn tại: " + member.getId());
            }
        }
        members.add(member);
    }

    /**
     * Tìm sách theo mã khớp chính xác.
     *
     * @return sách tìm được hoặc {@code null} nếu kho không có mã này
     */
    public Book findById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    /** Trả về bản sao chỉ đọc của danh sách sách theo thứ tự thêm. */
    List<Book> booksSnapshot() {
        return List.copyOf(books);
    }
}
