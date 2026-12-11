package month1_syntax_brainstorm.week2.monday;

/** Tính tổng chữ số của số nguyên không âm bằng vòng lặp while. */
public class SumOfDigits {
    public static void main(String[] args) {
        runDemo();
    }

    /** In hai ca mở rộng tổng chữ số, không đọc bàn phím. */
    public static void runDemo() {
        System.out.println("sumDigits(0) = " + sumDigits(0));
        System.out.println("sumDigits(1002) = " + sumDigits(1002));
    }

    /**
     * Nhận số nguyên không âm trong phạm vi int, không đọc/ghi console.
     * @param n số cần tính tổng chữ số, 0 cho kết quả 0
     * @return tổng các chữ số thập phân của n
     * @throws IllegalArgumentException nếu n âm
     */
    public static int sumDigits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("sumDigits yêu cầu n >= 0.");
        }

        int sum = 0;
        while (n > 0) {
            sum += n % 10; // Lấy chữ số cuối và cộng vào tổng.
            n /= 10;      // Bỏ chữ số cuối để chuyển sang chữ số tiếp theo.
        }
        return sum;
    }
}
