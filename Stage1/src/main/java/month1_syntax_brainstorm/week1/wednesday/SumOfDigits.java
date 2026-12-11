package month1_syntax_brainstorm.week1.wednesday;

import java.util.Scanner;

/**
 * Bài 2, mục 9 trong Elementary.md: tính tổng chữ số của số nguyên từ 0 đến 1000.
 * Ví dụ: nhập 932 → tổng chữ số là 14; nhập 1000 → tổng là 1.
 */
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Input: miền giá trị bao gồm cả 0 và 1000.
        System.out.print("Nhập số nguyên từ 0 đến 1000: ");
        int number = input.nextInt();
        if (number < 0 || number > 1000) {
            System.out.println("Số nhập vào phải nằm trong khoảng 0 đến 1000.");
            return;
        }

        // 2. Process: / 10 loại bỏ chữ số cuối; % 10 lấy chữ số cuối.
        int ones = number % 10;
        int tens = (number / 10) % 10;
        int hundreds = (number / 100) % 10;
        // Cần tính thêm hàng nghìn để xử lý đúng trường hợp 1000.
        int thousands = number / 1000;
        int sum = thousands + hundreds + tens + ones;

        // 3. Output: in tổng các chữ số.
        System.out.println("Tổng các chữ số của " + number + " là " + sum);
    }
}
