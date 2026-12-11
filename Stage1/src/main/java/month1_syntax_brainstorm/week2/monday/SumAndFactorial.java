package month1_syntax_brainstorm.week2.monday;

/** Luyện phương thức trả về giá trị và vòng lặp for. */
public class SumAndFactorial {
    public static void main(String[] args) {
        runDemo();
    }

    /** In bốn ca mẫu tổng/giai thừa, không đọc bàn phím. */
    public static void runDemo() {
        System.out.println("sumToN(0) = " + sumToN(0));
        System.out.println("sumToN(10) = " + sumToN(10));
        System.out.println("factorial(0) = " + factorial(0));
        System.out.println("factorial(5) = " + factorial(5));
    }

    /**
     * Nhận n nguyên trong [0, 1_000_000], không đọc/ghi console.
     * @param n cận trên của tổng, bao gồm cả n
     * @return tổng các số nguyên từ 1 đến n; tổng rỗng khi n = 0 là 0
     * @throws IllegalArgumentException nếu n không thuộc [0, 1_000_000]
     */
    public static long sumToN(int n) {
        if (n < 0 || n > 1_000_000) {
            throw new IllegalArgumentException("sumToN yêu cầu 0 <= n <= 1_000_000.");
        }

        long sum = 0L;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    /**
     * Nhận n nguyên trong [0, 20], không đọc/ghi console.
     * @param n số cần tính giai thừa
     * @return n!; tích rỗng khi n = 0 là 1
     * @throws IllegalArgumentException nếu n không thuộc [0, 20]
     */
    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("factorial yêu cầu 0 <= n <= 20.");
        }

        long product = 1L;
        for (int i = 1; i <= n; i++) {
            product *= i;
        }
        return product;
    }
}
