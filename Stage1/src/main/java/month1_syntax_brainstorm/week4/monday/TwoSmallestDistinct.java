package month1_syntax_brainstorm.week4.monday;

import java.util.Arrays;
import java.util.Optional;

/**
 * Tìm hai giá trị nhỏ nhất phân biệt trong mảng {@code int[]} bằng một lần duyệt (Chương 7, §7.2).
 *
 * <p>Dùng cờ boolean ({@code hasSmallest}, {@code hasSecondSmallest}) thay cho giá trị sentinel
 * để không trùng với bất kỳ số nguyên hợp lệ nào, kể cả {@code 0}, {@link Integer#MIN_VALUE}
 * hay {@link Integer#MAX_VALUE}.</p>
 */
public class TwoSmallestDistinct {
    private static final String NOT_FOUND_MESSAGE = "không có";

    /** Cặp hai giá trị nhỏ nhất phân biệt với {@code smallest < secondSmallest}. */
    public record DistinctPair(int smallest, int secondSmallest) {}

    /**
     * Quét mảng một lần theo vòng lặp {@code foreach} và theo dõi hai giá trị phân biệt nhỏ nhất.
     * Không sắp xếp và không làm thay đổi mảng đầu vào.
     *
     * @param numbers mảng số nguyên cần quét (có thể rỗng)
     * @return {@link Optional} chứa cặp {@code (smallest, secondSmallest)},
     *         hoặc {@link Optional#empty()} nếu mảng có ít hơn hai giá trị phân biệt
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static Optional<DistinctPair> findTwoSmallest(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }

        boolean hasSmallest = false;
        boolean hasSecondSmallest = false;
        int smallest = 0;
        int secondSmallest = 0;

        for (int value : numbers) {
            if (!hasSmallest) {
                smallest = value;
                hasSmallest = true;
            } else if (value < smallest) {
                secondSmallest = smallest;
                hasSecondSmallest = true;
                smallest = value;
            } else if (value > smallest && (!hasSecondSmallest || value < secondSmallest)) {
                secondSmallest = value;
                hasSecondSmallest = true;
            }
        }

        return hasSecondSmallest
            ? Optional.of(new DistinctPair(smallest, secondSmallest))
            : Optional.empty();
    }

    /**
     * Trả về chuỗi kết quả dễ đọc: hai số nhỏ nhất phân biệt hoặc {@code "không có"}.
     *
     * @param numbers mảng số nguyên cần kiểm tra
     * @return chuỗi biểu diễn kết quả dạng {@code "a, b"} hoặc {@code "không có"}
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static String formatResult(int[] numbers) {
        return findTwoSmallest(numbers)
            .map(pair -> pair.smallest() + ", " + pair.secondSmallest())
            .orElse(NOT_FOUND_MESSAGE);
    }

    public static void main(String[] args) {
        int[][] examples = {
            {2, 2},
            {-3, -1, 0},
            {0, -1, -3},
            {},
            {7},
            {Integer.MAX_VALUE},
            {Integer.MAX_VALUE, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, 0},
            {0, Integer.MAX_VALUE},
            {Integer.MIN_VALUE, Integer.MAX_VALUE}
        };

        for (int[] numbers : examples) {
            System.out.println(Arrays.toString(numbers) + " -> " + formatResult(numbers));
        }
    }
}
