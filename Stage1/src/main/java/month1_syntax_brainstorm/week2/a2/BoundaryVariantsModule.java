package month1_syntax_brainstorm.week2.a2;

import month1_syntax_brainstorm.week2.thursday.EuclideanGcd;
import month1_syntax_brainstorm.week2.thursday.LeastCommonMultiple;
import month1_syntax_brainstorm.week2.wednesday.PrimeNumbers;

/** A2 tuần 2, ghép số nguyên tố, GCD và các biến thể bằng các hàm đã có. */
public class BoundaryVariantsModule {
    /** In các ca mẫu cố định, không đọc bàn phím và không dùng args. */
    public static void main(String[] args) {
        System.out.println("=== Số nguyên tố ===");
        int[] samples = {-1, 0, 1, 2, 9, 25, 29, 49};
        for (int n : samples) {
            System.out.println("isPrime(" + n + ") = " + PrimeNumbers.isPrime(n));
        }
        System.out.println("primesUpTo(10) = " + PrimeNumbers.primesUpTo(10));

        System.out.println("=== Bài 2 thứ Tư: Đếm số nguyên tố trong đoạn ===");
        System.out.println("countPrimes(1, 10) = " + PrimeNumbers.countPrimes(1, 10));
        System.out.println("countPrimes(5, 7) = " + PrimeNumbers.countPrimes(5, 7));
        System.out.println("countPrimes(14, 16) = " + PrimeNumbers.countPrimes(14, 16));

        System.out.println("=== GCD và tách method ===");
        System.out.println("gcd(48, 18) = " + EuclideanGcd.gcd(48, 18));
        System.out.println("gcd(0, 12) = " + EuclideanGcd.gcd(0, 12));
        System.out.println("gcd(7, 0) = " + EuclideanGcd.gcd(7, 0));
        System.out.println("gcd(0, 0) = " + EuclideanGcd.gcd(0, 0));

        System.out.println("=== Bài 2 thứ Năm: LCM dựa trên GCD ===");
        System.out.println("lcm(48, 18) = " + LeastCommonMultiple.lcm(48, 18));
        System.out.println("lcm(0, 12) = " + LeastCommonMultiple.lcm(0, 12));
        System.out.println("lcm(0, 0) = " + LeastCommonMultiple.lcm(0, 0));
        System.out.println("lcm(Long.MAX_VALUE, Long.MAX_VALUE) = "
                + LeastCommonMultiple.lcm(Long.MAX_VALUE, Long.MAX_VALUE));
    }
}
