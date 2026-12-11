package week3.monday;

import month1_syntax_brainstorm.week3.monday.StudentGrades;

import java.util.Arrays;

/** Chạy main để kiểm tra xếp loại học lực, giá trị biên và lỗi đầu vào. */
public class StudentGradesTest {
    public static void main(String[] args) {
        // Bộ test mẫu kinh điển của Exercise 7.1 (best = 70):
        // 40 -> F (< 50), 55 -> C (>= 55), 70 -> A (>= 65), 58 -> C (>= 55)
        check(new double[]{40, 55, 70, 58}, 70.0, new char[]{'F', 'C', 'A', 'C'});

        // Kiểm tra đầy đủ các mốc biên A, B, C, D, F với best = 100
        check(new double[]{100, 95, 94.9, 90, 89.9, 85, 84.9, 80, 79.9},
            100.0, new char[]{'A', 'A', 'B', 'B', 'C', 'C', 'D', 'D', 'F'});

        // Một sinh viên duy nhất -> luôn là A
        check(new double[]{35.5}, 35.5, new char[]{'A'});

        // Tất cả điểm bằng nhau (kể cả bằng 0 hoặc âm) -> tất cả là A
        check(new double[]{0.0, 0.0, 0.0}, 0.0, new char[]{'A', 'A', 'A'});
        check(new double[]{-15.0, -5.0, -25.0}, -5.0, new char[]{'B', 'A', 'D'});

        for (double[] invalid : new double[][]{
            null,
            new double[0],
            new double[]{8.5, Double.NaN},
            new double[]{8.5, Double.POSITIVE_INFINITY},
            new double[]{Double.NEGATIVE_INFINITY}
        }) {
            rejects(() -> StudentGrades.findBest(invalid));
            rejects(() -> StudentGrades.assignGrades(invalid));
        }

        rejects(() -> StudentGrades.gradeFor(Double.NaN, 10.0));
        rejects(() -> StudentGrades.gradeFor(10.0, Double.POSITIVE_INFINITY));

        System.out.println("PASS: 5 bộ điểm hợp lệ và 12 ca kiểm tra đầu vào không hợp lệ.");
    }

    private static void check(double[] scores, double expectedBest, char[] expectedGrades) {
        double[] original = scores.clone();
        double actualBest = StudentGrades.findBest(scores);
        char[] actualGrades = StudentGrades.assignGrades(scores);

        if (Double.compare(actualBest, expectedBest) != 0) {
            throw new AssertionError("Sai best với " + Arrays.toString(scores)
                + ": mong đợi " + expectedBest + ", nhận được " + actualBest);
        }
        if (!Arrays.equals(actualGrades, expectedGrades)) {
            throw new AssertionError("Sai xếp loại với " + Arrays.toString(scores)
                + ": mong đợi " + Arrays.toString(expectedGrades)
                + ", nhận được " + Arrays.toString(actualGrades));
        }
        if (!Arrays.equals(scores, original)) {
            throw new AssertionError("Đã làm thay đổi mảng đầu vào.");
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            if (exception.getMessage() == null || exception.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException với dữ liệu không hợp lệ.");
    }
}
