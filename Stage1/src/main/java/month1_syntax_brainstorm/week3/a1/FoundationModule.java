package month1_syntax_brainstorm.week3.a1;

import java.util.Arrays;
import java.util.Locale;
import month1_syntax_brainstorm.week3.monday.ArrayStatistics;
import month1_syntax_brainstorm.week3.monday.StudentGrades;
import month1_syntax_brainstorm.week3.tuesday.ArrayReverseAndSearch;
import month1_syntax_brainstorm.week3.tuesday.RandomDigitCounter;

/**
 * A1 tuần 3: ghép hai bài nền tảng ("Min, max và trung bình mảng" và
 * "Đảo mảng và tìm tuyến tính") cùng hai bài mở rộng tương ứng
 * ({@link StudentGrades} và {@link RandomDigitCounter}).
 */
public class FoundationModule {
    /**
     * Tổng hợp min, max, trung bình và khoảng biến thiên của mảng {@code numbers}.
     *
     * <p>Hợp đồng: không đọc/ghi console, không làm thay đổi mảng đầu vào;
     * ném {@link IllegalArgumentException} nếu {@code numbers} là {@code null} hoặc rỗng.</p>
     *
     * @param numbers mảng số nguyên đầu vào (ít nhất 1 phần tử)
     * @return chuỗi định dạng thống kê theo {@link Locale#US}
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null} hoặc rỗng
     */
    public static String formatArrayStatistics(int[] numbers) {
        int min = ArrayStatistics.min(numbers);
        int max = ArrayStatistics.max(numbers);
        double average = ArrayStatistics.average(numbers);
        long range = ArrayStatistics.range(numbers);
        return String.format(Locale.US,
            "%s -> min=%d, max=%d, avg=%.2f, range=%d",
            Arrays.toString(numbers), min, max, average, range);
    }

    /**
     * Tạo bản sao của {@code numbers}, đảo mảng bản sao tại chỗ bằng
     * {@link ArrayReverseAndSearch#reverseInPlace(int[])}, rồi tìm vị trí đầu tiên và
     * tất cả vị trí xuất hiện của {@code target} trên mảng sau khi đảo.
     *
     * <p>Hợp đồng: không làm thay đổi mảng {@code numbers} ban đầu, không đọc/ghi console;
     * mảng rỗng vẫn hợp lệ (đảo giữ nguyên rỗng, {@code indexOf} trả {@code -1},
     * {@code indicesOf} trả mảng rỗng); ném {@link IllegalArgumentException} nếu
     * {@code numbers} là {@code null}.</p>
     *
     * @param numbers mảng số nguyên đầu vào
     * @param target giá trị cần tìm trên mảng đã đảo
     * @return chuỗi mô tả mảng đảo và kết quả tìm tuyến tính
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static String formatReverseAndSearch(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }

        int[] copy = numbers.clone();
        ArrayReverseAndSearch.reverseInPlace(copy);
        int firstIndex = ArrayReverseAndSearch.indexOf(copy, target);
        int[] allIndices = ArrayReverseAndSearch.indicesOf(copy, target);
        return Arrays.toString(numbers) + " -> đảo=" + Arrays.toString(copy)
            + ", indexOf(" + target + ")=" + firstIndex
            + ", indicesOf(" + target + ")=" + Arrays.toString(allIndices);
    }

    /** Chạy demo bài A1.1 với dữ liệu cố định, không đọc bàn phím. */
    public static void runArrayStatisticsDemo() {
        int[][] samples = {
            {2, 4, 6},
            {-3, -8, -1},
            {Integer.MIN_VALUE, Integer.MAX_VALUE},
            {}
        };
        for (int[] sample : samples) {
            try {
                System.out.println(formatArrayStatistics(sample));
            } catch (IllegalArgumentException exception) {
                System.out.println(Arrays.toString(sample) + " -> Lỗi: " + exception.getMessage());
            }
        }
    }

    /** Chạy demo bài A1.2 với dữ liệu cố định, không đọc bàn phím. */
    public static void runReverseAndSearchDemo() {
        System.out.println(formatReverseAndSearch(new int[]{1, 2, 3, 4}, 3));
        System.out.println(formatReverseAndSearch(new int[]{2, 1, 2, 5}, 2));
        System.out.println(formatReverseAndSearch(new int[]{5, 5}, 9));
        System.out.println(formatReverseAndSearch(new int[]{}, 1));
    }

    /** Chạy demo mở rộng 1 (StudentGrades) với bộ điểm mẫu cố định, không đọc bàn phím. */
    public static void runStudentGradesDemo() {
        double[] scores = {40.0, 55.0, 70.0, 58.0};
        double best = StudentGrades.findBest(scores);
        char[] grades = StudentGrades.assignGrades(scores);
        System.out.println("Diem dau vao: " + Arrays.toString(scores));
        System.out.println("Diem cao nhat (best): " + best);
        System.out.println("Xep loai tuong ung: " + Arrays.toString(grades));
    }

    /** Chạy demo mở rộng 2 (RandomDigitCounter) với dữ liệu cố định và 200 số ngẫu nhiên. */
    public static void runRandomDigitCounterDemo() {
        int[] fixedDigits = {0, 9, 0, 3, 5, 3, 0, 9, 1};
        int[] fixedCounts = RandomDigitCounter.countDigits(fixedDigits);
        System.out.println("Dem mang co dinh " + Arrays.toString(fixedDigits) + ": "
            + Arrays.toString(fixedCounts)
            + " (tong = " + RandomDigitCounter.totalCount(fixedCounts) + ")");

        int[] randomCounts = RandomDigitCounter.generateAndCount(RandomDigitCounter.DEFAULT_SAMPLE_SIZE);
        System.out.println("Dem " + RandomDigitCounter.DEFAULT_SAMPLE_SIZE
            + " so ngau nhien [0..9]: " + Arrays.toString(randomCounts)
            + " (tong = " + RandomDigitCounter.totalCount(randomCounts) + ")");
    }

    /** In lần lượt hai bài gốc và hai bài mở rộng với dữ liệu cố định, không dùng args hay bàn phím. */
    public static void main(String[] args) {
        System.out.println("=== A1.1: Min, max và trung bình mảng ===");
        runArrayStatisticsDemo();
        System.out.println("=== A1.2: Đảo mảng và tìm tuyến tính ===");
        runReverseAndSearchDemo();
        System.out.println("=== Mở rộng 1: Xếp loại học lực (StudentGrades) ===");
        runStudentGradesDemo();
        System.out.println("=== Mở rộng 2: Đếm tần suất chữ số 0..9 (RandomDigitCounter) ===");
        runRandomDigitCounterDemo();
    }
}
