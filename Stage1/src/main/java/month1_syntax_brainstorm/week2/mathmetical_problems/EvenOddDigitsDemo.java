package month1_syntax_brainstorm.week2.mathmetical_problems;

/** Bài 9.1: đếm chữ số chẵn và lẻ bằng phép chia nguyên và phần dư. */
public class EvenOddDigitsDemo {
    public record DigitCounts(int even, int odd) {
    }

    /** Nhận n >= 0; chữ số 0 được tính là chẵn. */
    public static DigitCounts countEvenAndOddDigits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n phải không âm.");
        }
        int even = 0;
        int odd = 0;
        // Chạy ít nhất một lần để số 0 có một chữ số chẵn.
        do {
            int digit = n % 10;
            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }
            n /= 10;
        } while (n > 0);
        return new DigitCounts(even, odd);
    }

    public static void main(String[] args) {
        System.out.println("24105 -> " + countEvenAndOddDigits(24105)); // even=3, odd=2
        System.out.println("0 -> " + countEvenAndOddDigits(0));         // even=1, odd=0
    }
}
