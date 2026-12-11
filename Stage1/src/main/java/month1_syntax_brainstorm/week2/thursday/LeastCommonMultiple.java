package month1_syntax_brainstorm.week2.thursday;

import java.util.NoSuchElementException;
import java.util.Scanner;

/** Tìm bội chung nhỏ nhất của hai số nguyên không âm dựa trên GCD. */
public class LeastCommonMultiple {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Nhập hai số nguyên long không âm a và b:");
            long a = input.nextLong();
            long b = input.nextLong();
            System.out.printf("lcm(%d, %d) = %d%n", a, b, lcm(a, b));
        } catch (NoSuchElementException e) {
            System.err.println("Cần nhập đủ hai số nguyên thuộc miền long.");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.err.println("LCM vượt quá Long.MAX_VALUE.");
        }
    }

    /**
     * @return bội chung nhỏ nhất của a và b, hoặc 0 nếu ít nhất một số bằng 0
     * @throws IllegalArgumentException nếu a hoặc b âm
     * @throws ArithmeticException nếu kết quả vượt quá Long.MAX_VALUE
     */
    public static long lcm(long a, long b) {
        // gcd cũng kiểm tra cả hai đối số, kể cả khi một đối số bằng 0.
        long divisor = EuclideanGcd.gcd(a, b);
        if (a == 0 || b == 0) {
            return 0;
        }

        // GCD chia hết a, nên chia trước rồi mới nhân để tránh tràn ở tích a * b.
        long quotient = a / divisor;
        return Math.multiplyExact(quotient, b);
    }
}
