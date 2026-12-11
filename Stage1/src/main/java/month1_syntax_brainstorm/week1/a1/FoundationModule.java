package month1_syntax_brainstorm.week1.a1;

import month1_syntax_brainstorm.week1.monday.HelloJava;
import month1_syntax_brainstorm.week1.monday.SafeDivision;
import month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle;
import month1_syntax_brainstorm.week1.tuesday.TemperatureRoundTrip;

/** A1: ghép hai bài nền tảng và hai bài mở rộng bằng các phương thức đã có. */
public class FoundationModule {
    /**
     * Không dùng args, không đọc bàn phím; in lần lượt hai bài gốc và hai bài mở rộng.
     * @throws AssertionError nếu bài mở rộng khứ hồi không đạt ngưỡng sai số
     */
    public static void main(String[] args) {
        System.out.println("=== A1.1: HelloJava ===");
        HelloJava.runDemo();
        System.out.println("=== A1.2: Nhiệt độ và diện tích ===");
        TemperatureAndRectangle.runDemo();
        System.out.println("=== Mở rộng 1: Chia an toàn ===");
        SafeDivision.runDemo();
        System.out.println("=== Mở rộng 2: Nhiệt độ khứ hồi ===");
        TemperatureRoundTrip.runDemo();
    }
}
