package month1_syntax_brainstorm.week1.friday;

public class LossyConversion {
    public static void main(String[] args) {
        double value = 19.99;
        // Yêu cầu giữ phần thập phân: không ép sang int vì sẽ mất phần lẻ.
        double result = value;
        System.out.println(result);
    }
}
