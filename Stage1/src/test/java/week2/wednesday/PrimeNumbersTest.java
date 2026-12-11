package week2.wednesday;

import month1_syntax_brainstorm.week2.wednesday.PrimeNumbers;

import java.util.List;

/** Chạy trực tiếp bằng main, không cần thư viện kiểm thử. */
public class PrimeNumbersTest {
    public static void main(String[] args) {
        checkPrime(-1, false);
        checkPrime(0, false);
        checkPrime(1, false);
        checkPrime(2, true);
        checkPrime(29, true);
        checkPrime(49, false);
        checkPrime(4, false);
        checkPrime(Integer.MIN_VALUE, false);
        checkPrime(Integer.MAX_VALUE, true);
        checkPrime(46_337 * 46_337, false);

        checkPrimes(-1, List.of());
        checkPrimes(0, List.of());
        checkPrimes(1, List.of());
        checkPrimes(2, List.of(2));
        checkPrimes(10, List.of(2, 3, 5, 7));
        checkPrimes(29, List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29));
        checkCount(1, 10, 4);
        checkCount(2, 7, 4);
        checkCount(2, 2, 1);
        checkCount(4, 4, 0);
        checkCount(-10, 3, 2);
        checkCount(Integer.MIN_VALUE, 1, 0);
        checkCount(14, 16, 0);
        checkCount(Integer.MAX_VALUE, Integer.MAX_VALUE, 1);
        try {
            PrimeNumbers.countPrimes(10, 1);
            throw new AssertionError("Đoạn a > b phải bị từ chối.");
        } catch (IllegalArgumentException expected) {
            // Đúng hợp đồng của phương thức.
        }
        System.out.println("Đạt toàn bộ 25 ca kiểm tra số nguyên tố.");
    }

    private static void checkPrime(int n, boolean expected) {
        boolean actual = PrimeNumbers.isPrime(n);
        if (actual != expected) {
            throw new AssertionError("isPrime(" + n + "): mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void checkPrimes(int n, List<Integer> expected) {
        List<Integer> actual = PrimeNumbers.primesUpTo(n);
        if (!actual.equals(expected)) {
            throw new AssertionError("primesUpTo(" + n + "): mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void checkCount(int a, int b, int expected) {
        int actual = PrimeNumbers.countPrimes(a, b);
        if (actual != expected) {
            throw new AssertionError("countPrimes(" + a + ", " + b + "): mong đợi "
                    + expected + ", nhận " + actual);
        }
    }
}
