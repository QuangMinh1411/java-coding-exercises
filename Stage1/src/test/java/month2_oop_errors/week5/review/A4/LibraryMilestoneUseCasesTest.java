package month2_oop_errors.week5.review.A4;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;
import month2_oop_errors.week5.wednesday.Member;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Bộ kiểm thử mốc dự án A4 tuần 5 cho 3 use case đã cài đặt
 * (Thêm sách, Đăng ký thành viên, Tìm sách) và 2 ca đầu vào lỗi bổ sung của Bài 2 buổi D6.
 * Không chứa test placeholder cho 2 use case backlog (Mượn sách, Trả sách).
 */
class LibraryMilestoneUseCasesTest {
    private static final String VALID_ISBN = "9780134685991";
    private final LibraryService library = new LibraryService();

    @Test
    void addsMultipleBooksAndFindsEachByExactId() {
        Book first = new Book("B1", "Core Java", VALID_ISBN, 2);
        Book second = new Book("B2", "Giải thuật", "9780262046305", 1);

        library.addBook(first);
        library.addBook(second);

        assertAll(
                () -> assertSame(first, library.findById("B1")),
                () -> assertSame(second, library.findById("B2"))
        );
    }

    @Test
    void rejectsDuplicateBookIdAndPreservesExistingCatalog() {
        Book first = new Book("B1", "Core Java");
        Book second = new Book("B2", "Giải thuật");
        library.addBook(first);
        library.addBook(second);

        assertThrows(IllegalArgumentException.class, () -> library.addBook(new Book("B1", "Java khác")));

        assertAll(
                () -> assertSame(first, library.findById("B1")),
                () -> assertSame(second, library.findById("B2")),
                () -> assertEquals("Core Java", library.findById("B1").getTitle())
        );
    }

    @Test
    void rejectsNullBookAndAllowsSubsequentValidAdd() {
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));

        Book validBook = new Book("B1", "Core Java");
        library.addBook(validBook);

        assertSame(validBook, library.findById("B1"));
    }

    @Test
    void returnsNullWhenSearchingEmptyLibraryOrNullId() {
        assertAll(
                () -> assertNull(library.findById("B1")),
                () -> assertNull(library.findById(null))
        );
    }

    @ParameterizedTest(name = "[{index}] Không khớp findById(\"{0}\")")
    @ValueSource(strings = {"B9", "b1", " B1 "})
    void returnsNullWhenIdDoesNotMatchExactly(String candidateId) {
        library.addBook(new Book("B1", "Core Java"));

        assertNull(library.findById(candidateId));
    }

    @Test
    void registersDistinctMembersAndRejectsDuplicateIds() {
        library.registerMember(new Member("M1", "An"));
        library.registerMember(new Member("M2", "Bình"));

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M1", "Chi"))),
                () -> assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M2", "Dũng")))
        );
    }

    @Test
    void rejectsNullMemberAndAllowsSubsequentValidRegistration() {
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(null));

        Member an = new Member("M1", "An");
        library.registerMember(an);

        assertThrows(IllegalArgumentException.class, () -> library.registerMember(an));
    }

    @Test
    void keepsBookAndMemberNamespacesIndependent() {
        Book book = new Book("01", "Core Java");
        library.addBook(book);
        library.registerMember(new Member("01", "An"));

        assertSame(book, library.findById("01"));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("01", "Bình")));
    }

    @Test
    void d6ErrorCase1RejectsNegativeBookCopiesAndRecoversWithValidCopies() {
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> library.addBook(new Book("B1", "Core Java", VALID_ISBN, -1)));

        assertAll(
                () -> assertEquals("Số bản không được âm.", thrown.getMessage()),
                () -> assertNull(library.findById("B1"))
        );

        Book corrected = new Book("B1", "Core Java", VALID_ISBN, 1);
        library.addBook(corrected);
        assertSame(corrected, library.findById("B1"));
    }

    @Test
    void d6ErrorCase2RejectsWhitespaceAndTabMemberIdAndRecoversWithValidMember() {
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> library.registerMember(new Member(" \t ", "An")));

        assertEquals("id không được để trống.", thrown.getMessage());

        library.registerMember(new Member("M1", "An"));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M1", "Bình")));
    }

    @Test
    void seededMilestoneLibraryContainsInitialBooksAndRejectsReuse() {
        LibraryService seeded = LibraryMilestoneDemo.createSeededLibrary();

        assertAll(
                () -> assertNotNull(seeded.findById("B1")),
                () -> assertNotNull(seeded.findById("B2")),
                () -> assertThrows(IllegalArgumentException.class, () -> seeded.registerMember(new Member("M1", "Khác")))
        );
    }
}
