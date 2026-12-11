package week3.friday;

import month1_syntax_brainstorm.week3.friday.StringMenu;
import month1_syntax_brainstorm.week3.friday.StringMenuBeforeFix;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.function.Function;

/**
 * Regression test kiểm tra:
 * 1) Hai đối tượng {@code new String("java")} cho {@code ==} false và {@code equals} true;
 * 2) So sánh với {@code "Java"} cho {@code false};
 * 3) Hợp đồng xử lý {@code null} (không NPE trong menu/so sánh nội dung, từ chối hằng null);
 * 4) Điều kiện menu (dùng {@code --before} để tái hiện lỗi {@code ==} trên {@link StringMenuBeforeFix}).
 */
public class StringMenuTest {
    public static void main(String[] args) {
        boolean beforeMode = args.length > 0 && "--before".equals(args[0]);
        Function<String, String> menuHandler = beforeMode
            ? StringMenuBeforeFix::handleMenuChoice
            : StringMenu::handleMenuChoice;

        // 1. Tạo hai String bằng new String("java"): == là false, equals là true.
        String first = new String("java");
        String second = new String("java");
        check("new String(\"java\") == new String(\"java\") phải là false",
            false, StringMenu.isSameReference(first, second));
        check("new String(\"java\").equals(new String(\"java\")) phải là true",
            true, first.equals(second));
        check("hasSameContent(first, second) phải là true",
            true, StringMenu.hasSameContent(first, second));

        // 2. So sánh với "Java" -> false (phân biệt hoa/thường).
        check("first.equals(\"Java\") phải là false", false, first.equals("Java"));
        check("hasSameContent(first, \"Java\") phải là false",
            false, StringMenu.hasSameContent(first, "Java"));
        check("matchesMenuOption(\"Java\", \"java\") phải là false",
            false, StringMenu.matchesMenuOption("Java", StringMenu.OPTION_JAVA));

        // 3. Xử lý null theo hợp đồng (an toàn, không ném NullPointerException).
        check("hasSameContent(null, \"java\") phải là false",
            false, StringMenu.hasSameContent(null, "java"));
        check("hasSameContent(\"java\", null) phải là false",
            false, StringMenu.hasSameContent("java", null));
        check("hasSameContent(null, null) phải là true",
            true, StringMenu.hasSameContent(null, null));
        check("matchesMenuOption(null, \"java\") phải là false",
            false, StringMenu.matchesMenuOption(null, StringMenu.OPTION_JAVA));
        rejects(() -> StringMenu.matchesMenuOption("java", null));

        // 4. Kiểm tra điều kiện menu (dùng chung cho bản lỗi --before và bản sửa).
        int failures = 0;
        failures += verifyMenu("new String(\"java\")", menuHandler.apply(new String("java")),
            "Đã chọn [java]: So sánh nội dung String bằng equals.");
        failures += verifyMenu("new String(\"array\")", menuHandler.apply(new String("array")),
            "Đã chọn [array]: Ôn tập mảng một chiều (SingleArray).");
        failures += verifyMenu("new String(\"exit\")", menuHandler.apply(new String("exit")),
            "Thoát menu.");
        failures += verifyMenu("\"Java\" (sai chữ hoa)", menuHandler.apply("Java"),
            StringMenu.INVALID_CHOICE_MESSAGE);
        failures += verifyMenu("null theo hợp đồng", menuHandler.apply(null),
            StringMenu.INVALID_CHOICE_MESSAGE);

        if (failures > 0) {
            throw new AssertionError(failures + "/5 ca kiểm tra menu thất bại.");
        }

        // 5. Kiểm tra vòng lặp menu tương tác đọc chuỗi từ Scanner (tạo String mới trên Heap).
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        try (Scanner scanner = new Scanner("java\nJava\nexit\n")) {
            StringMenu.runMenu(scanner, out);
        }
        String printed = buffer.toString(StandardCharsets.UTF_8);
        if (!printed.contains("Đã chọn [java]: So sánh nội dung String bằng equals.")
            || !printed.contains(StringMenu.INVALID_CHOICE_MESSAGE)
            || !printed.contains("Thoát menu.")) {
            throw new AssertionError("Luồng runMenu xử lý chưa đúng:\n" + printed);
        }
        rejects(() -> StringMenu.runMenu(null, out));
        rejects(() -> StringMenu.runMenu(new Scanner(""), null));

        System.out.println("PASS: new String == false, equals true, \"Java\" -> false, "
            + "null theo hợp đồng và 5/5 ca menu đạt.");
    }

    private static int verifyMenu(String label, String actual, String expected) {
        if (!expected.equals(actual)) {
            System.out.println("FAIL: menu(" + label + "), expected=\"" + expected
                + "\", actual=\"" + actual + "\"");
            return 1;
        }
        System.out.println("PASS: menu(" + label + ") -> \"" + actual + "\"");
        return 0;
    }

    private static void check(String name, boolean expected, boolean actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || expected.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException cho tham số null không hợp lệ.");
    }
}
