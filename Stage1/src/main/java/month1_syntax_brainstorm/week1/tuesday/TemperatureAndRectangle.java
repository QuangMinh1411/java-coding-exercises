package month1_syntax_brainstorm.week1.tuesday;

/**
 * Minh hoạ biểu thức số, println và cách tránh lỗi logic trong ghi chú chương 1.
 * Mở rộng bằng phương thức, if và xử lý lỗi để kiểm tra dữ liệu đầu vào.
 * Input ở đây là các đối số đặt sẵn, chưa cần nhập từ bàn phím.
 */
public class TemperatureAndRectangle {
    public static void main(String[] args) {
        runDemo();
    }

    /** In các ca đổi nhiệt độ, diện tích và kích thước sai; không đọc bàn phím. */
    public static void runDemo() {
        // Kết quả mong đợi: 0°C → 32°F; -40°C → -40°F.
        showTemperature(0);
        showTemperature(-40);

        // Kết quả mong đợi: 3 × 4 → 12.
        showRectangle(3, 4);

        // Mỗi chiều đều phải dương: 0 và -1 phải báo lỗi ở cả hai vị trí.
        showRectangle(0, 4);
        showRectangle(-1, 4);
        showRectangle(3, 0);
        showRectangle(3, -1);
    }

    /**
     * Nhận nhiệt độ Celsius, cho phép số âm; không gây tác dụng phụ.
     * @return Fahrenheit theo công thức celsius * (9.0 / 5) + 32;
     *         giá trị đặc biệt và tràn số tuân theo phép toán double của Java
     */
    public static double celsiusToFahrenheit(double celsius) {
        // Nhiệt độ âm hợp lệ. Dùng 9.0 / 5 vì 9 / 5 chỉ cho kết quả 1.
        return celsius * (9.0 / 5) + 32;
    }

    /**
     * Nhận hai chiều cùng đơn vị, mỗi chiều phải lớn hơn 0; không gây tác dụng phụ.
     * @return tích hai chiều, đơn vị bình phương; có thể là Infinity khi tràn double
     *         hoặc khi một chiều là dương vô cực
     * @throws IllegalArgumentException nếu một chiều không > 0 (gồm cả NaN)
     */
    public static double rectangleArea(double length, double width) {
        if (!(length > 0) || !(width > 0)) {
            throw new IllegalArgumentException("Chiều dài và chiều rộng phải lớn hơn 0.");
        }
        return length * width;
    }

    private static void showTemperature(double celsius) {
        // Bước 1 — input: nhận nhiệt độ Celsius (có thể âm).
        System.out.println("1. Input: " + celsius + "°C");

        // Bước 2 — công thức: chuyển Celsius sang Fahrenheit.
        System.out.println("2. Công thức: °F = °C × (9.0 / 5) + 32");
        double fahrenheit = celsiusToFahrenheit(celsius);

        // Bước 3 — output: in kết quả ra console.
        System.out.println("3. Output: " + fahrenheit + "°F");
        System.out.println();
    }

    private static void showRectangle(double length, double width) {
        // Bước 1 — input: nhận chiều dài và chiều rộng.
        System.out.println("1. Input: chiều dài = " + length + ", chiều rộng = " + width);

        // Bước 2 — công thức: kiểm tra kích thước rồi tính diện tích.
        System.out.println("2. Công thức: diện tích = chiều dài × chiều rộng (cả hai > 0)");
        try {
            double area = rectangleArea(length, width);

            // Bước 3 — output: in diện tích hoặc thông báo lỗi dữ liệu.
            System.out.println("3. Output: diện tích = " + area);
        } catch (IllegalArgumentException exception) {
            System.out.println("3. Output: Lỗi — " + exception.getMessage());
        }
        System.out.println();
    }
}
