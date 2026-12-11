package month1_syntax_brainstorm.week2.tuesday;

import java.util.Scanner;

/** In bảng nhân từ 1 đến 10 cho một số nguyên không âm. */
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhập số nguyên không âm: ");
        if (!input.hasNextInt()) {
            System.out.println("Lỗi: cần nhập số nguyên trong phạm vi int.");
            return;
        }

        int number = input.nextInt();
        try {
            printMultiplicationTable(number);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    /** In bảng nhân 7 từ 1 đến 10, không đọc bàn phím. */
    public static void runDemo() {
        printMultiplicationTable(7);
    }

    /**
     * In đúng 10 dòng từ number × 1 đến number × 10 ra System.out.
     * @param number số nguyên trong [0, Integer.MAX_VALUE], tích tính bằng long
     * @throws IllegalArgumentException nếu number âm, kiểm tra trước khi in
     */
    public static void printMultiplicationTable(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Bảng nhân yêu cầu số >= 0.");
        }

        for (int multiplier = 1; multiplier <= 10; multiplier++) {
            // Chuyển sang long trước khi nhân để tránh tràn int.
            long product = (long) number * multiplier;
            System.out.printf("%d × %d = %d%n", number, multiplier, product);
        }
    }
}
