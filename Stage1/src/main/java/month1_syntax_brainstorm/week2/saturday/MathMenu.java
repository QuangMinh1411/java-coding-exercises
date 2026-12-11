package month1_syntax_brainstorm.week2.saturday;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;
import month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle;
import month1_syntax_brainstorm.week2.thursday.EuclideanGcd;
import month1_syntax_brainstorm.week2.wednesday.PrimeNumbers;

/** Nhập/xuất và điều phối menu, gọi các lớp tính toán đã có. */
public class MathMenu {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(Locale.US)) {
            int choice;
            do {
                showMenu();
                choice = input.nextInt();
                try {
                    switch (choice) {
                        case 1:
                            handleTemperature(input);
                            break;
                        case 2:
                            handleArea(input);
                            break;
                        case 3:
                            handlePrime(input);
                            break;
                        case 4:
                            handleGcd(input);
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("Lựa chọn không hợp lệ. Hãy chọn 1, 2, 3, 4 hoặc 0.");
                    }
                } catch (IllegalArgumentException exception) {
                    System.out.println("Lỗi: " + exception.getMessage());
                }
            } while (choice != 0);
        } catch (NoSuchElementException exception) {
            System.out.println("Lỗi: Thiếu dữ liệu hoặc số nhập không đúng kiểu/miền đã hướng dẫn.");
        }
        System.out.println("Kết thúc chương trình.");
    }

    private static void showMenu() {
        System.out.println("=== MENU ===");
        System.out.println("1. Đổi nhiệt độ Celsius sang Fahrenheit");
        System.out.println("2. Tính diện tích hình chữ nhật");
        System.out.println("3. Kiểm tra số nguyên tố (isPrime)");
        System.out.println("4. Tìm ước chung lớn nhất (GCD)");
        System.out.println("0. Thoát");
        System.out.println("Nhập lựa chọn:");
    }

    private static void handleTemperature(Scanner input) {
        System.out.println("Nhập Celsius kiểu double, cho phép âm, dùng dấu chấm thập phân:");
        double celsius = input.nextDouble();
        double fahrenheit = TemperatureAndRectangle.celsiusToFahrenheit(celsius);
        System.out.println("Kết quả: " + celsius + " °C = " + fahrenheit + " °F");
    }

    private static void handleArea(Scanner input) {
        System.out.println("Nhập hai kích thước kiểu double > 0, cách nhau bằng khoảng trắng, dùng dấu chấm thập phân:");
        double length = input.nextDouble();
        double width = input.nextDouble();
        double area = TemperatureAndRectangle.rectangleArea(length, width);
        System.out.println("Diện tích hình chữ nhật: " + area);
    }

    private static void handlePrime(Scanner input) {
        System.out.println("Nhập n kiểu int (-2147483648 đến 2147483647), n < 2 cho kết quả false:");
        int n = input.nextInt();
        System.out.println("isPrime(" + n + ") = " + PrimeNumbers.isPrime(n));
    }

    private static void handleGcd(Scanner input) {
        System.out.println("Nhập a, b kiểu long từ 0 đến 9223372036854775807, gcd(0, 0) = 0:");
        long a = input.nextLong();
        long b = input.nextLong();
        System.out.println("gcd(" + a + ", " + b + ") = " + EuclideanGcd.gcd(a, b));
    }
}
