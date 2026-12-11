package month1_syntax_brainstorm.week1.wednesday;

import java.util.Scanner;

/**
 * Bài 5, mục 9 trong Elementary.md: đổi tiền bằng số nguyên cents, tránh lỗi số thực.
 * Ví dụ: 1156 cents → 11 dollars, 2 quarters, 0 dimes, 1 nickel, 1 penny.
 */
public class ComputeChange {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Input: nhập trực tiếp số nguyên cents, không nhập số đô la dạng double.
        System.out.print("Nhập tổng số cents (số nguyên >= 0, ví dụ 1156): ");
        int totalCents = input.nextInt();
        if (totalCents < 0) {
            System.out.println("Tổng số cents phải không âm.");
            return;
        }

        // 2. Process: lấy mệnh giá lớn nhất trước để tối thiểu số tờ/đồng.
        // Với hệ mệnh giá 100, 25, 10, 5, 1 cents, cách này cho kết quả tối ưu.
        // Phép / tính số lượng; phép % giữ số cents còn lại.
        int dollars = totalCents / 100;
        int remainingCents = totalCents % 100;

        int quarters = remainingCents / 25;
        remainingCents %= 25;

        int dimes = remainingCents / 10;
        remainingCents %= 10;

        int nickels = remainingCents / 5;
        int pennies = remainingCents % 5;
        int totalPieces = dollars + quarters + dimes + nickels + pennies;

        // 3. Output: toàn bộ số tiền và số lượng đều dùng kiểu nguyên.
        System.out.println(totalCents + " cents được đổi thành:");
        System.out.println("Dollars (100 cents): " + dollars);
        System.out.println("Quarters (25 cents): " + quarters);
        System.out.println("Dimes (10 cents): " + dimes);
        System.out.println("Nickels (5 cents): " + nickels);
        System.out.println("Pennies (1 cent): " + pennies);
        System.out.println("Tổng số tờ/đồng: " + totalPieces);
    }
}
