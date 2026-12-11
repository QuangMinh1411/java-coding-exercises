package month1_syntax_brainstorm.week1.a2;

import month1_syntax_brainstorm.week1.thursday.FebruaryDays;
import month1_syntax_brainstorm.week1.thursday.LeapYear;
import month1_syntax_brainstorm.week1.wednesday.ElementaryExercises;

/** A2: hai bai dieu kien va cac bien the, dung lai cac ham cua thu Tu/thu Nam. */
public class BoundaryVariantsModule {
    /** Khong doc ban phim, khong dung args; in cac vi du va bao loi neu tu kiem tra sai. */
    public static void main(String[] args) {
        System.out.println("=== Tìm max, phân loại điểm và biến thể tam giác ===");
        ElementaryExercises.runDemo();
        System.out.println("=== Kiểm tra năm nhuận ===");
        LeapYear.runDemo();
        System.out.println("=== Biến thể: số ngày tháng 2 ===");
        FebruaryDays.runDemo();
    }
}
