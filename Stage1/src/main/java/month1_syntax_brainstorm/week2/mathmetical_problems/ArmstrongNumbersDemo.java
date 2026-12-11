package month1_syntax_brainstorm.week2.mathmetical_problems;

import java.util.ArrayList;
import java.util.List;

/** Bài 9.3: tìm số Armstrong ba chữ số và đối chiếu khi loại chữ số 0. */
public class ArmstrongNumbersDemo {
    /**
     * Duyệt 100–999, dùng lại hàm tách chữ số ở mục 5.
     * Nếu excludeZeroDigits là true thì chỉ nhận số có mọi chữ số khác 0.
     */
    public static List<Integer> findThreeDigitArmstrongNumbers(boolean excludeZeroDigits) {
        List<Integer> result = new ArrayList<>();
        for (int n = 100; n <= 999; n++) {
            List<Integer> digits = MathProblemsDemo.digits(n);
            if (excludeZeroDigits && digits.contains(0)) {
                continue;
            }
            int sum = 0;
            for (int digit : digits) {
                sum += digit * digit * digit;
            }
            if (sum == n) {
                result.add(n);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Tất cả: " + findThreeDigitArmstrongNumbers(false));
        // [153, 370, 371, 407]
        System.out.println("Không chứa chữ số 0: " + findThreeDigitArmstrongNumbers(true));
        // [153, 371]
    }
}
