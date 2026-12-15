package month2_oop_errors.week1.thursday;

import month2_oop_errors.week1.monday.Book;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryServiceTest {
    private final LibraryService library = new LibraryService();

    @Test
    void findsTheBookThatWasAdded() {
        Book book = new Book("B1", "Lập trình Java");
        library.addBook(book);

        assertSame(book, library.findById("B1"));
    }

    @Test
    void returnsNullForAnUnknownId() {
        library.addBook(new Book("B1", "Lập trình Java"));

        assertNull(library.findById("B9"));
    }

    @Test
    void rejectingADuplicateIdLeavesTheBookListUnchanged() {
        Book original = new Book("B1", "Lập trình Java");
        Book other = new Book("B2", "Giải thuật");
        Book duplicate = new Book("B1", "Cấu trúc dữ liệu");
        library.addBook(original);
        library.addBook(other);
        List<Book> before = library.booksSnapshot();
        assertEquals(List.of(original, other), before);

        assertThrows(IllegalArgumentException.class, () -> library.addBook(duplicate));

        assertEquals(before, library.booksSnapshot());
    }

    @Test
    void returnsNullForAnEmptyLibrary() {
        assertNull(library.findById("B1"));
    }
}
