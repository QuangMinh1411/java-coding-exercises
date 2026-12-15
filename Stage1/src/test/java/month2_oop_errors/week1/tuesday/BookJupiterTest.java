package month2_oop_errors.week1.tuesday;

import month2_oop_errors.week1.monday.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookJupiterTest {
    private static final String VALID_ISBN = "9780134685991";

    @Test
    void createsBookWithValidInput() {
        assertDoesNotThrow(() -> new Book("B1", "Java"));
    }

    @Test
    void gettersReturnTrimmedValues() {
        Book book = new Book(" B1 ", " Java ", " 9780134685991 ", 0);

        assertAll(
                () -> assertEquals("B1", book.getId()),
                () -> assertEquals("Java", book.getTitle()),
                () -> assertEquals("9780134685991", book.getIsbn()),
                () -> assertEquals(0, book.getCopies())
        );
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("invalidConstructorInputs")
    void rejectsInvalidConstructorInput(String scenario, String id, String title, String isbn, int copies) {
        assertThrows(IllegalArgumentException.class, () -> new Book(id, title, isbn, copies), scenario);
    }

    private static Stream<Arguments> invalidConstructorInputs() {
        return Stream.of(
                Arguments.of("ID trống", " ", "Java", VALID_ISBN, 0),
                Arguments.of("Tiêu đề trống", "B1", " ", VALID_ISBN, 0),
                Arguments.of("ISBN trống", "B1", "Java", " ", 0),
                Arguments.of("Số bản bằng -1", "B1", "Java", VALID_ISBN, -1)
        );
    }
}
