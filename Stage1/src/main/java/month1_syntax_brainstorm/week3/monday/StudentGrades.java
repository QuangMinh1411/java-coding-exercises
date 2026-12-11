package month1_syntax_brainstorm.week3.monday;

import java.util.Scanner;

/**
 * Minh họa Bài 1 (Mục 9, dựa theo Exercise *7.1, trang 302 trong SIngleArray.md):
 * Đọc điểm của {@code n} sinh viên vào mảng {@code double[] scores}, tìm điểm cao nhất
 * ({@code best}) và xếp loại học lực {@code A, B, C, D, F} cho từng sinh viên.
 */
public class StudentGrades {
    /**
     * Tìm điểm cao nhất trong mảng {@code scores}.
     *
     * @param scores mảng điểm gồm ít nhất một phần tử hữu hạn
     * @return điểm cao nhất ({@code best})
     * @throws IllegalArgumentException nếu mảng {@code null}, rỗng hoặc chứa giá trị không hữu hạn
     */
    public static double findBest(double[] scores) {
        requireValidScores(scores);

        double best = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > best) {
                best = scores[i];
            }
        }
        return best;
    }

    /**
     * Xếp loại học lực cho một điểm {@code score} dựa trên điểm cao nhất {@code best}:
     * <ul>
     *   <li>{@code A} nếu {@code score >= best - 5}</li>
     *   <li>{@code B} nếu {@code score >= best - 10}</li>
     *   <li>{@code C} nếu {@code score >= best - 15}</li>
     *   <li>{@code D} nếu {@code score >= best - 20}</li>
     *   <li>{@code F} cho các trường hợp còn lại</li>
     * </ul>
     *
     * @param score điểm của sinh viên
     * @param best điểm cao nhất trong lớp
     * @return ký tự xếp loại ({@code 'A'}, {@code 'B'}, {@code 'C'}, {@code 'D'}, hoặc {@code 'F'})
     * @throws IllegalArgumentException nếu {@code score} hoặc {@code best} không phải số hữu hạn
     */
    public static char gradeFor(double score, double best) {
        if (!Double.isFinite(score) || !Double.isFinite(best)) {
            throw new IllegalArgumentException("Điểm số và điểm cao nhất phải là số hữu hạn.");
        }

        if (score >= best - 5) {
            return 'A';
        } else if (score >= best - 10) {
            return 'B';
        } else if (score >= best - 15) {
            return 'C';
        } else if (score >= best - 20) {
            return 'D';
        } else {
            return 'F';
        }
    }

    /**
     * Xếp loại học lực cho toàn bộ mảng điểm {@code scores} theo điểm cao nhất trong mảng.
     *
     * @param scores mảng điểm sinh viên
     * @return mảng ký tự xếp loại tương ứng với từng sinh viên
     * @throws IllegalArgumentException nếu mảng không hợp lệ
     */
    public static char[] assignGrades(double[] scores) {
        double best = findBest(scores);
        char[] grades = new char[scores.length];
        for (int i = 0; i < scores.length; i++) {
            grades[i] = gradeFor(scores[i], best);
        }
        return grades;
    }

    private static void requireValidScores(double[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Mảng điểm không được null.");
        }
        if (scores.length == 0) {
            throw new IllegalArgumentException("Mảng điểm phải có ít nhất một phần tử.");
        }
        for (double score : scores) {
            if (!Double.isFinite(score)) {
                throw new IllegalArgumentException("Mảng điểm không được chứa giá trị NaN hoặc vô cực.");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Nhap so luong sinh vien: ");
            int n = input.nextInt();
            if (n <= 0) {
                System.out.println("So luong sinh vien phai lon hon 0.");
                return;
            }

            double[] scores = new double[n];
            double best = 0.0;

            // Vòng lặp 1: Nhập điểm vào mảng và đồng thời cập nhật điểm cao nhất (best).
            System.out.print("Nhap " + n + " diem so: ");
            for (int i = 0; i < n; i++) {
                scores[i] = input.nextDouble();
                if (!Double.isFinite(scores[i])) {
                    System.out.println("Diem so khong hop le.");
                    return;
                }
                if (i == 0 || scores[i] > best) {
                    best = scores[i];
                }
            }

            System.out.println("Diem cao nhat (best): " + best);

            // Vòng lặp 2: Duyệt mảng scores và dùng if - else if để in kết quả xếp loại.
            for (int i = 0; i < scores.length; i++) {
                char grade = gradeFor(scores[i], best);
                System.out.println("Sinh vien " + i + " co diem " + scores[i]
                    + " -> Xep loai " + grade);
            }
        }
    }
}
