package month1_syntax_brainstorm.week1;

/**
 * Minh họa Bài 3 (Exercise 1.4, mục 9 — Chương 1):
 * In bảng lũy thừa các cột a, a^2, a^3, a^4 với a từ 1 đến 4,
 * kết hợp nối chuỗi ký tự và tính toán số học trực tiếp trong lệnh in.
 */
public class PowerTable {
    public static void main(String[] args) {
        // Tiêu đề các cột của bảng
        System.out.println("a    a^2  a^3  a^4");

        // Dùng dấu ngoặc đơn để đảm bảo phép nhân thực hiện trước khi nối chuỗi (+)
        System.out.println("1    " + (1 * 1) + "    " + (1 * 1 * 1) + "    " + (1 * 1 * 1 * 1));
        System.out.println("2    " + (2 * 2) + "    " + (2 * 2 * 2) + "    " + (2 * 2 * 2 * 2));
        System.out.println("3    " + (3 * 3) + "    " + (3 * 3 * 3) + "   " + (3 * 3 * 3 * 3));
        System.out.println("4    " + (4 * 4) + "   " + (4 * 4 * 4) + "   " + (4 * 4 * 4 * 4));
    }
}
