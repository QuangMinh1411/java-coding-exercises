package month1_syntax_brainstorm.week1.saturday;

import java.util.Locale;
import java.util.Scanner;
import month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle;

/** Menu gọi lại các hàm đổi nhiệt độ và tính diện tích đã viết ở bài thứ Ba. */
public class TemperatureAreaMenu {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(Locale.US)) {
            int choice;
            do {
                showMenu();
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Nhập nhiệt độ Celsius (có thể âm):");
                        double celsius = input.nextDouble();
                        double fahrenheit = TemperatureAndRectangle.celsiusToFahrenheit(celsius);
                        System.out.println("Kết quả: " + celsius + " °C = " + fahrenheit + " °F");
                        break;
                    case 2:
                        System.out.println("Nhập chiều dài và chiều rộng (hai số > 0, cách nhau bằng khoảng trắng):");
                        double length = input.nextDouble();
                        double width = input.nextDouble();
                        try {
                            double area = TemperatureAndRectangle.rectangleArea(length, width);
                            System.out.println("Diện tích hình chữ nhật: " + area);
                        } catch (IllegalArgumentException exception) {
                            System.out.println("Lỗi: " + exception.getMessage());
                        }
                        break;
                    case 0:
                        System.out.println("Kết thúc chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Hãy chọn 1, 2 hoặc 0.");
                }
            } while (choice != 0);
        }
    }

    private static void showMenu() {
        System.out.println("=== MENU ===");
        System.out.println("1. Đổi nhiệt độ Celsius sang Fahrenheit");
        System.out.println("2. Tính diện tích hình chữ nhật");
        System.out.println("0. Thoát");
        System.out.println("Dùng dấu chấm cho số thập phân (ví dụ: 2.5).");
        System.out.println("Nhập lựa chọn:");
    }
}
