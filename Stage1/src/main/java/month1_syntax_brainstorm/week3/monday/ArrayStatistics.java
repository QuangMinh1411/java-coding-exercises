package month1_syntax_brainstorm.week3.monday;

import java.util.Arrays;

/** Tìm min, max, trung bình và khoảng biến thiên của mảng int[] (Chương 7, §7.2–7.3). */
public class ArrayStatistics {
    /**
     * @return phần tử nhỏ nhất, không thay đổi mảng đầu vào
     * @throws IllegalArgumentException nếu mảng null hoặc rỗng
     */
    public static int min(int[] numbers) {
        requireNonEmpty(numbers);
        // Khởi tạo từ phần tử đầu để xử lý đúng cả mảng toàn số âm hoặc toàn số dương.
        int result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < result) {
                result = numbers[i];
            }
        }
        return result;
    }

    /**
     * @return phần tử lớn nhất, không thay đổi mảng đầu vào
     * @throws IllegalArgumentException nếu mảng null hoặc rỗng
     */
    public static int max(int[] numbers) {
        requireNonEmpty(numbers);
        int result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > result) {
                result = numbers[i];
            }
        }
        return result;
    }

    /**
     * @return trung bình kiểu double; cộng bằng long để tránh tràn tổng int
     * @throws IllegalArgumentException nếu mảng null hoặc rỗng
     */
    public static double average(int[] numbers) {
        requireNonEmpty(numbers);
        long sum = 0L;
        for (int number : numbers) {
            sum += number;
        }
        // Ép kiểu trước khi chia để giữ phần thập phân.
        return (double) sum / numbers.length;
    }

    /**
     * @return khoảng biến thiên max - min; mảng một phần tử cho 0
     * @throws IllegalArgumentException nếu mảng null hoặc rỗng
     */
    public static long range(int[] numbers) {
        // Ép kiểu trước khi trừ để không tràn int, ví dụ MAX_VALUE - MIN_VALUE.
        return (long) max(numbers) - min(numbers);
    }

    private static void requireNonEmpty(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Mảng phải có ít nhất một phần tử.");
        }
    }

    public static void main(String[] args) {
        int[][] examples = {
            {2, 4, 6},
            {-3, -8, -1},
            {-5},
            {},
            {Integer.MAX_VALUE, Integer.MAX_VALUE},
            {Integer.MIN_VALUE, Integer.MAX_VALUE}
        };
        for (int[] numbers : examples) {
            try {
                System.out.println(Arrays.toString(numbers) + " -> min=" + min(numbers)
                    + ", max=" + max(numbers) + ", avg=" + average(numbers)
                    + ", range=" + range(numbers));
            } catch (IllegalArgumentException exception) {
                System.out.println(Arrays.toString(numbers) + " -> Lỗi: " + exception.getMessage());
            }
        }
    }
}
