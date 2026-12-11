package week1.a4;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

/** Chay menu trong tien trinh rieng, kiem tra hanh vi va ghi nhan gioi han nhap sai. */
public class TemperatureAreaMenuTest {
    private record Case(String name, String input, int menus, boolean inputError, String... expected) {}

    public static void main(String[] args) throws Exception {
        String classpath = args.length == 0 ? "Stage1/target/a4-classes" : args[0];
        Case[] cases = {
                new Case("Demo 1 -> 0, 2 -> 3 4, 0 -> thoat", "1\n0\n2\n3 4\n0\n", 3, false,
                        "Kết quả: 0.0 °C = 32.0 °F", "Diện tích hình chữ nhật: 12.0"),
                new Case("Nhiet do am", "1\n-40\n0\n", 2, false, "Kết quả: -40.0 °C = -40.0 °F"),
                new Case("100 Celsius", "1\n100\n0\n", 2, false, "Kết quả: 100.0 °C = 212.0 °F"),
                new Case("Kich thuoc thap phan, khac dong", "2\n2.5\n4\n0\n", 2, false,
                        "Diện tích hình chữ nhật: 10.0"),
                new Case("Thoat ngay", "0\n", 1, false),
                new Case("Chon ngoai menu roi chon lai", "9\n1\n0\n0\n", 3, false,
                        "Lựa chọn không hợp lệ. Hãy chọn 1, 2 hoặc 0.", "Kết quả: 0.0 °C = 32.0 °F"),
                new Case("Kich thuoc 0 roi tinh lai", "2\n0 4\n2\n3 4\n0\n", 3, false,
                        "Lỗi: Chiều dài và chiều rộng phải lớn hơn 0.", "Diện tích hình chữ nhật: 12.0"),
                new Case("Kich thuoc am", "2\n3 -1\n0\n", 2, false,
                        "Lỗi: Chiều dài và chiều rộng phải lớn hơn 0."),
                new Case("D6 Bai 2: chu thay lua chon", "abc\n", 1, true),
                new Case("D6 Bai 2: nhap 3,4 thay 3 4", "2\n3,4\n", 1, true)
        };
        int functional = 0;
        int limitations = 0;
        for (Case test : cases) {
            check(classpath, test);
            if (test.inputError()) {
                limitations++;
                System.out.println("CONFIRMED LIMITATION: " + test.name() + " -> InputMismatchException, exit=1");
            } else {
                functional++;
                System.out.println("PASS: " + test.name() + " -> exit=0");
            }
        }
        System.out.println("Results: " + functional + " functional cases passed, "
                + limitations + " input-error limitations confirmed");
    }

    private static void check(String classpath, Case test) throws Exception {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        Process process = new ProcessBuilder(java, "-cp", classpath,
                "week1.saturday.TemperatureAreaMenu").start();
        try {
            try (var input = process.getOutputStream()) {
                input.write(test.input().getBytes(StandardCharsets.UTF_8));
            }
            if (!process.waitFor(10, TimeUnit.SECONDS)) {
                throw new AssertionError(test.name() + ": menu khong ket thuc trong 10 giay");
            }
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8)
                    .replace("\r\n", "\n");
            String error = new String(process.getErrorStream().readAllBytes(), StandardCharsets.UTF_8);
            require(process.exitValue() == (test.inputError() ? 1 : 0), test, "ma thoat sai");
            require(output.lines().filter("=== MENU ==="::equals).count() == test.menus(), test,
                    "so lan hien menu sai");
            for (String expected : test.expected()) {
                require(output.contains(expected), test, "thieu output: " + expected);
            }
            if (test.inputError()) {
                require(error.contains("java.util.InputMismatchException"), test, "ngoai le khong dung");
                require(!output.contains("Kết thúc chương trình."), test, "bao ket thuc binh thuong sai");
                require(!output.contains("Kết quả:") && !output.contains("Diện tích hình chữ nhật:"),
                        test, "da tinh toan voi input sai");
            } else {
                require(error.isEmpty(), test, "stderr khong rong: " + error);
                require(output.endsWith("Kết thúc chương trình.\n"), test, "chua thoat dung");
                require(output.lines().filter("Kết thúc chương trình."::equals).count() == 1,
                        test, "thong bao thoat lap lai");
            }
        } finally {
            if (process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }

    private static void require(boolean condition, Case test, String message) {
        if (!condition) {
            throw new AssertionError(test.name() + ": " + message);
        }
    }
}
