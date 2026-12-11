package month1_syntax_brainstorm.week1.wednesday;

import java.util.Locale;
import java.util.Scanner;

/**
 * Bài 3, mục 9 trong Elementary.md: tính BMI từ cân nặng (pound) và chiều cao (inch).
 * Ví dụ: nhập 95.5 pound và 50 inch → BMI = 26.86.
 */
public class ComputeBMI {
    public static void main(String[] args) {
        final double KILOGRAMS_PER_POUND = 0.45359237;
        final double METERS_PER_INCH = 0.0254;
        // Dùng dấu chấm khi nhập phần thập phân, ví dụ 95.5.
        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        // 1. Input: nhập cân nặng và chiều cao theo đơn vị của đề bài.
        System.out.print("Nhập cân nặng (pound): ");
        double weightInPounds = input.nextDouble();
        System.out.print("Nhập chiều cao (inch): ");
        double heightInInches = input.nextDouble();
        if (!Double.isFinite(weightInPounds) || weightInPounds <= 0
                || !Double.isFinite(heightInInches) || heightInInches <= 0) {
            System.out.println("Cân nặng và chiều cao phải là số hữu hạn lớn hơn 0.");
            return;
        }

        // 2. Process: đổi sang kg và mét trước khi áp dụng BMI = kg / m².
        double weightInKilograms = weightInPounds * KILOGRAMS_PER_POUND;
        double heightInMeters = heightInInches * METERS_PER_INCH;
        double bmi = weightInKilograms / (heightInMeters * heightInMeters);

        // 3. Output: làm tròn khi hiển thị, giữ nguyên độ chính xác lúc tính.
        System.out.printf(Locale.US, "Cân nặng: %.2f kg%n", weightInKilograms);
        System.out.printf(Locale.US, "Chiều cao: %.4f m%n", heightInMeters);
        System.out.printf(Locale.US, "BMI = %.2f%n", bmi);
    }
}
