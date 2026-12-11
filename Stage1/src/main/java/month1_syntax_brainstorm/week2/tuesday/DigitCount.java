package month1_syntax_brainstorm.week2.tuesday;

/** Đếm chữ số thập phân của số nguyên long không âm bằng vòng lặp while. */
public class DigitCount {
    public static void main(String[] args) {
        runDemo();
    }

    /** In hai ca đếm chữ số, không đọc bàn phím. */
    public static void runDemo() {
        System.out.println("digitCount(0) = " + digitCount(0));
        System.out.println("digitCount(1005) = " + digitCount(1005));
    }

    /**
     * Nhận số nguyên không âm trong phạm vi long, không đọc/ghi console.
     * @param n số cần đếm chữ số
     * @return số chữ số thập phân của n; số 0 có một chữ số
     * @throws IllegalArgumentException nếu n âm
     */
    public static int digitCount(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("digitCount yêu cầu n >= 0.");
        }
        if (n == 0) {
            return 1;
        }

        int count = 0;
        while (n > 0) {
            count++;
            n /= 10; // Mỗi lần chia nguyên cho 10 bỏ đi một chữ số cuối.
        }
        return count;
    }
}
