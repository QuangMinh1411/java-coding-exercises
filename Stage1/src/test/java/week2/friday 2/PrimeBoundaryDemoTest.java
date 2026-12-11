package week2.friday;

import month1_syntax_brainstorm.week2.friday.PrimeCheck;

/** Cùng một bộ test chạy trước và sau sửa; thất bại bằng AssertionError. */
public class PrimeBoundaryDemoTest {
    public static void main(String[] args) {
        int[] numbers = {9, 25, 49, 2};
        boolean[] expected = {false, false, false, true};
        int failures = 0;

        for (int i = 0; i < numbers.length; i++) {
            boolean actual = PrimeCheck.isPrime(numbers[i]);
            boolean passed = actual == expected[i];
            System.out.printf("%s: isPrime(%d), expected=%b, actual=%b%n",
                    passed ? "PASS" : "FAIL", numbers[i], expected[i], actual);
            if (!passed) {
                failures++;
            }
        }

        if (failures > 0) {
            throw new AssertionError(failures + "/" + numbers.length + " tests failed.");
        }
        System.out.println("PASS: all " + numbers.length + " tests.");
    }
}
