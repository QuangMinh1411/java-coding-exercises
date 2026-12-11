package month1_syntax_brainstorm.week1.wednesday;

import java.util.Locale;
import java.util.Scanner;

/**
 * Bài 4, mục 9 trong Elementary.md: tính giá trị đầu tư với lãi kép hàng tháng.
 * Ví dụ: đầu tư 1000 USD, lãi suất năm 12%, trong 1 năm → 1126.83 USD.
 */
public class FutureInvestmentValue {
    public static void main(String[] args) {
        final int MONTHS_PER_YEAR = 12;
        // Dùng dấu chấm khi nhập phần thập phân, ví dụ lãi suất 3.25.
        Scanner input = new Scanner(System.in).useLocale(Locale.US);

        // 1. Input: lãi suất nhập theo phần trăm, ví dụ 12 nghĩa là 12%/năm.
        System.out.print("Nhập số tiền đầu tư ban đầu (USD, >= 0): ");
        double investmentAmount = input.nextDouble();
        System.out.print("Nhập lãi suất năm (%, >= 0): ");
        double annualInterestRate = input.nextDouble();
        System.out.print("Nhập số năm đầu tư (số nguyên >= 0): ");
        int numberOfYears = input.nextInt();
        if (!Double.isFinite(investmentAmount) || investmentAmount < 0
                || !Double.isFinite(annualInterestRate) || annualInterestRate < 0
                || numberOfYears < 0) {
            System.out.println("Số tiền và lãi suất phải hữu hạn; các giá trị nhập phải không âm.");
            return;
        }

        // 2. Process: đổi %/năm sang lãi suất tháng dạng thập phân.
        double monthlyInterestRate = annualInterestRate / 100.0 / MONTHS_PER_YEAR;
        // Dùng long để phép nhân số năm với 12 không bị tràn int.
        long numberOfMonths = (long) numberOfYears * MONTHS_PER_YEAR;
        double futureValue = investmentAmount
                * Math.pow(1 + monthlyInterestRate, numberOfMonths);

        // 3. Output: định dạng tiền với 2 chữ số thập phân.
        System.out.printf(Locale.US, "Giá trị đầu tư sau %d năm: %.2f USD%n",
                numberOfYears, futureValue);
    }
}
