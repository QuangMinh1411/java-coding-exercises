package week3.monday;

import month1_syntax_brainstorm.week3.monday.ArrayStatistics;

import java.util.Arrays;

/** Chạy main để kiểm tra kết quả, lỗi đầu vào và việc giữ nguyên mảng. */
public class ArrayStatisticsTest {
    public static void main(String[] args) {
        check(new int[]{2, 4, 6}, 2, 6, 4.0, 4L);
        check(new int[]{-5}, -5, -5, -5.0, 0L);
        check(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE},
            Integer.MAX_VALUE, Integer.MAX_VALUE, (double) Integer.MAX_VALUE, 0L);
        check(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE},
            Integer.MIN_VALUE, Integer.MIN_VALUE, (double) Integer.MIN_VALUE, 0L);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE},
            Integer.MIN_VALUE, Integer.MAX_VALUE, -0.5, 4_294_967_295L);
        check(new int[]{1, 2}, 1, 2, 1.5, 1L);
        check(new int[]{-3, -8, -1}, -8, -1, -4.0, 7L);
        check(new int[]{0, 0}, 0, 0, 0.0, 0L);

        for (int[] invalid : new int[][]{new int[0], null}) {
            rejects(() -> ArrayStatistics.min(invalid));
            rejects(() -> ArrayStatistics.max(invalid));
            rejects(() -> ArrayStatistics.average(invalid));
            rejects(() -> ArrayStatistics.range(invalid));
        }
        System.out.println("PASS: 8 mảng hợp lệ và 8 ca từ chối mảng rỗng/null.");
    }

    private static void check(int[] numbers, int min, int max, double average, long range) {
        int[] original = numbers.clone();
        if (ArrayStatistics.min(numbers) != min || ArrayStatistics.max(numbers) != max
                || Double.compare(ArrayStatistics.average(numbers), average) != 0
                || ArrayStatistics.range(numbers) != range) {
            throw new AssertionError("Sai thống kê với " + Arrays.toString(numbers));
        }
        if (!Arrays.equals(numbers, original)) {
            throw new AssertionError("Đã thay đổi mảng đầu vào.");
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
        throw new AssertionError("Phải ném IllegalArgumentException với mảng rỗng/null.");
    }
}
