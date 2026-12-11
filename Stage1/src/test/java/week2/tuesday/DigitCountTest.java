package week2.tuesday;

import month1_syntax_brainstorm.week2.tuesday.DigitCount;

/** Chạy trực tiếp bằng main, không cần thư viện kiểm thử. */
public class DigitCountTest {
    public static void main(String[] args) {
        check(0, 1);
        check(1005, 4);
        check(9, 1);
        check(10, 2);
        check(99, 2);
        check(100, 3);
        check(1_000_000_000_000_000_000L, 19);
        check(Long.MAX_VALUE, 19);
        rejectNegative(-1);
        rejectNegative(Long.MIN_VALUE);
        System.out.println("Đạt toàn bộ 10 ca kiểm tra digitCount.");
    }

    private static void check(long n, int expected) {
        int actual = DigitCount.digitCount(n);
        if (actual != expected) {
            throw new AssertionError("digitCount(" + n + "): mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void rejectNegative(long n) {
        try {
            DigitCount.digitCount(n);
            throw new AssertionError("Số âm phải bị từ chối: " + n);
        } catch (IllegalArgumentException expected) {
            // Đúng hợp đồng của phương thức.
        }
    }
}
