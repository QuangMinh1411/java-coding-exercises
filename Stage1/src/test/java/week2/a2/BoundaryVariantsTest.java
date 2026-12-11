package week2.a2;

import month1_syntax_brainstorm.week2.friday.PrimeCheckBeforeFix;
import month1_syntax_brainstorm.week2.thursday.EuclideanGcd;
import month1_syntax_brainstorm.week2.thursday.LeastCommonMultiple;
import month1_syntax_brainstorm.week2.wednesday.PrimeNumbers;

/** Ca biên và phản ví dụ cho hai biến thể Bài 2, chạy trực tiếp bằng main. */
public class BoundaryVariantsTest {
    private static int checks;

    public static void main(String[] args) {
        checks = 0;
        check("isPrime(9) = false", !PrimeNumbers.isPrime(9));
        check("isPrime(25) = false", !PrimeNumbers.isPrime(25));
        check("isPrime(49) = false", !PrimeNumbers.isPrime(49));
        check("countPrimes(-5, 1) = 0", PrimeNumbers.countPrimes(-5, 1) == 0);
        check("countPrimes(5, 7) = 2", PrimeNumbers.countPrimes(5, 7) == 2);
        check("countPrimes(MAX_INT, MAX_INT) = 1",
                PrimeNumbers.countPrimes(Integer.MAX_VALUE, Integer.MAX_VALUE) == 1);
        rejects("Đoạn đảo [10, 1]", IllegalArgumentException.class,
                () -> PrimeNumbers.countPrimes(10, 1));

        check("gcd(48, 18) = 6", EuclideanGcd.gcd(48, 18) == 6);
        check("gcd(18, 48) = 6", EuclideanGcd.gcd(18, 48) == 6);
        check("gcd(0, 12) = 12", EuclideanGcd.gcd(0, 12) == 12);
        check("gcd(7, 0) = 7", EuclideanGcd.gcd(7, 0) == 7);
        check("gcd(0, 0) = 0", EuclideanGcd.gcd(0, 0) == 0);
        check("gcd(MAX_LONG, MAX_LONG) = MAX_LONG",
                EuclideanGcd.gcd(Long.MAX_VALUE, Long.MAX_VALUE) == Long.MAX_VALUE);
        check("gcd(MAX_LONG, 0) = MAX_LONG",
                EuclideanGcd.gcd(Long.MAX_VALUE, 0) == Long.MAX_VALUE);
        check("gcd(MAX_LONG, MAX_LONG - 1) = 1",
                EuclideanGcd.gcd(Long.MAX_VALUE, Long.MAX_VALUE - 1) == 1);
        rejects("gcd(-1, 0)", IllegalArgumentException.class, () -> EuclideanGcd.gcd(-1, 0));
        rejects("gcd(0, -1)", IllegalArgumentException.class, () -> EuclideanGcd.gcd(0, -1));
        rejects("gcd(MIN_LONG, 12)", IllegalArgumentException.class,
                () -> EuclideanGcd.gcd(Long.MIN_VALUE, 12));

        check("lcm(48, 18) = 144", LeastCommonMultiple.lcm(48, 18) == 144);
        check("lcm(18, 48) = 144", LeastCommonMultiple.lcm(18, 48) == 144);
        check("lcm(0, 12) = 0", LeastCommonMultiple.lcm(0, 12) == 0);
        check("lcm(7, 0) = 0", LeastCommonMultiple.lcm(7, 0) == 0);
        check("lcm(0, 0) = 0", LeastCommonMultiple.lcm(0, 0) == 0);
        check("lcm(MAX_LONG, MAX_LONG) = MAX_LONG",
                LeastCommonMultiple.lcm(Long.MAX_VALUE, Long.MAX_VALUE) == Long.MAX_VALUE);
        check("lcm(MAX_LONG, 1) = MAX_LONG",
                LeastCommonMultiple.lcm(Long.MAX_VALUE, 1) == Long.MAX_VALUE);
        check("lcm(MAX_LONG, 0) = 0", LeastCommonMultiple.lcm(Long.MAX_VALUE, 0) == 0);
        rejects("lcm(-1, 0)", IllegalArgumentException.class, () -> LeastCommonMultiple.lcm(-1, 0));
        rejects("lcm(0, -1)", IllegalArgumentException.class, () -> LeastCommonMultiple.lcm(0, -1));
        rejects("lcm(1, MIN_LONG)", IllegalArgumentException.class,
                () -> LeastCommonMultiple.lcm(1, Long.MIN_VALUE));
        rejects("lcm(MAX_LONG, 2) tràn long", ArithmeticException.class,
                () -> LeastCommonMultiple.lcm(Long.MAX_VALUE, 2));
        rejects("lcm(MAX_LONG, MAX_LONG - 1) tràn long", ArithmeticException.class,
                () -> LeastCommonMultiple.lcm(Long.MAX_VALUE, Long.MAX_VALUE - 1));

        check("Phản ví dụ căn bậc hai: bản lỗi nhận 49 là nguyên tố",
                PrimeCheckBeforeFix.isPrime(49) && !PrimeNumbers.isPrime(49));
        // Phép nhân sai có chủ đích chỉ để giữ phản ví dụ tràn số trong test.
        long a = Long.MAX_VALUE;
        long b = Long.MAX_VALUE;
        long wrongLcm = (a * b) / EuclideanGcd.gcd(a, b);
        check("Phản ví dụ LCM: nhân trước chia trả 0, đúng là MAX_LONG",
                wrongLcm == 0 && LeastCommonMultiple.lcm(a, b) == Long.MAX_VALUE);
        System.out.println("Đạt " + checks + "/" + checks + " ca kiểm tra A2.");
    }

    private static void check(String name, boolean passed) {
        if (!passed) {
            throw new AssertionError(name);
        }
        checks++;
        System.out.println("PASS: " + name);
    }

    private static void rejects(String name, Class<? extends RuntimeException> type, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            if (!type.isInstance(exception)) {
                throw new AssertionError(name + " ném sai loại ngoại lệ.", exception);
            }
            check(name + " bị từ chối bằng " + type.getSimpleName(), true);
            return;
        }
        throw new AssertionError(name + " phải ném " + type.getSimpleName());
    }
}
