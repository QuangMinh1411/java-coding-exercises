package month1_syntax_brainstorm.week2.wednesday;

import java.util.ArrayList;
import java.util.List;

/** Kiểm tra, liệt kê và đếm số nguyên tố bằng vòng lặp. */
public class PrimeNumbers {
    public static void main(String[] args) {
        int[] samples = {-1, 0, 1, 2, 29, 49};
        for (int n : samples) {
            System.out.println("isPrime(" + n + ") = " + isPrime(n));
        }
        System.out.println("primesUpTo(10) = " + primesUpTo(10));
        System.out.println("countPrimes(1, 10) = " + countPrimes(1, 10));
    }

    /** @return true nếu n là số nguyên tố; false với mọi n < 2 */
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        // Với n dương, i <= n / i tương đương i * i <= n nhưng không tràn int.
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** @return danh sách tăng dần các số nguyên tố <= n; rỗng nếu n < 2 */
    public static List<Integer> primesUpTo(int n) {
        List<Integer> primes = new ArrayList<>();
        // Dùng long cho biến lặp để không tràn khi tăng qua Integer.MAX_VALUE.
        for (long candidate = 2; candidate <= n; candidate++) {
            int number = (int) candidate;
            if (isPrime(number)) {
                primes.add(number);
            }
        }
        return primes;
    }

    /**
     * @return số lượng số nguyên tố trong đoạn [a, b], tính cả hai đầu mút
     * @throws IllegalArgumentException nếu a > b
     */
    public static int countPrimes(int a, int b) {
        if (a > b) {
            throw new IllegalArgumentException("countPrimes yêu cầu a <= b.");
        }

        int count = 0;
        // Bỏ qua các số < 2; long tránh tràn biến lặp khi b = Integer.MAX_VALUE.
        for (long candidate = Math.max(a, 2); candidate <= b; candidate++) {
            if (isPrime((int) candidate)) {
                count++;
            }
        }
        return count;
    }
}
