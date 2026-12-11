package week2.tuesday;

import month1_syntax_brainstorm.week2.tuesday.ReverseDigits;

/** Chạy trực tiếp bằng main, không cần thư viện kiểm thử. */
public class ReverseDigitsTest {
    public static void main(String[] args) {
        check(1200, 21);
        check(0, 0);
        check(7, 7);
        check(12345, 54321);
        check(1005, 5001);
        check(1_000_000_000_000_000_000L, 1);
        check(7_085_774_586_302_733_229L, Long.MAX_VALUE);
        rejectNegative(-1);
        rejectNegative(Long.MIN_VALUE);
        try {
            ReverseDigits.reverse(8_085_774_586_302_733_229L);
            throw new AssertionError("Kết quả vượt long phải bị từ chối.");
        } catch (ArithmeticException expected) {
            // Kết quả toán học là Long.MAX_VALUE + 1.
        }
        System.out.println("Đạt toàn bộ 10 ca kiểm tra đảo chữ số.");
    }

    private static void check(long n, long expected) {
        long actual = ReverseDigits.reverse(n);
        if (actual != expected) {
            throw new AssertionError("reverse(" + n + "): mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void rejectNegative(long n) {
        try {
            ReverseDigits.reverse(n);
            throw new AssertionError("Số âm phải bị từ chối: " + n);
        } catch (IllegalArgumentException expected) {
            // Đúng hợp đồng của phương thức.
        }
    }
}
