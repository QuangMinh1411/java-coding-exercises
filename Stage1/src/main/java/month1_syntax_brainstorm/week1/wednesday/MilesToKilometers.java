package month1_syntax_brainstorm.week1.wednesday;

import java.util.Locale;
import java.util.Scanner;

/**
 * Bài 1, mục 9 trong Elementary.md: chuyển đổi dặm sang kilômét.
 * Ví dụ: nhập 10 dặm → 16.000 km.
 */
public class MilesToKilometers {
    public static void main(String[] args) {
        final double KILOMETERS_PER_MILE = 1.6;
        // Dùng dấu chấm khi nhập phần thập phân, ví dụ 2.5.
        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        // 1. Input: đọc số dặm từ bàn phím.
        System.out.print("Nhập số dặm (>= 0): ");
        double miles = input.nextDouble();
        if (!Double.isFinite(miles) || miles < 0) {
            System.out.println("Số dặm phải là số hữu hạn không âm.");
            return;
        }

        // 2. Process: 1 dặm = 1.6 km theo đề bài.
        double kilometers = miles * KILOMETERS_PER_MILE;

        // 3. Output: hiển thị kết quả với 3 chữ số thập phân.
        System.out.printf(Locale.US, "%.3f dặm = %.3f km%n", miles, kilometers);
    }
}
