package month2_oop_errors.week7.monday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
    private final LibraryService library = new LibraryService();

    @Test
    void returningB9WithoutALoanThrowsWithTheBookId() {
        LoanNotFoundException error = assertThrowsExactly(LoanNotFoundException.class,
                () -> library.returnBook("B9"));

        assertEquals("B9", error.getBookId());
        assertNull(error.getLoanId());
        assertEquals("Không có khoản mượn đang mở cho sách: B9", error.getMessage());
    }

    @Test
    void returningACatalogBookWithoutALoanAlsoThrows() {
        library.addBook(new Book("B9", "Java"));

        LoanNotFoundException error = assertThrowsExactly(LoanNotFoundException.class,
                () -> library.returnBook("B9"));

        assertEquals("B9", error.getBookId());
        assertEquals("Không có khoản mượn đang mở cho sách: B9", error.getMessage());
    }

    @Test
    void failedReturnLeavesOtherLoansOpenAndSuccessfulReturnClosesTheLoan() {
        library.addBook(new Book("B1", "Java"));
        library.registerMember(new Member("M1", "An"));
        library.borrow("B1", "M1");

        assertThrows(LoanNotFoundException.class, () -> library.returnBook("B9"));

        Loan returned = library.returnBook("B1");
        assertNotNull(returned);
        assertEquals("B1", returned.getBookId());
        assertEquals("M1", returned.getMemberId());
        assertTrue(returned.isReturned());
        LoanNotFoundException error = assertThrows(LoanNotFoundException.class,
                () -> library.returnBook("B1"));
        assertEquals("B1", error.getBookId());

        library.borrow("B1", "M1");
        assertTrue(library.returnBook("B1").isReturned());
    }

    @Test
    void invalidBookIdsAreRejectedBeforeLookingUpALoan() {
        assertThrows(IllegalArgumentException.class, () -> library.returnBook(null));
        assertThrows(IllegalArgumentException.class, () -> library.returnBook(" "));
    }
}
