package month1_syntax_brainstorm.week1.tuesday;

/**
 * Minh hoạ chuyển Fahrenheit về Celsius và kiểm tra round-trip:
 * Celsius ban đầu → Fahrenheit → Celsius khôi phục.
 */
public class TemperatureRoundTrip {
    // Số thực có thể có sai số làm tròn, nên so sánh với một ngưỡng nhỏ.
    private static final double EPSILON = 1e-9;

    public static void main(String[] args) {
        runDemo();
    }

    /**
     * In và kiểm tra ba vòng C → F → C tại -40, 0, 100°C; không đọc bàn phím.
     * @throws AssertionError nếu Fahrenheit hoặc nhiệt độ khôi phục lệch quá 1e-9
     */
    public static void runDemo() {
        checkRoundTrip(-40, -40);
        checkRoundTrip(0, 32);
        checkRoundTrip(100, 212);
    }

    /**
     * Nhận nhiệt độ Fahrenheit, cho phép số âm; không gây tác dụng phụ.
     * @return Celsius theo (fahrenheit - 32) * (5.0 / 9);
     *         giá trị đặc biệt và tràn số tuân theo phép toán double của Java
     */
    public static double fahrenheitToCelsius(double fahrenheit) {
        // Phải trừ 32 trước; dùng 5.0 / 9 để tránh phép chia số nguyên (= 0).
        // Nhiệt độ âm vẫn hợp lệ.
        return (fahrenheit - 32) * (5.0 / 9);
    }

    private static void checkRoundTrip(double celsius, double expectedFahrenheit) {
        // Bước 1 — input: nhiệt độ Celsius ban đầu.
        System.out.println("1. Input: " + celsius + "°C");

        // Bước 2 — công thức: chuyển đi rồi chuyển ngược bằng hàm mới.
        System.out.println("2. Công thức: °F = °C × (9.0 / 5) + 32; °C = (°F - 32) × (5.0 / 9)");
        // Tái sử dụng hàm đổi Celsius sang Fahrenheit từ bài trước.
        double fahrenheit = TemperatureAndRectangle.celsiusToFahrenheit(celsius);
        double restoredCelsius = fahrenheitToCelsius(fahrenheit);

        // Bước 3 — output: in vòng chuyển đổi và kiểm tra sai số.
        System.out.println("3. Output: " + celsius + "°C → " + fahrenheit
                + "°F → " + restoredCelsius + "°C");
        double error = Math.abs(restoredCelsius - celsius);
        // Kiểm cả kết quả trung gian để tránh hai công thức sai bù trừ nhau.
        if (!(Math.abs(fahrenheit - expectedFahrenheit) <= EPSILON)
                || !(error <= EPSILON)) {
            throw new AssertionError("FAIL: kết quả chuyển đổi không khớp giá trị mong đợi.");
        }
        System.out.println("PASS: sai số round-trip = " + error + " (≤ " + EPSILON + ")");
        System.out.println();
    }
}
