package month1_syntax_brainstorm.week2.friday;

/** Bài luyện viết phương thức kiểm tra số nguyên tố bằng vòng lặp. */
public class PrimeCheck {
    public static void main(String[] args) {
        int[] samples = {9, 25, 49, 2};
        for (int n : samples) {
            System.out.println("isPrime(" + n + ") = " + isPrime(n));
        }
    }

    /** @return true nếu n là số nguyên tố, false nếu n < 2 hoặc là hợp số */
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        // Bao gồm căn bậc hai. Phép chia tránh tràn số khi tính divisor * divisor.
        for (int divisor = 2; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
