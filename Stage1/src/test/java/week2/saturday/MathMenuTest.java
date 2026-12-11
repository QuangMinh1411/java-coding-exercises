package week2.saturday;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

/** Chạy 8 ca tích lũy, 3 phiên chức năng và 2 ca nhập lỗi trong tiến trình riêng. */
public class MathMenuTest {
    private record Case(String name, String input, int menus, boolean readError, String... expected) {}

    public static void main(String[] args) throws Exception {
        Case[] cases = {
                new Case("Cũ 1 - nhiệt độ rồi diện tích", "1\n0\n2\n3 4\n0\n", 3, false,
                        "Kết quả: 0.0 °C = 32.0 °F", "Diện tích hình chữ nhật: 12.0"),
                new Case("Cũ 2 - nhiệt độ âm", "1\n-40\n0\n", 2, false,
                        "Kết quả: -40.0 °C = -40.0 °F"),
                new Case("Cũ 3 - 100 Celsius", "1\n100\n0\n", 2, false,
                        "Kết quả: 100.0 °C = 212.0 °F"),
                new Case("Cũ 4 - kích thước thập phân", "2\n2.5\n4\n0\n", 2, false,
                        "Diện tích hình chữ nhật: 10.0"),
                new Case("Cũ 5 - thoát ngay", "0\n", 1, false),
                new Case("Cũ 6 - lựa chọn ngoài menu", "9\n1\n0\n0\n", 3, false,
                        "Lựa chọn không hợp lệ. Hãy chọn 1, 2, 3, 4 hoặc 0.",
                        "Kết quả: 0.0 °C = 32.0 °F"),
                new Case("Cũ 7 - kích thước 0 rồi tính lại", "2\n0 4\n2\n3 4\n0\n", 3, false,
                        "Lỗi: Chiều dài và chiều rộng phải lớn hơn 0.", "Diện tích hình chữ nhật: 12.0"),
                new Case("Cũ 8 - kích thước âm", "2\n3 -1\n0\n", 2, false,
                        "Lỗi: Chiều dài và chiều rộng phải lớn hơn 0."),
                new Case("Phiên 1 - GCD", "4\n48 18\n0\n", 2, false, "gcd(48, 18) = 6"),
                new Case("Phiên 2 - isPrime", "3\n49\n0\n", 2, false, "isPrime(49) = false"),
                new Case("Phiên 3 - thoát", "0\n", 1, false),
                new Case("Lỗi 1 - chữ thay lựa chọn", "abc\n", 1, true,
                        "Lỗi: Thiếu dữ liệu hoặc số nhập không đúng kiểu/miền đã hướng dẫn."),
                new Case("Lỗi 2 - GCD âm rồi tính lại", "4\n-48 18\n4\n48 18\n0\n", 3, false,
                        "Lỗi: a và b phải là số không âm.", "gcd(48, 18) = 6")
        };
        for (Case test : cases) {
            check(test);
            System.out.println("PASS: " + test.name());
        }
        System.out.println("Đạt 13/13 ca: 8 ca tích lũy, 3 phiên chức năng và 2 ca nhập lỗi.");
    }

    private static void check(Case test) throws Exception {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        Process process = new ProcessBuilder(java, "-cp", System.getProperty("java.class.path"),
                "week2.saturday.MathMenu").start();
        try {
            try (var input = process.getOutputStream()) {
                input.write(test.input().getBytes(StandardCharsets.UTF_8));
            }
            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                throw new AssertionError(test.name() + " không kết thúc trong 5 giây.");
            }
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8)
                    .replace("\r\n", "\n");
            String error = new String(process.getErrorStream().readAllBytes(), StandardCharsets.UTF_8);
            require(process.exitValue() == 0 && error.isEmpty(), test, "Tiến trình có lỗi: " + error);
            require(output.lines().filter("=== MENU ==="::equals).count() == test.menus(),
                    test, "Sai số lần hiện menu.");
            for (String expected : test.expected()) {
                require(output.lines().anyMatch(expected::equals), test, "Thiếu kết quả " + expected);
            }
            require(output.endsWith("Kết thúc chương trình.\n"), test, "Chưa kết thúc đúng.");
            require(output.lines().filter("Kết thúc chương trình."::equals).count() == 1,
                    test, "Thông báo kết thúc phải xuất hiện đúng một lần.");
            require(output.contains("Lỗi: Thiếu dữ liệu") == test.readError(),
                    test, "Thông báo lỗi nhập liệu không đúng mong đợi.");
            require(!output.contains("gcd(-48, 18) ="), test, "Đã tính GCD với dữ liệu âm.");
            if (test.readError()) {
                require(output.lines().noneMatch(line -> line.startsWith("Kết quả:")
                                || line.startsWith("Diện tích hình chữ nhật:")
                                || line.startsWith("isPrime(") || line.startsWith("gcd(")),
                        test, "Đã in kết quả tính toán sau lỗi nhập liệu.");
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
