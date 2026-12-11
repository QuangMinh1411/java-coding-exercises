package month1_syntax_brainstorm.week1.thursday;

public class LeapYear {
    public static void main(String[] args) {
        runDemo();
    }

    /** In cac nam mau va ca sai year = 0; khong nhap du lieu ban phim. */
    public static void runDemo() {
        for (int year : new int[]{1900, 2000, 2024, 2025, 0}) {
            try {
                System.out.println(year + " → " + isLeapYear(year));
            } catch (IllegalArgumentException e) {
                System.out.println(year + " → lỗi: " + e.getMessage());
            }
        }
    }

    /**
     * Kiểm tra năm nhuận theo lịch Gregory, với hợp đồng year > 0.
     * Áp dụng quy tắc này cho mọi năm nguyên dương, không xét lịch sử đổi lịch.
     * Không đọc/ghi console và không thay đổi trạng thái bên ngoài.
     *
     * @return true nếu chia hết cho 400, hoặc chia hết cho 4 nhưng không cho 100
     * @throws IllegalArgumentException nếu year <= 0
     */
    public static boolean isLeapYear(int year) {
        if (year <= 0) {
            throw new IllegalArgumentException("Năm phải lớn hơn 0.");
        }
        // Kiểm tra 400 trước vì đây là ngoại lệ của quy tắc chia hết cho 100.
        if (year % 400 == 0) {
            return true;
        }
        // Các năm tròn thế kỷ còn lại không phải năm nhuận.
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }
}
