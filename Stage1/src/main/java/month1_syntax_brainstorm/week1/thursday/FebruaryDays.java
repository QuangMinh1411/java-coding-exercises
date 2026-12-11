package month1_syntax_brainstorm.week1.thursday;

public class FebruaryDays {
    public static void main(String[] args) {
        runDemo();
    }

    /** In so ngay thang 2 o nam the ky, nam nhuan thuong va nam thuong. */
    public static void runDemo() {
        for (int year : new int[]{1900, 2000, 2024, 2025}) {
            System.out.println("Tháng 2 năm " + year + " có "
                    + daysInFebruary(year) + " ngày.");
        }
    }

    /**
     * Trả về số ngày của tháng 2: năm nhuận có 29 ngày, năm thường có 28 ngày.
     *
     * @param year năm dương, phải lớn hơn 0
     * @throws IllegalArgumentException nếu year <= 0
     */
    public static int daysInFebruary(int year) {
        // isLeapYear cũng kiểm tra hợp đồng year > 0.
        return LeapYear.isLeapYear(year) ? 29 : 28;
    }
}
