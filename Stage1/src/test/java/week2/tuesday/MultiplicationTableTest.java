package week2.tuesday;

import month1_syntax_brainstorm.week2.tuesday.MultiplicationTable;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Kiểm tra đủ 10 dòng, hai đầu bảng và từ chối số âm trước khi in. */
public class MultiplicationTableTest {
    public static void main(String[] args) {
        checkTable(7, "7 × 1 = 7", "7 × 10 = 70");
        checkTable(0, "0 × 1 = 0", "0 × 10 = 0");
        checkTable(Integer.MAX_VALUE, "2147483647 × 1 = 2147483647",
                "2147483647 × 10 = 21474836470");
        checkNegative();
        System.out.println("Đạt toàn bộ 4 ca kiểm tra bảng nhân.");
    }

    private static void checkTable(int number, String first, String last) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            MultiplicationTable.printMultiplicationTable(number);
        } finally {
            System.setOut(original);
        }
        String[] lines = buffer.toString(StandardCharsets.UTF_8).strip().split("\\R");
        if (lines.length != 10 || !lines[0].equals(first) || !lines[9].equals(last)) {
            throw new AssertionError("Bảng nhân không đúng: " + buffer.toString(StandardCharsets.UTF_8));
        }
    }

    private static void checkNegative() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            try {
                MultiplicationTable.printMultiplicationTable(-1);
                throw new AssertionError("Số âm phải bị từ chối.");
            } catch (IllegalArgumentException expected) {
                if (buffer.size() != 0) {
                    throw new AssertionError("Không được in bảng cho số âm.");
                }
            }
        } finally {
            System.setOut(original);
        }
    }
}
