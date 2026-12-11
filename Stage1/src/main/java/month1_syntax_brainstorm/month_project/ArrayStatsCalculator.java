package month1_syntax_brainstorm.month_project;

/**
 * Tiện ích thống kê mảng số nguyên {@code int[]}.
 *
 * <p>Thiết kế an toàn dữ liệu biên:
 * <ul>
 *   <li>Xử lý mảng rỗng ({@code length == 0}) không gây lỗi khi gọi {@link #analyze(int[])}.</li>
 *   <li>Hỗ trợ đầy đủ số âm và giá trị biên {@link Integer#MIN_VALUE} / {@link Integer#MAX_VALUE}.</li>
 *   <li>Dùng kiểu {@code long} cho tổng và biên độ ({@code max - min}) để tránh tràn {@code int}.</li>
 *   <li>Không bao giờ làm thay đổi mảng đầu vào.</li>
 * </ul>
 * </p>
 */
public final class ArrayStatsCalculator {

    /**
     * Kết quả thống kê tổng hợp của một mảng số nguyên.
     * Khi mảng rỗng, {@code min}, {@code max}, {@code average} và {@code range} là {@code null}.
     */
    public record ArrayStats(
        int count,
        long sum,
        Integer min,
        Integer max,
        Double average,
        Long range,
        int negativeCount,
        int zeroCount,
        int positiveCount,
        int evenCount,
        int oddCount
    ) {
        public boolean isEmpty() {
            return count == 0;
        }
    }

    private ArrayStatsCalculator() {
    }

    /**
     * Phân tích đầy đủ một mảng số nguyên, bao gồm cả trường hợp mảng rỗng.
     *
     * @param numbers mảng cần thống kê (không được {@code null})
     * @return đối tượng {@link ArrayStats} chứa toàn bộ chỉ số thống kê
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static ArrayStats analyze(int[] numbers) {
        requireNonNull(numbers);
        if (numbers.length == 0) {
            return new ArrayStats(0, 0L, null, null, null, null, 0, 0, 0, 0, 0);
        }

        long total = sum(numbers);
        int minValue = min(numbers);
        int maxValue = max(numbers);
        double avg = (double) total / numbers.length;
        long span = (long) maxValue - (long) minValue;

        int negatives = 0;
        int zeros = 0;
        int positives = 0;
        int evens = 0;
        int odds = 0;

        for (int value : numbers) {
            if (value < 0) {
                negatives++;
            } else if (value == 0) {
                zeros++;
            } else {
                positives++;
            }

            if (value % 2 == 0) {
                evens++;
            } else {
                odds++;
            }
        }

        return new ArrayStats(
            numbers.length,
            total,
            minValue,
            maxValue,
            avg,
            span,
            negatives,
            zeros,
            positives,
            evens,
            odds
        );
    }

    /**
     * Tính tổng các phần tử bằng kiểu {@code long} để tránh tràn {@code int}.
     * Mảng rỗng trả về {@code 0L}.
     */
    public static long sum(int[] numbers) {
        requireNonNull(numbers);
        long total = 0L;
        for (int value : numbers) {
            total += value;
        }
        return total;
    }

    /**
     * Tìm giá trị nhỏ nhất trong mảng không rỗng.
     * Khởi tạo từ {@code numbers[0]} nên hoạt động chính xác với mảng toàn số âm hoặc dương lớn.
     */
    public static int min(int[] numbers) {
        requireNonEmpty(numbers);
        int currentMin = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < currentMin) {
                currentMin = numbers[i];
            }
        }
        return currentMin;
    }

    /**
     * Tìm giá trị lớn nhất trong mảng không rỗng.
     * Khởi tạo từ {@code numbers[0]} nên không bị lỗi với mảng toàn số âm.
     */
    public static int max(int[] numbers) {
        requireNonEmpty(numbers);
        int currentMax = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > currentMax) {
                currentMax = numbers[i];
            }
        }
        return currentMax;
    }

    /**
     * Tính trung bình cộng (dạng {@code double}) của mảng không rỗng.
     */
    public static double average(int[] numbers) {
        requireNonEmpty(numbers);
        return (double) sum(numbers) / numbers.length;
    }

    /**
     * Tính biên độ {@code max - min} bằng {@code long} để tránh tràn {@code int}
     * (ví dụ {@code Integer.MAX_VALUE - Integer.MIN_VALUE = 4294967295}).
     */
    public static long range(int[] numbers) {
        requireNonEmpty(numbers);
        return (long) max(numbers) - (long) min(numbers);
    }

    private static void requireNonNull(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }
    }

    private static void requireNonEmpty(int[] numbers) {
        requireNonNull(numbers);
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Mảng rỗng: cần ít nhất 1 phần tử.");
        }
    }
}
