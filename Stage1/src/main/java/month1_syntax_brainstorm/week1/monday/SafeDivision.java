package month1_syntax_brainstorm.week1.monday;

/** Bài mở rộng HelloJava: kiểm tra mẫu số trước khi chia. */
public class SafeDivision {
    public static void main(String[] args) {
        runDemo();
    }

    /** In ba ca mẫu: chia nguyên, chia thực và mẫu số bằng 0; không đọc bàn phím. */
    public static void runDemo() {
        System.out.println("7/2 = " + safeDivide(7, 2));
        System.out.println("7/2.0 = " + safeDivide(7, 2.0));
        System.out.println("1/0 = " + safeDivide(1, 0));
    }

    /**
     * Nhận hai số nguyên bất kỳ; không in ra console và không sửa dữ liệu ngoài.
     * @return thông báo nếu mẫu bằng 0; ngược lại là chuỗi thương nguyên theo Java
     *         (bỏ phần lẻ về phía 0; MIN_VALUE / -1 vẫn là MIN_VALUE do tràn int)
     */
    public static String safeDivide(int numerator, int denominator) {
        if (denominator == 0) {
            return "Không thể chia cho 0.";
        }
        return String.valueOf(numerator / denominator);
    }

    /**
     * Nhận hai giá trị double; không in ra console và không sửa dữ liệu ngoài.
     * @return thông báo nếu mẫu là +0.0 hoặc -0.0; ngược lại là chuỗi kết quả
     *         phép chia double của Java (có thể là NaN hoặc Infinity)
     */
    public static String safeDivide(double numerator, double denominator) {
        if (denominator == 0.0) {
            return "Không thể chia cho 0.";
        }
        return String.valueOf(numerator / denominator);
    }
}
