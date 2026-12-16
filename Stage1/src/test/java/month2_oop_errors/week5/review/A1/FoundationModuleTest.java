package month2_oop_errors.week5.review.A1;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.review.A1.BookInventoryExtension.TitleUpdateReport;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FoundationModuleTest {
    private static final String VALID_ISBN = "9780134685991";

    @Test
    void createsBasicBookWithTrimmedIdAndTitleAndDefaultInventory() {
        Book book = FoundationModule.createBasicBook(" B1 ", "  Core Java  ");

        assertAll(
                () -> assertEquals("B1", book.getId()),
                () -> assertEquals("Core Java", book.getTitle()),
                () -> assertNull(book.getIsbn()),
                () -> assertEquals(0, book.getCopies()),
                () -> assertEquals(
                        "Book[id=B1, title=Core Java, isbn=null, copies=0]",
                        FoundationModule.formatBook(book))
        );
    }

    @Test
    void verifiesRedThenGreenTransitionInMavenJUnitContract() {
        ContractCheckResult red = FoundationModule.verifyTrimmedBasicContract(
                "Bước Đỏ", " B1 ", " Java ", "B1", "Python");
        ContractCheckResult green = FoundationModule.verifyTrimmedBasicContract(
                "Bước Xanh", " B1 ", " Java ", "B1", "Java");

        assertAll(
                () -> assertFalse(red.passed()),
                () -> assertTrue(red.detail().contains("expected=<B1, Python>")),
                () -> assertTrue(red.formatLine().startsWith("FAIL: Bước Đỏ")),
                () -> assertTrue(green.passed()),
                () -> assertTrue(green.formatLine().startsWith("PASS: Bước Xanh"))
        );
    }

    @Test
    void verifiesRejectedBasicBookChecksFieldKeyword() {
        ContractCheckResult blankId = FoundationModule.verifyRejectedBasicBook(
                "ID trắng", " \t ", "Java", "id");
        ContractCheckResult blankTitle = FoundationModule.verifyRejectedBasicBook(
                "Tiêu đề rỗng", "B1", "", "title");
        ContractCheckResult wrongKeyword = FoundationModule.verifyRejectedBasicBook(
                "Sai từ khóa", " ", "Java", "ISBN");

        assertAll(
                () -> assertTrue(blankId.passed()),
                () -> assertTrue(blankTitle.passed()),
                () -> assertFalse(wrongKeyword.passed())
        );
    }

    @Test
    void inventoryExtensionCreatesAndUpdatesBookWhilePreservingInvariant() {
        Book book = FoundationModule.createInventoryBook(" B2 ", " Java ", " " + VALID_ISBN + " ", 2);
        Book updated = BookInventoryExtension.updateTitlePreservingInvariant(book, " Effective Java ");

        assertSame(book, updated);
        assertEquals("Effective Java", book.getTitle());

        TitleUpdateReport rejected = FoundationModule.tryUpdateTitle(book, "   ");
        assertAll(
                () -> assertFalse(rejected.accepted()),
                () -> assertEquals("B2", rejected.id()),
                () -> assertEquals("Effective Java", rejected.title()),
                () -> assertEquals("Effective Java", book.getTitle()),
                () -> assertTrue(rejected.detail().contains("title"))
        );
    }

    @Test
    void parameterizedMatrixPassesAllDefaultCases() {
        List<ContractCheckResult> results = FoundationModule.runParameterizedValidationMatrix();

        assertFalse(results.isEmpty());
        assertTrue(results.stream().allMatch(ContractCheckResult::passed));
    }

    @Test
    void rejectsNullArgumentsInModuleContracts() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> FoundationModule.formatBook(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> FoundationModule.verifyTrimmedBasicContract("ca", "B1", "Java", null, "Java")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> FoundationModule.verifyRejectedBasicBook("ca", " ", "Java", " ")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> BookInventoryExtension.updateTitlePreservingInvariant(null, "Java")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> BookInventoryExtension.tryUpdateTitle(null, "Java")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> FoundationModule.evaluateValidationMatrix(null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> FoundationModule.evaluateValidationMatrix(List.of())),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new ContractCheckResult(" ", true, "ok")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new ContractCheckResult("ca", true, null))
        );
    }
}
