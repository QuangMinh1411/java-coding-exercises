package month1_syntax_brainstorm.week1;

/**
 * Minh họa Bài 5 (Exercise 1.11, mục 9 — Chương 1):
 * Dự báo dân số trong 5 năm tiếp theo dựa trên giả định:
 * - Dân số hiện tại: 312,032,486 người
 * - Một năm có 365 ngày
 * - Cứ 7 giây có 1 trẻ em sinh ra, 13 giây có 1 người mất đi, 45 giây có 1 người nhập cư mới.
 */
public class PopulationProjection {
    public static void main(String[] args) {
        double currentPopulation = 312_032_486.0;
        // Dùng 365.0 (số thực) để mọi phép chia phía dưới là phép chia số thực, không bị mất phần thập phân
        double secondsPerYear = 365.0 * 24 * 60 * 60;

        double birthsPerYear = secondsPerYear / 7.0;
        double deathsPerYear = secondsPerYear / 13.0;
        double immigrantsPerYear = secondsPerYear / 45.0;
        double netChangePerYear = birthsPerYear - deathsPerYear + immigrantsPerYear;

        System.out.printf("Dân số hiện tại: %,d người%n", Math.round(currentPopulation));
        System.out.printf("Biến động ròng mỗi năm: %,.2f người%n", netChangePerYear);
        System.out.println("--------------------------------------------------");

        for (int year = 1; year <= 5; year++) {
            double projectedPopulation = currentPopulation + year * netChangePerYear;
            System.out.printf("Năm %d: %,.2f người (làm tròn: %,d)%n",
                    year, projectedPopulation, Math.round(projectedPopulation));
        }
    }
}
