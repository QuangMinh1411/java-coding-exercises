package month2_oop_errors.week6.thursday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryServiceTest {
    private final LibraryService library = new LibraryService();

    @BeforeEach
    void registerBookAndMembers() {
        library.addBook(new Book("B1", "Core Java", "9780137673629", 1));
        library.registerMember(new Member("M1", "An"));
        library.registerMember(new Member("M2", "Bình"));
    }

    @Test
    void rejectsAnotherBorrowerUntilTheBookIsReturned() {
        library.borrow("B1", "M1");
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M2"));

        Loan firstLoan = library.returnBook("B1");
        assertAll(
                () -> assertEquals("B1", firstLoan.getBookId()),
                () -> assertEquals("M1", firstLoan.getMemberId()),
                () -> assertTrue(firstLoan.isReturned())
        );

        library.borrow("B1", "M2");
        assertEquals("M2", library.returnBook("B1").getMemberId());
    }

    @Test
    void rejectsBorrowingAnUnknownBook() {
        assertThrows(IllegalArgumentException.class, () -> library.borrow("B9", "M1"));
    }

    @Test
    void rejectsAnUnknownMemberWithoutReservingTheBook() {
        assertThrows(IllegalArgumentException.class, () -> library.borrow("B1", "M9"));

        library.borrow("B1", "M1");
        assertEquals("M1", library.returnBook("B1").getMemberId());
    }

    @Test
    void rejectsReturningAnUnknownBook() {
        assertThrows(IllegalArgumentException.class, () -> library.returnBook("B9"));
    }

    @Test
    void returningTheSameLoanTwiceLeavesOnlyOneCopyAvailable() {
        library.borrow("B1", "M1");
        library.returnBook("B1");

        assertThrows(IllegalStateException.class, () -> library.returnBook("B1"));

        library.borrow("B1", "M2");
        assertThrows(IllegalStateException.class, () -> library.borrow("B1", "M1"));
        assertEquals("M2", library.returnBook("B1").getMemberId());
    }

    @Test
    void allowsIndependentLoansForDifferentCopiesOfTheSameTitle() {
        library.addBook(new Book("B2", "Core Java", "9780137673629", 1));

        library.borrow("B1", "M1");
        library.borrow("B2", "M2");

        assertEquals("M1", library.returnBook("B1").getMemberId());
        assertEquals("M2", library.returnBook("B2").getMemberId());
    }
}
