package month2_oop_errors.week6.project;

import month2_oop_errors.week6.project.controller.LibraryController;
import month2_oop_errors.week6.project.model.LibraryService;
import month2_oop_errors.week6.project.model.fee.GraceFeePolicy;
import month2_oop_errors.week6.project.view.ConsoleView;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class LibraryConsoleTest {
    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    private String run(String... lines) {
        var input = new Scanner(String.join("\n", lines));
        var view = new ConsoleView(input, new PrintStream(buffer, true, UTF_8));
        var library = new LibraryService(new GraceFeePolicy(), view::show);
        new LibraryController(library, view).run();
        return buffer.toString(UTF_8);
    }

    @Test
    void menuShowsLoanStatusAndReceiptAfterRecoveringFromInputErrors() {
        String output = run("x", "1", "", " B1 ", "Core Java", "2", "M1", "An",
                "3", "B1", "M1", "3", "B1", "M1", "5", "6", "7",
                "4", "B1", "abc", "-1", "5", "5", "7", "10", "Sách mới", "11", "0");
        assertTrue(output.contains("Lựa chọn không hợp lệ"));
        assertTrue(output.contains("Mã sách không được để trống"));
        assertTrue(output.contains("Sách đang được mượn: B1"));
        assertTrue(output.contains("B1 | Core Java | Đang cho mượn"));
        assertTrue(output.contains("M1 | An"));
        assertTrue(output.contains("An (M1) đang mượn Core Java (B1)"));
        assertTrue(output.contains("Vui lòng nhập số nguyên"));
        assertTrue(output.contains("Số ngày trễ không được âm"));
        assertTrue(output.contains("B1 | Core Java | Có sẵn"));
        assertTrue(output.contains("Không có lượt mượn đang mở"));
        assertTrue(output.contains("2. Đã nhận trả B1 từ M1. Phí trả muộn: 4 đơn vị."));
        assertTrue(output.contains("3. Sách mới"));
        assertTrue(output.contains("Đã thoát thư viện."));
    }

    @Test
    void changePolicyAndPreviewFeesWithoutSendingMessages() {
        String output = run("9", "1", "8", "2147483647", "8", "5",
                "9", "3", "8", "5", "9", "2", "8", "5", "11", "0");
        assertTrue(output.contains("Phí vượt giới hạn"));
        assertTrue(output.contains("Phí trả muộn: 10 đơn vị"));
        assertTrue(output.contains("Phí trả muộn: 0 đơn vị"));
        assertTrue(output.contains("Phí trả muộn: 4 đơn vị"));
        assertTrue(output.contains("Chưa có thông báo."));
    }

    @Test
    void endOfInputDuringRegistrationExitsCleanly() {
        String output = run("2", "M1");
        assertFalse(output.contains("Đã đăng ký"));
        assertTrue(output.contains("Đã thoát thư viện."));
    }
}
