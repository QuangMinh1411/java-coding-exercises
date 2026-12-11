package month1_syntax_brainstorm.week1;

/**
 * Minh họa Bài 4 (Exercise 1.5, mục 9 — Chương 1):
 * Tính và hiển thị giá trị số thực của biểu thức:
 * (9.5 * 4.5 - 2.5 * 3) / (45.5 - 3.5).
 */
public class ComputeArithmeticExpression {
    public static void main(String[] args) {
        // Sử dụng số thực literal (có dấu chấm thập phân) để tránh phép chia số nguyên bị cắt cụt
        // Dấu ngoặc đơn xác định rõ tử số và mẫu số theo đúng thứ tự ưu tiên toán tử
        double result = (9.5 * 4.5 - 2.5 * 3) / (45.5 - 3.5);

        System.out.print("(9.5 * 4.5 - 2.5 * 3) / (45.5 - 3.5) = ");
        System.out.println(result);
    }
}
