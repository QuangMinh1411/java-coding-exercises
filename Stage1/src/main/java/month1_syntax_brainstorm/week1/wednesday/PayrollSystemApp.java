package month1_syntax_brainstorm.week1.wednesday;

import java.util.Scanner;

/**
 * Mini Project: Payroll & Tax Deduction Calculation System
 * Description: Chương trình tính lương và khấu trừ thuế theo chuẩn IPO.
 * Course: Introduction to Java Programming - Chapter 2
 */
public class PayrollSystemApp {
    public static void main(String[] args) {
        // 1. Khởi tạo Scanner để nhập dữ liệu
        Scanner input = new Scanner(System.in);

        // 2. Nhận dữ liệu đầu vào (Input)
        System.out.println("==================================================");
        System.out.println("         HỆ THỐNG QUẢN LÝ LƯƠNG NHÂN VIÊN         ");
        System.out.println("==================================================");

        System.out.print("Nhập họ và tên nhân viên: ");
        String employeeName = input.nextLine();

        System.out.print("Nhập số giờ làm việc trong tuần (ví dụ: 40): ");
        double hoursWorked = input.nextDouble();

        System.out.print("Nhập mức thù lao mỗi giờ (USD, ví dụ: 20.50): ");
        double hourlyPayRate = input.nextDouble();

        System.out.print("Nhập tỷ lệ thuế liên bang (%, ví dụ: 20): ");
        double federalTaxRate = input.nextDouble();

        System.out.print("Nhập tỷ lệ thuế tiểu bang (%, ví dụ: 9): ");
        double stateTaxRate = input.nextDouble();

        // 3. Xử lý tính toán (Process)
        double grossPay = hoursWorked * hourlyPayRate;

        // Chuyển đổi tỷ lệ phần trăm sang số thập phân
        double federalWithholding = grossPay * (federalTaxRate / 100.0);
        double stateWithholding = grossPay * (stateTaxRate / 100.0);
        double totalDeduction = federalWithholding + stateWithholding;
        double netPay = grossPay - totalDeduction;

        // 4. Xuất kết quả báo cáo (Output) - Sử dụng kỹ thuật làm tròn 2 chữ số thập phân
        System.out.println("\n--------------------------------------------------");
        System.out.println("             BẢNG TỔNG KẾT THU NHẬP               ");
        System.out.println("--------------------------------------------------");
        System.out.println("Nhân viên: " + employeeName);
        System.out.println("Số giờ làm việc: " + hoursWorked);
        System.out.println("Lương theo giờ: $" + hourlyPayRate);
        System.out.println("Tổng thu nhập trước thuế (Gross Pay): $" +
                (int)(grossPay * 100) / 100.0);

        System.out.println("Khoản khấu trừ:");
        System.out.println("  - Thuế liên bang (" + federalTaxRate + "%): $" +
                (int)(federalWithholding * 100) / 100.0);
        System.out.println("  - Thuế tiểu bang (" + stateTaxRate + "%): $" +
                (int)(stateWithholding * 100) / 100.0);
        System.out.println("  - Tổng các khoản giảm trừ: $" +
                (int)(totalDeduction * 100) / 100.0);

        System.out.println("--------------------------------------------------");
        System.out.println("LƯƠNG THỰC LĨNH (NET PAY): $" +
                (int)(netPay * 100) / 100.0);
        System.out.println("==================================================");
    }
}
