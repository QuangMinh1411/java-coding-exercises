package month2_oop_errors.week5.review.A2;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoundaryVariantsTest {

    // 1. Thứ Tư – Member, Loan & biến thể Bài 2 (LocalDate)
    @Test
    void memberAndLoanKeepIndependentStateAndIdempotentMarkReturned() {
        Member an = new Member("M01", "An");
        Member binh = new Member("M02", "Bình");
        Loan loan1 = LoanPeriodVariants.createLoanForMember("B01", an, false);
        Loan loan2 = LoanPeriodVariants.createLoanForMember("B02", binh, false);

        loan1.markReturned();
        loan1.markReturned();

        assertAll(
                () -> assertTrue(loan1.isReturned()),
                () -> assertFalse(loan2.isReturned()),
                () -> assertEquals("M01", loan1.getMemberId()),
                () -> assertEquals("M02", loan2.getMemberId()),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.createLoanForMember("B01", null, false))
        );
    }

    @ParameterizedTest(name = "[{index}] {0} -> {1} = {2} ngày")
    @CsvSource({
            "2026-12-16, 2026-12-16, 0",
            "2024-02-28, 2024-02-29, 1",
            "2024-02-28, 2024-04-01, 33",
            "2025-02-28, 2025-03-01, 1",
            "2026-12-29, 2027-01-05, 7"
    })
    void calculatesLoanDaysAcrossBoundaryDates(LocalDate borrowedOn, LocalDate dueOn, long expectedDays) {
        assertEquals(expectedDays, LoanPeriodVariants.calculateLoanDays(borrowedOn, dueOn));
    }

    @Test
    void dueDateAndOverdueVariantsHandleExactBoundaries() {
        LocalDate borrowedOn = LocalDate.of(2024, 2, 28);
        LocalDate dueOn = LoanPeriodVariants.calculateDueDate(borrowedOn, 2);

        assertAll(
                () -> assertEquals(borrowedOn, LoanPeriodVariants.calculateDueDate(borrowedOn, 0)),
                () -> assertEquals(LocalDate.of(2024, 3, 1), dueOn),
                () -> assertFalse(LoanPeriodVariants.isOverdue(dueOn, dueOn.minusDays(1))),
                () -> assertFalse(LoanPeriodVariants.isOverdue(dueOn, dueOn)),
                () -> assertTrue(LoanPeriodVariants.isOverdue(dueOn, dueOn.plusDays(1))),
                () -> assertEquals(0L, LoanPeriodVariants.calculateOverdueDays(dueOn, dueOn.minusDays(1))),
                () -> assertEquals(0L, LoanPeriodVariants.calculateOverdueDays(dueOn, dueOn)),
                () -> assertEquals(4L, LoanPeriodVariants.calculateOverdueDays(dueOn, dueOn.plusDays(4)))
        );
    }

    @Test
    void rejectsInvalidDatesAndOverflowInLoanVariants() {
        LocalDate today = LocalDate.of(2026, 12, 16);

        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.calculateLoanDays(today, today.minusDays(1))),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.calculateLoanDays(null, today)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.calculateDueDate(null, 5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.calculateDueDate(today, -1)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.calculateDueDate(LocalDate.MAX, 1)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.isOverdue(null, today)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LoanPeriodVariants.calculateOverdueDays(today, null))
        );
    }

    // 2. Thứ Năm – LibraryService & biến thể Bài 2 (List)
    @Test
    void libraryServiceSeparatesNamespacesAndMatchesExactCase() {
        LibraryService library = new LibraryService();
        Book book = new Book("B1", "Core Java");
        library.addBook(book);
        library.registerMember(new Member("B1", "An"));

        assertAll(
                () -> assertSame(book, library.findById("B1")),
                () -> assertNull(library.findById("b1")),
                () -> assertNull(library.findById(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> library.addBook(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> library.addBook(new Book("B1", "Duplicate")))
        );
    }

    @Test
    void queryVariantsSupportCaseInsensitiveIdAndImmutableKeywordMatches() {
        Book b1 = new Book("B1", "Lập trình Java");
        Book b2 = new Book("B2", "Giải thuật");
        Book b3 = new Book("B3", "Java nâng cao");
        List<Book> catalog = LibraryQueryVariants.immutableSnapshot(List.of(b1, b2, b3));

        List<Book> javaBooks = LibraryQueryVariants.findByTitleKeyword(catalog, "  JAVA ");

        assertAll(
                () -> assertSame(b1, LibraryQueryVariants.findByIdCaseInsensitive(catalog, "  b1 ").orElseThrow()),
                () -> assertTrue(LibraryQueryVariants.findByIdCaseInsensitive(catalog, " ").isEmpty()),
                () -> assertTrue(LibraryQueryVariants.findByIdCaseInsensitive(catalog, null).isEmpty()),
                () -> assertEquals(List.of(b1, b3), javaBooks),
                () -> assertThrows(UnsupportedOperationException.class, () -> javaBooks.add(b2)),
                () -> assertThrows(UnsupportedOperationException.class, catalog::clear)
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsBlankKeywordAndInvalidBookLists(String invalidKeyword) {
        List<Book> catalog = List.of(new Book("B1", "Java"));

        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.findByTitleKeyword(catalog, invalidKeyword)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.findByIdCaseInsensitive(null, "B1")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.findByIdCaseInsensitive(Arrays.asList((Book) null), "B1")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.immutableSnapshot(null))
        );
    }

    @Test
    void atomicBatchAddAcceptsEmptyAndValidBatchesAndLeavesLibraryUnchangedOnFailure() {
        LibraryService library = new LibraryService();
        Book b1 = new Book("B1", "Java");
        Book b2 = new Book("B2", "Cấu trúc dữ liệu");
        Book b3 = new Book("B3", "Giải thuật");

        assertEquals(0, LibraryQueryVariants.addBooksAtomically(library, List.of()));
        assertEquals(1, LibraryQueryVariants.addBooksAtomically(library, List.of(b1)));

        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.addBooksAtomically(library, List.of(b2, new Book("B1", "Trùng kho")))),
                () -> assertNull(library.findById("B2")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.addBooksAtomically(library, List.of(b2, new Book("B2", "Trùng trong lô")))),
                () -> assertNull(library.findById("B2")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.addBooksAtomically(library, Arrays.asList(b2, null))),
                () -> assertNull(library.findById("B2")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.addBooksAtomically(null, List.of(b3))),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> LibraryQueryVariants.addBooksAtomically(library, null))
        );

        assertEquals(2, LibraryQueryVariants.addBooksAtomically(library, List.of(b2, b3)));
        assertSame(b2, library.findById("B2"));
        assertSame(b3, library.findById("B3"));
    }

    // 3. Các phản ví dụ được giữ lại để đối chiếu lỗi sai vs cài đặt đúng
    @Test
    void counterexample1DayOfMonthDiffFailsAcrossLeapMonthAndYearBoundaries() {
        LocalDate leapStart = LocalDate.of(2024, 2, 28);
        LocalDate leapEnd = LocalDate.of(2024, 4, 1);
        LocalDate yearEnd = LocalDate.of(2026, 12, 29);
        LocalDate nextYear = LocalDate.of(2027, 1, 5);

        assertAll(
                () -> assertEquals(-27, LoanPeriodVariants.wrongLoanDaysByDayOfMonthDiff(leapStart, leapEnd)),
                () -> assertEquals(33L, LoanPeriodVariants.calculateLoanDays(leapStart, leapEnd)),
                () -> assertEquals(-24, LoanPeriodVariants.wrongLoanDaysByDayOfMonthDiff(yearEnd, nextYear)),
                () -> assertEquals(7L, LoanPeriodVariants.calculateLoanDays(yearEnd, nextYear))
        );
    }

    @Test
    void counterexample2ReferenceEqualityMissesDistinctStringInstance() {
        LibraryService library = new LibraryService();
        Book b1 = new Book("B1", "Java");
        library.addBook(b1);
        List<Book> catalog = List.of(b1);
        String distinctStringInstance = new String("B1");

        assertAll(
                () -> assertNull(LibraryQueryVariants.wrongFindByIdUsingReferenceEquality(catalog, distinctStringInstance)),
                () -> assertSame(b1, library.findById(distinctStringInstance))
        );
    }

    @Test
    void counterexample3NonAtomicBatchLeaksPartialStateBeforeThrowing() {
        LibraryService brokenLibrary = new LibraryService();
        brokenLibrary.addBook(new Book("B1", "Java"));
        Book b4 = new Book("B4", "Bị rò rỉ vào kho");

        assertThrows(IllegalArgumentException.class,
                () -> LibraryQueryVariants.wrongNonAtomicBatchAdd(
                        brokenLibrary, List.of(b4, new Book("B1", "Trùng mã"))));

        assertNotNull(brokenLibrary.findById("B4"));
    }
}
