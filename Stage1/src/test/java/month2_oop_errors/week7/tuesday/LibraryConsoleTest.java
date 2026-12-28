package month2_oop_errors.week7.tuesday;

import month2_oop_errors.week5.monday.Book;
import month2_oop_errors.week5.wednesday.Loan;
import month2_oop_errors.week5.wednesday.Member;
import month2_oop_errors.week7.monday.LibraryService;
import month2_oop_errors.week7.monday.LoanNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.stream.Stream;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class LibraryConsoleTest {
    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    static Stream<Arguments> invalidThenValidInputs() {
        return Stream.of(
                Arguments.of("Nhập chữ thay số", "abc\n1\nB1\n0\n",
                        "Nhập sai: vui lòng nhập số nguyên cho lựa chọn."),
                Arguments.of("Mã sách trống", "1\n   \n1\nB1\n0\n",
                        "Nhập sai: mã sách không được để trống."),
                Arguments.of("Trả sách chưa mượn", "1\nB9\n1\nB1\n0\n",
                        "Lỗi nghiệp vụ: Không có khoản mượn đang mở cho sách: B9")
        );
    }

    @ParameterizedTest(name = "{0} → nhập đúng → trả sách thành công")
    @MethodSource("invalidThenValidInputs")
    void consoleKeepsWorkingAfterInvalidInput(String scenario, String input, String expectedError) {
        LibraryService service = new LibraryService();
        service.addBook(new Book("B1", "Java"));
        service.addBook(new Book("B9", "Exceptions"));
        service.registerMember(new Member("M1", "An"));
        service.borrow("B1", "M1");

        String output = run(service, input);

        int errorIndex = output.indexOf(expectedError);
        int nextMenuIndex = output.indexOf("1. Trả sách", errorIndex);
        int successIndex = output.indexOf("Trả sách thành công: B1");
        assertTrue(errorIndex >= 0, scenario);
        assertTrue(nextMenuIndex > errorIndex, "Menu phải xuất hiện lại sau lỗi");
        assertTrue(successIndex > nextMenuIndex, "Lựa chọn đúng tiếp theo phải chạy thành công");
        assertTrue(output.indexOf("Đã thoát thư viện.") > successIndex);
        assertFalse(output.contains("Trả sách thành công: B9"));
        assertFalse(output.contains("Exception"));
        assertFalse(output.contains("\tat "));
        assertThrowsExactly(LoanNotFoundException.class, () -> service.returnBook("B1"));
    }

    private String run(LibraryService service, String text) {
        new LibraryConsole(service, new Scanner(text),
                new PrintStream(buffer, true, UTF_8)).run();
        return buffer.toString(UTF_8);
    }

    @Test
    void inputAndBusinessErrorsAllowTheNextOperationToSucceed() {
        LibraryService service = new LibraryService();
        service.addBook(new Book("B1", "Java"));
        service.addBook(new Book("B9", "Exceptions"));
        service.registerMember(new Member("M1", "An"));
        service.borrow("B1", "M1");

        String output = run(service, "abc\n1\nB9\n1\n B1 \n0\n");

        String inputError = "Nhập sai: vui lòng nhập số nguyên cho lựa chọn.";
        String businessError = "Lỗi nghiệp vụ: Không có khoản mượn đang mở cho sách: B9";
        String success = "Trả sách thành công: B1";
        assertTrue(output.contains(inputError));
        assertTrue(output.indexOf(businessError) > output.indexOf(inputError));
        assertTrue(output.indexOf(success) > output.indexOf(businessError));
        assertTrue(output.contains("Đã thoát thư viện."));
        assertFalse(output.contains("Trả sách thành công: B9"));
        assertFalse(output.contains("Exception"));
        assertFalse(output.contains("\tat "));
        LoanNotFoundException error = assertThrowsExactly(LoanNotFoundException.class,
                () -> service.returnBook("B1"));
        assertEquals("Không có khoản mượn đang mở cho sách: B1", error.getMessage());
    }

    @Test
    void blankOverflowAndUnknownChoicesRecoverWithoutCallingService() {
        LibraryService service = new LibraryService() {
            @Override
            public Loan returnBook(String bookId) {
                fail("Không gọi service với lựa chọn hoặc mã sách không hợp lệ");
                return null;
            }
        };

        String output = run(service, "\n2147483648\n-1\n2\n1\n   \n0\n");

        assertTrue(output.contains("Nhập sai: vui lòng nhập số nguyên"));
        assertTrue(output.contains("Lựa chọn không hợp lệ"));
        assertTrue(output.contains("Nhập sai: mã sách không được để trống."));
        assertTrue(output.endsWith("Đã thoát thư viện." + System.lineSeparator()));
    }

    @Test
    void endOfInputAtMenuOrBookPromptExitsCleanly() {
        for (String text : new String[]{"", "1\n"}) {
            String output = run(new LibraryService(), text);
            assertTrue(output.contains("Đã thoát thư viện."));
            assertFalse(output.contains("Trả sách thành công"));
        }
    }

    @Test
    void unexpectedServiceErrorsPropagate() {
        IllegalStateException failure = new IllegalStateException("Lỗi lập trình");
        LibraryService service = new LibraryService() {
            @Override
            public Loan returnBook(String bookId) {
                throw failure;
            }
        };

        assertSame(failure, assertThrowsExactly(IllegalStateException.class,
                () -> run(service, "1\nB1\n0\n")));
        assertFalse(buffer.toString(UTF_8).contains("Trả sách thành công"));
    }
}
