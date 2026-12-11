package month1_syntax_brainstorm.week2.a1;

import month1_syntax_brainstorm.week2.monday.SumAndFactorial;
import month1_syntax_brainstorm.week2.monday.SumOfDigits;
import month1_syntax_brainstorm.week2.tuesday.DigitCount;
import month1_syntax_brainstorm.week2.tuesday.MultiplicationTable;
import month1_syntax_brainstorm.week2.tuesday.ReverseDigits;

/** A1 tuần 2, ghép hai bài nền tảng và hai bài mở rộng bằng các lớp đã có. */
public class FoundationModule {
    /** In hai bài gốc và hai bài mở rộng với dữ liệu cố định, không dùng args hay nhập bàn phím. */
    public static void main(String[] args) {
        System.out.println("=== A1.1: Tính tổng và giai thừa ===");
        SumAndFactorial.runDemo();
        System.out.println("=== A1.2: Bảng cửu chương và chữ số ===");
        MultiplicationTable.runDemo();
        DigitCount.runDemo();
        System.out.println("=== Mở rộng 1: Tổng chữ số ===");
        SumOfDigits.runDemo();
        System.out.println("=== Mở rộng 2: Đảo chữ số ===");
        ReverseDigits.runDemo();
    }
}
