package month2_oop_errors.week6.review.A2;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week6.thursday.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("A2 thứ Năm: nhiều bản sách và các chuyển trạng thái mượn/trả")
class BorrowReturnTest {
    private LibraryService library;

    @BeforeEach
    void setUp() {
        library = new LibraryService();
        library.addBook(new Book("B1", "Core Java", "9780137673629", 1));
        library.addBook(new Book("B2", "Core Java", "9780137673629", 1));
        library.registerMember(new Member("M1", "An"));
        library.registerMember(new Member("M2", "Bình"));
    }

    @Test
    @DisplayName("Hai bản cùng ISBN có lượt mượn độc lập; trả một bản không mở bản kia")
    void sameIsbnCopiesRemainIndependent() {
        library.borrow("B1", "M1");
        library.borrow("B2", "M2");
        Loan first = library.returnBook("B1");
        assertAll(() -> assertEquals("B1", first.getBookId()),
                () -> assertEquals("M1", first.getMemberId()), () -> assertTrue(first.isReturned()));
        assertThrows(IllegalStateException.class, () -> library.borrow("B2", "M1"));
        library.borrow("B1", "M2");
        Loan second = library.returnBook("B1");
        assertNotSame(first, second);
        assertEquals("M2", second.getMemberId());
        assertTrue(first.isReturned());
        assertEquals("M2", library.returnBook("B2").getMemberId());
    }

    @Test
    @DisplayName("Mượn trùng bởi cùng người hoặc người khác không ghi đè lượt ban đầu")
    void duplicateBorrowKeepsOriginalBorrower() {
        library.borrow("B1", "M1");
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M1"));
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M2"));
        assertEquals("M1", library.returnBook("B1").getMemberId());
    }

    @Test
    @DisplayName("Trả khi chưa mượn hoặc trả hai lần không tạo thêm khả năng mượn")
    void invalidReturnsDoNotCreateAvailability() {
        assertThrows(IllegalStateException.class, () -> library.returnBook("B1"));
        library.borrow("B1", "M1");
        library.returnBook("B1");
        assertThrows(IllegalStateException.class, () -> library.returnBook("B1"));
        library.borrow("B1", "M2");
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M1"));
        assertEquals("M2", library.returnBook("B1").getMemberId());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "B9", "b1", " B1 "})
    @DisplayName("Mã sách không khớp chính xác bị từ chối, không ảnh hưởng lượt đang mở")
    void invalidBookIdsPreserveExistingLoan(String bookId) {
        library.borrow("B1", "M1");
        assertThrows(IllegalArgumentException.class, () -> library.borrow(bookId, "M2"));
        assertThrows(IllegalArgumentException.class, () -> library.returnBook(bookId));
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M2"));
        assertEquals("M1", library.returnBook("B1").getMemberId());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "M9", "m1", " M1 "})
    @DisplayName("Thành viên không hợp lệ không chiếm chỗ của bản sách")
    void invalidMemberDoesNotReserveBook(String memberId) {
        assertThrows(IllegalArgumentException.class, () -> library.borrow("B1", memberId));
        library.borrow("B1", "M1");
        assertEquals("M1", library.returnBook("B1").getMemberId());
    }

    @Test
    @DisplayName("Đăng ký trùng hoặc null không thay đổi danh mục và lượt mượn")
    void invalidRegistrationKeepsState() {
        library.borrow("B1", "M1");
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(null));
        assertThrows(IllegalArgumentException.class, () -> library.addBook(new Book("B1", "Khác")));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M1", "Khác")));
        assertEquals("M1", library.returnBook("B1").getMemberId());
        library.borrow("B1", "M2");
        assertEquals("M2", library.returnBook("B1").getMemberId());
    }

    @Test
    @DisplayName("Một thành viên có thể mượn hai bản khác mã cùng lúc")
    void oneMemberMayBorrowBothCopies() {
        library.borrow("B1", "M1");
        library.borrow("B2", "M1");
        assertEquals("M1", library.returnBook("B1").getMemberId());
        assertEquals("M1", library.returnBook("B2").getMemberId());
    }
}
