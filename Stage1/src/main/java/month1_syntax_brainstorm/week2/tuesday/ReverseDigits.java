package month1_syntax_brainstorm.week2.tuesday;

/** Đảo chữ số của số nguyên long không âm bằng vòng lặp while. */
public class ReverseDigits {
    public static void main(String[] args) {
        runDemo();
    }

    /** In hai ca mở rộng đảo chữ số, không đọc bàn phím. */
    public static void runDemo() {
        System.out.println("reverse(1200) = " + reverse(1200));
        System.out.println("reverse(0) = " + reverse(0));
    }

    /**
     * Nhận số nguyên không âm trong phạm vi long, không đọc/ghi console.
     * @param n số cần đảo chữ số, 0 cho kết quả 0
     * @return số có thứ tự chữ số đảo ngược; các số 0 ở đầu kết quả bị bỏ
     * @throws IllegalArgumentException nếu n âm
     * @throws ArithmeticException nếu kết quả vượt Long.MAX_VALUE
     */
    public static long reverse(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("reverse yêu cầu n >= 0.");
        }

        long reversed = 0;
        while (n > 0) {
            long digit = n % 10; // Lấy chữ số cuối.
            if (reversed > (Long.MAX_VALUE - digit) / 10) {
                throw new ArithmeticException("Kết quả đảo chữ số vượt phạm vi long.");
            }
            reversed = reversed * 10 + digit; // Ghép chữ số vào bên phải kết quả.
            n /= 10;
        }
        return reversed; // n = 0 không vào vòng lặp, trả về 0.
    }
}
