package month2_oop_errors.week5.friday;

import month2_oop_errors.week5.monday.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.Consumer;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookInvariantTest {
    @Test
    void bothConstructorsStoreValidIdAndTitle() {
        Book basicBook = new Book(" B1 ", " Java ");
        Book inventoryBook = new Book(" B2 ", " Core Java ", "9780134685991", 2);

        assertEquals("B1", basicBook.getId());
        assertEquals("Java", basicBook.getTitle());
        assertEquals("B2", inventoryBook.getId());
        assertEquals("Core Java", inventoryBook.getTitle());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void bothConstructorsRejectInvalidIdOrTitle(String invalid) {
        assertThrows(IllegalArgumentException.class, () -> new Book(invalid, "Java"));
        assertThrows(IllegalArgumentException.class, () -> new Book("B1", invalid));
        assertThrows(IllegalArgumentException.class, () -> new Book(invalid, "Java", "9780134685991", 2));
        assertThrows(IllegalArgumentException.class, () -> new Book("B1", invalid, "9780134685991", 2));
    }

    @Test
    void acceptsValidTitleAndKeepsTheId() {
        Book book = new Book("B1", "Java");

        book.setTitle(" Core Java ");

        assertEquals("B1", book.getId());
        assertEquals("Core Java", book.getTitle());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidTitleAndKeepsThePreviousState(String invalid) {
        if (Boolean.getBoolean("book.regression.useBrokenSetter")) {
            BookWithUncheckedTitle book = new BookWithUncheckedTitle("B1", "Java");
            assertTitleInvariant(invalid, book::setTitle, book::getId, book::getTitle);
            return;
        }

        Book book = new Book("B1", "Java");
        assertTitleInvariant(invalid, book::setTitle, book::getId, book::getTitle);
    }

    private static void assertTitleInvariant(
            String invalid, Consumer<String> setTitle, Supplier<String> getId, Supplier<String> getTitle) {
        setTitle.accept("Core Java");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> setTitle.accept(invalid)),
                () -> assertEquals("B1", getId.get()),
                () -> assertEquals("Core Java", getTitle.get())
        );
    }
}
