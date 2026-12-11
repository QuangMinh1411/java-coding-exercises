package week2.friday;

import month1_syntax_brainstorm.week2.friday.PrimeCheck;
import month1_syntax_brainstorm.week2.friday.PrimeCheckBeforeFix;

import java.util.function.IntPredicate;

/** Regression test bắt lỗi bỏ sót ước ở căn bậc hai, dùng chung cho bản lỗi và bản sửa. */
public class PrimeCheckTest {
    public static void main(String[] args) {
        IntPredicate isPrime = args.length > 0 && args[0].equals("--before")
                ? PrimeCheckBeforeFix::isPrime
                : PrimeCheck::isPrime;
        int[] numbers = {9, 25, 49, 2};
        boolean[] expected = {false, false, false, true};
        int failures = 0;

        for (int i = 0; i < numbers.length; i++) {
            boolean actual = isPrime.test(numbers[i]);
            if (actual != expected[i]) {
                failures++;
                System.out.println("FAIL: isPrime(" + numbers[i] + "), expected="
                        + expected[i] + ", actual=" + actual);
            } else {
                System.out.println("PASS: isPrime(" + numbers[i] + ") = " + actual);
            }
        }
        if (failures > 0) {
            throw new AssertionError(failures + "/4 ca kiểm tra thất bại.");
        }
        System.out.println("PASS: 4/4 ca kiểm tra.");
    }
}
