package week1.a1;

import month1_syntax_brainstorm.week1.monday.SafeDivision;
import month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle;
import month1_syntax_brainstorm.week1.tuesday.TemperatureRoundTrip;

/** Kiểm tra độc lập bằng main; không cần JUnit. */
public class FoundationModuleTest {
    private static int passed;

    public static void main(String[] args) {
        check("Chia nguyên 7/2", "3".equals(SafeDivision.safeDivide(7, 2)));
        check("Chia thực 7/2.0", "3.5".equals(SafeDivision.safeDivide(7, 2.0)));
        check("Mẫu nguyên 0", "Không thể chia cho 0.".equals(SafeDivision.safeDivide(1, 0)));
        check("Mẫu thực 0", "Không thể chia cho 0.".equals(SafeDivision.safeDivide(1.0, 0.0)));
        check("Mẫu thực -0.0", "Không thể chia cho 0.".equals(SafeDivision.safeDivide(1.0, -0.0)));
        check("Chia nguyên âm bỏ phần lẻ về 0", "-3".equals(SafeDivision.safeDivide(-7, 2)));

        close("0°C thành 32°F", 32, TemperatureAndRectangle.celsiusToFahrenheit(0));
        close("-40°C thành -40°F", -40, TemperatureAndRectangle.celsiusToFahrenheit(-40));
        close("100°C thành 212°F", 212, TemperatureAndRectangle.celsiusToFahrenheit(100));
        close("Diện tích 3 x 4", 12, TemperatureAndRectangle.rectangleArea(3, 4));
        rejectsArea(0, 4);
        rejectsArea(-1, 4);
        rejectsArea(3, 0);
        rejectsArea(3, -1);
        rejectsArea(Double.NaN, 4);

        close("-40°F thành -40°C", -40, TemperatureRoundTrip.fahrenheitToCelsius(-40));
        close("32°F thành 0°C", 0, TemperatureRoundTrip.fahrenheitToCelsius(32));
        close("212°F thành 100°C", 100, TemperatureRoundTrip.fahrenheitToCelsius(212));
        for (double celsius : new double[]{-40, 0, 100}) {
            double restored = TemperatureRoundTrip.fahrenheitToCelsius(
                    TemperatureAndRectangle.celsiusToFahrenheit(celsius));
            close("Khứ hồi " + celsius + "°C", celsius, restored);
        }
        System.out.println("Results: " + passed + " passed, 0 failed");
    }

    private static void rejectsArea(double length, double width) {
        try {
            TemperatureAndRectangle.rectangleArea(length, width);
        } catch (IllegalArgumentException expected) {
            check("Từ chối kích thước " + length + ", " + width, true);
            return;
        }
        throw new AssertionError("Không từ chối kích thước " + length + ", " + width);
    }

    private static void close(String name, double expected, double actual) {
        check(name, Math.abs(expected - actual) <= 1e-9);
    }

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAIL: " + name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }
}
