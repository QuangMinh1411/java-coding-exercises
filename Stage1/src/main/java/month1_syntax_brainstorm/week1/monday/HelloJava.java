package month1_syntax_brainstorm.week1.monday;

/** Bài nền tảng: giới thiệu và minh họa biểu thức, không nhận input bàn phím. */
public class HelloJava {
    public static void main(String[] args) {
        runDemo();
    }

    /** Không có đầu vào; in đúng ba dòng giới thiệu rồi ba kết quả biểu thức. */
    public static void runDemo() {
        System.out.println("Xin chào, Java!");
        System.out.println("Mình đang học lập trình Java ở Stage1.");
        System.out.println("Đây là bài thực hành đầu tiên của tuần 1.");

        // Dự đoán trước khi chạy: 7 / 2 = 3 (chia hai số nguyên, bỏ phần lẻ).
        System.out.println("7/2 = " + (7 / 2));
        // Dự đoán trước khi chạy: 7 / 2.0 = 3.5 (phép chia với double).
        System.out.println("7/2.0 = " + (7 / 2.0));
        // Dự đoán trước khi chạy: tính trong ngoặc trước, (2 + 3) * 4 = 20.
        System.out.println("(2+3)*4 = " + ((2 + 3) * 4));
    }
}
