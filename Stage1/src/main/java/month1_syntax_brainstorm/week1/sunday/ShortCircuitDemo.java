package month1_syntax_brainstorm.week1.sunday;

/** Minh họa điều kiện && bảo vệ phép chia khi mẫu số bằng 0. */
public class ShortCircuitDemo {
    public static void main(String[] args) {
        int numerator = 7;
        int denominator = 0;

        // Java chỉ tính vế phải của && khi vế trái là true.
        boolean accepted = denominator != 0 && numerator / denominator > 2;

        System.out.println("Tử số: " + numerator);
        System.out.println("Mẫu số: " + denominator);
        if (accepted) {
            System.out.println("Đạt: mẫu khác 0 và thương nguyên lớn hơn 2.");
        } else {
            System.out.println("Không đạt: mẫu bằng 0 hoặc thương nguyên không lớn hơn 2.");
        }
    }
}
