package week2.monday;

import month1_syntax_brainstorm.week2.monday.SumAndFactorial;

/** Kiểm tra kết quả và miền đầu vào; chạy trực tiếp bằng main, không cần thư viện. */
public class SumAndFactorialTest {
    public static void main(String[] args) {
        check("sumToN(0)", 0L, SumAndFactorial.sumToN(0));
        check("sumToN(10)", 55L, SumAndFactorial.sumToN(10));
        check("sumToN(4)", 10L, SumAndFactorial.sumToN(4));
        check("sumToN(1_000_000)", 500_000_500_000L, SumAndFactorial.sumToN(1_000_000));
        check("factorial(0)", 1L, SumAndFactorial.factorial(0));
        check("factorial(5)", 120L, SumAndFactorial.factorial(5));
        check("factorial(4)", 24L, SumAndFactorial.factorial(4));
        check("factorial(20)", 2_432_902_008_176_640_000L, SumAndFactorial.factorial(20));

        rejects("sumToN(-1)", () -> SumAndFactorial.sumToN(-1));
        rejects("sumToN(1_000_001)", () -> SumAndFactorial.sumToN(1_000_001));
        rejects("factorial(-1)", () -> SumAndFactorial.factorial(-1));
        rejects("factorial(21)", () -> SumAndFactorial.factorial(21));
        System.out.println("Đạt toàn bộ 12 ca kiểm tra.");
    }

    private static void check(String name, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi " + expected + ", nhận " + actual);
        }
        System.out.println("PASS: " + name + " = " + actual);
    }

    private static void rejects(String name, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            System.out.println("PASS: " + name + " bị từ chối");
            return;
        }
        throw new AssertionError(name + ": phải ném IllegalArgumentException");
    }
}
