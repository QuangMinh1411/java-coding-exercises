package month2_oop_errors.week5.review.A1;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.review.A1.BookInventoryExtension.TitleUpdateReport;
import month2_oop_errors.week5.review.A1.ParameterizedValidationExtension.BookValidationCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookParameterizedExtensionTest {
    private static final String VALID_ISBN = "9780134685991";

    @ParameterizedTest(name = "[{index}] Chuẩn hóa hợp lệ: id=''{0}'', copies={3}")
    @CsvSource({
            "'B1', 'Java', '9780134685991', 0",
            "' B2 ', '  Core Java  ', ' 9780134685991 ', 1",
            "'B3', 'Effective Java', '978-0-13-468599-1', 25"
    })
    void createsNormalizedInventoryBooks(String rawId, String rawTitle, String rawIsbn, int copies) {
        Book book = BookInventoryExtension.createInventoryBook(rawId, rawTitle, rawIsbn, copies);

        assertAll(
                () -> assertEquals(rawId.trim(), book.getId()),
                () -> assertEquals(rawTitle.trim(), book.getTitle()),
                () -> assertEquals(rawIsbn.trim(), book.getIsbn()),
                () -> assertEquals(copies, book.getCopies())
        );
    }

    @ParameterizedTest(name = "[{index}] Từ chối đầu vào sai: {0}")
    @MethodSource("invalidInventoryCases")
    void rejectsInvalidInventoryConstructorInputs(
            String scenario, String id, String title, String isbn, int copies, String expectedKeyword) {
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> BookInventoryExtension.createInventoryBook(id, title, isbn, copies),
                scenario);

        assertTrue(
                thrown.getMessage() != null && thrown.getMessage().contains(expectedKeyword),
                () -> "Thông báo lỗi phải chứa '" + expectedKeyword + "' nhưng là: " + thrown.getMessage());
    }

    @ParameterizedTest(name = "[{index}] Chấp nhận biên copies={0}")
    @ValueSource(ints = {0, 1, 100, Integer.MAX_VALUE})
    void acceptsValidCopiesBoundaries(int copies) {
        Book book = BookInventoryExtension.createInventoryBook("B1", "Java", VALID_ISBN, copies);
        assertEquals(copies, book.getCopies());
    }

    @ParameterizedTest(name = "[{index}] Từ chối copies âm={0}")
    @ValueSource(ints = {-1, -42, Integer.MIN_VALUE})
    void rejectsNegativeCopiesBoundaries(int copies) {
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> BookInventoryExtension.createInventoryBook("B1", "Java", VALID_ISBN, copies));
        assertTrue(thrown.getMessage().contains("Số bản"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejectsInvalidTitleUpdatesAndKeepsOriginalState(String invalidTitle) {
        Book book = BookInventoryExtension.createInventoryBook("B1", "Java", VALID_ISBN, 2);

        TitleUpdateReport report = BookInventoryExtension.tryUpdateTitle(book, invalidTitle);

        assertAll(
                () -> assertFalse(report.accepted()),
                () -> assertEquals("B1", report.id()),
                () -> assertEquals("Java", report.title()),
                () -> assertEquals("Java", book.getTitle()),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> BookInventoryExtension.updateTitlePreservingInvariant(book, invalidTitle)),
                () -> assertEquals("Java", book.getTitle())
        );
    }

    @Test
    void evaluatesAllDefaultValidationCasesWithZeroFailures() {
        List<BookValidationCase> cases = ParameterizedValidationExtension.defaultValidationCases();
        List<ContractCheckResult> results = ParameterizedValidationExtension.evaluateAll(cases);

        assertEquals(cases.size(), results.size());
        assertTrue(results.stream().allMatch(ContractCheckResult::passed));
    }

    private static Stream<Arguments> invalidInventoryCases() {
        return Stream.of(
                Arguments.of("ID null", null, "Java", VALID_ISBN, 1, "id"),
                Arguments.of("ID rỗng", "", "Java", VALID_ISBN, 1, "id"),
                Arguments.of("ID khoảng trắng", "   ", "Java", VALID_ISBN, 1, "id"),
                Arguments.of("Tiêu đề null", "B1", null, VALID_ISBN, 1, "title"),
                Arguments.of("Tiêu đề tab/newline", "B1", "\t\n", VALID_ISBN, 1, "title"),
                Arguments.of("ISBN null", "B1", "Java", null, 1, "ISBN"),
                Arguments.of("ISBN khoảng trắng", "B1", "Java", " ", 1, "ISBN"),
                Arguments.of("Số bản -1", "B1", "Java", VALID_ISBN, -1, "Số bản"),
                Arguments.of("Số bản MIN_VALUE", "B1", "Java", VALID_ISBN, Integer.MIN_VALUE, "Số bản")
        );
    }
}
