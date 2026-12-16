package month2_oop_errors.week5.review.A3;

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
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Regression test cho hồ sơ debug A3 ("Bảo vệ bất biến Book").
 *
 * <p>Mặc định chạy trên bản sửa {@link Book}. Khi bật {@code -Dbook.regression.useBrokenSetter=true},
 * kiểm thử chạy trên phiên bản lỗi {@link BookBeforeFix} để tái hiện chính xác các ca thất bại.</p>
 */
class BookInvariantRegressionTest {
    private static final String USE_BROKEN_SETTER_PROPERTY = "book.regression.useBrokenSetter";

    @Test
    void constructorValidatesAndNormalizesInitialState() {
        Book book = new Book(" B1 ", " Java ");
        assertAll(
                () -> assertEquals("B1", book.getId()),
                () -> assertEquals("Java", book.getTitle())
        );
    }

    @Test
    void validTitleUpdateTrimsWhitespaceAndKeepsId() {
        if (Boolean.getBoolean(USE_BROKEN_SETTER_PROPERTY)) {
            BookBeforeFix broken = new BookBeforeFix("B1", "Java");
            assertValidTitleTrimmed(broken::setTitle, broken::getId, broken::getTitle);
            return;
        }
        Book fixed = new Book("B1", "Java");
        assertValidTitleTrimmed(fixed::setTitle, fixed::getId, fixed::getTitle);
    }

    @ParameterizedTest(name = "[{index}] Từ chối setTitle({0}) và giữ nguyên trạng thái cũ")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void invalidTitleIsRejectedAndKeepsPreviousState(String invalidTitle) {
        if (Boolean.getBoolean(USE_BROKEN_SETTER_PROPERTY)) {
            BookBeforeFix broken = new BookBeforeFix("B1", "Java");
            assertRejectedTitleKeepsPreviousState(invalidTitle, broken::setTitle, broken::getId, broken::getTitle);
            return;
        }
        Book fixed = new Book("B1", "Java");
        assertRejectedTitleKeepsPreviousState(invalidTitle, fixed::setTitle, fixed::getId, fixed::getTitle);
    }

    private static void assertValidTitleTrimmed(
            Consumer<String> setTitle, Supplier<String> getId, Supplier<String> getTitle) {
        setTitle.accept(" Core Java ");
        assertAll(
                () -> assertEquals("B1", getId.get()),
                () -> assertEquals("Core Java", getTitle.get())
        );
    }

    private static void assertRejectedTitleKeepsPreviousState(
            String invalidTitle, Consumer<String> setTitle, Supplier<String> getId, Supplier<String> getTitle) {
        setTitle.accept("Core Java");

        assertAll(
                () -> {
                    IllegalArgumentException thrown = assertThrows(
                            IllegalArgumentException.class,
                            () -> setTitle.accept(invalidTitle));
                    assertTrue(thrown.getMessage() != null && thrown.getMessage().contains("title"));
                },
                () -> assertEquals("B1", getId.get()),
                () -> assertEquals("Core Java", getTitle.get())
        );
    }
}
