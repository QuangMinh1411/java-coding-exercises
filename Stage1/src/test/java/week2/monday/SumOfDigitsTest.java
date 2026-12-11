package week2.monday;

import month1_syntax_brainstorm.week2.monday.SumOfDigits;

/** Chạy trực tiếp bằng main, không cần thư viện kiểm thử. */
public class SumOfDigitsTest {
    public static void main(String[] args) {
        check(0, 0);
        check(1002, 3);
        check(7, 7);
        check(999, 27);
        check(Integer.MAX_VALUE, 46);
        try {
            SumOfDigits.sumDigits(-1);
            throw new AssertionError("Số âm phải bị từ chối.");
        } catch (IllegalArgumentException expected) {
            System.out.println("PASS: sumDigits(-1) bị từ chối");
        }
        System.out.println("Đạt toàn bộ 6 ca kiểm tra.");
    }

    private static void check(int n, int expected) {
        int actual = SumOfDigits.sumDigits(n);
        if (actual != expected) {
            throw new AssertionError("sumDigits(" + n + "): mong đợi " + expected + ", nhận " + actual);
        }
        System.out.println("PASS: sumDigits(" + n + ") = " + actual);
    }
}
