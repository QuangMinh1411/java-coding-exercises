package month2_oop_errors.week5.saturday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.thursday.LibraryService;
import month2_oop_errors.week5.wednesday.Member;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryUseCasesTest {
    private final LibraryService library = new LibraryService();

    @Test
    void findsEitherBookByItsOwnId() {
        Book first = new Book("B1", "Core Java");
        Book second = new Book("B2", "Giải thuật");
        library.addBook(first);
        library.addBook(second);

        assertSame(first, library.findById("B1"));
        assertSame(second, library.findById("B2"));
    }

    @Test
    void rejectsDuplicateBookAndKeepsExistingBooks() {
        Book first = new Book("B1", "Core Java");
        Book second = new Book("B2", "Giải thuật");
        library.addBook(first);
        library.addBook(second);

        assertThrows(IllegalArgumentException.class, () -> library.addBook(new Book("B1", "Java")));

        assertSame(first, library.findById("B1"));
        assertSame(second, library.findById("B2"));
    }

    @Test
    void rejectsNullBookAndAllowsTheNextAdd() {
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));

        Book book = new Book("B1", "Core Java");
        library.addBook(book);
        assertSame(book, library.findById("B1"));
    }

    @Test
    void rejectsNegativeBookCopiesAndAllowsCorrectedInput() {
        assertThrows(IllegalArgumentException.class,
                () -> library.addBook(new Book("B1", "Core Java", "9780134685991", -1)));
        assertNull(library.findById("B1"));

        Book corrected = new Book("B1", "Core Java", "9780134685991", 1);
        library.addBook(corrected);
        assertSame(corrected, library.findById("B1"));
    }

    @Test
    void returnsNullInAnEmptyLibrary() {
        assertNull(library.findById("B1"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"B9", "b1"})
    void returnsNullWhenNoBookIdMatchesExactly(String id) {
        library.addBook(new Book("B1", "Core Java"));

        assertNull(library.findById(id));
    }

    @Test
    void registersDistinctMembersAndRejectsReuseOfEitherId() {
        library.registerMember(new Member("M1", "An"));
        library.registerMember(new Member("M2", "Bình"));

        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M1", "Chi")));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M2", "Dũng")));
    }

    @Test
    void rejectsNullMemberAndAllowsTheNextRegistration() {
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(null));

        Member member = new Member("M1", "An");
        library.registerMember(member);
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(member));
    }

    @Test
    void rejectsBlankMemberIdAndAllowsCorrectedInput() {
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member(" \t ", "An")));

        library.registerMember(new Member("M1", "An"));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("M1", "Bình")));
    }

    @Test
    void bookAndMemberIdsAreSeparate() {
        Book book = new Book("01", "Core Java");
        library.addBook(book);
        library.registerMember(new Member("01", "An"));

        assertSame(book, library.findById("01"));
        assertThrows(IllegalArgumentException.class, () -> library.registerMember(new Member("01", "Bình")));
    }
}
