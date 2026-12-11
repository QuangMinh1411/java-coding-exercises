package month1_syntax_brainstorm.week2.thursday;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.BiConsumer;

/** Tìm ước chung lớn nhất bằng thuật toán Euclid. */
public class EuclideanGcd {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Nhập hai số nguyên long không âm a và b:");
            long a = input.nextLong();
            long b = input.nextLong();

            long result = gcd(a, b, (x, y) -> System.out.printf("(a, b) = (%d, %d)%n", x, y));
            System.out.printf("gcd(%d, %d) = %d%n", a, b, result);
        } catch (NoSuchElementException e) {
            System.err.println("Cần nhập đủ hai số nguyên thuộc miền long.");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * @return ước chung lớn nhất của a và b, hoặc 0 nếu cả hai bằng 0
     * @throws IllegalArgumentException nếu a hoặc b âm
     */
    public static long gcd(long a, long b) {
        return gcd(a, b, (x, y) -> {});
    }

    /** Báo cặp ban đầu và từng cặp sau khi cập nhật, kể cả cặp cuối có b = 0. */
    private static long gcd(long a, long b, BiConsumer<Long, Long> trace) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("a và b phải là số không âm.");
        }

        trace.accept(a, b);
        while (b != 0) {
            // gcd(a, b) = gcd(b, a % b).
            long remainder = a % b;
            a = b;
            b = remainder;
            trace.accept(a, b);
        }
        return a;
    }
}
