package month1_syntax_brainstorm.week4.monday;

import java.util.Arrays;
import java.util.OptionalInt;

/**
 * Tìm giá trị lớn thứ hai phân biệt trong mảng {@code int[]} bằng một lần duyệt (Chương 7, §7.2).
 *
 * <p>Dùng cờ boolean ({@code hasLargest}, {@code hasSecondLargest}) thay cho giá trị sentinel
 * để không trùng với bất kỳ số nguyên hợp lệ nào, kể cả {@code 0} hay {@link Integer#MIN_VALUE}.</p>
 */
public class SecondLargestDistinct {
    private static final String NOT_FOUND_MESSAGE = "không có";

    /**
     * Quét mảng một lần theo vòng lặp {@code foreach} và theo dõi hai giá trị phân biệt lớn nhất.
     * Không sắp xếp và không làm thay đổi mảng đầu vào.
     *
     * @param numbers mảng số nguyên cần quét (có thể rỗng)
     * @return {@link OptionalInt} chứa giá trị lớn thứ hai phân biệt,
     *         hoặc {@link OptionalInt#empty()} nếu mảng có ít hơn hai giá trị phân biệt
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static OptionalInt findSecondLargest(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }

        boolean hasLargest = false;
        boolean hasSecondLargest = false;
        int largest = 0;
        int secondLargest = 0;

        for (int value : numbers) {
            if (!hasLargest) {
                largest = value;
                hasLargest = true;
            } else if (value > largest) {
                secondLargest = largest;
                hasSecondLargest = true;
                largest = value;
            } else if (value < largest && (!hasSecondLargest || value > secondLargest)) {
                secondLargest = value;
                hasSecondLargest = true;
            }
        }

        return hasSecondLargest ? OptionalInt.of(secondLargest) : OptionalInt.empty();
    }

    /**
     * Trả về chuỗi kết quả dễ đọc: giá trị lớn thứ hai phân biệt hoặc {@code "không có"}.
     *
     * @param numbers mảng số nguyên cần kiểm tra
     * @return chuỗi biểu diễn kết quả
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static String formatResult(int[] numbers) {
        OptionalInt result = findSecondLargest(numbers);
        return result.isPresent() ? String.valueOf(result.getAsInt()) : NOT_FOUND_MESSAGE;
    }

    public static void main(String[] args) {
        int[][] examples = {
            {5, 5, 3},
            {-1, -2, -2},
            {7, 7},
            {},
            {Integer.MIN_VALUE},
            {Integer.MIN_VALUE, Integer.MIN_VALUE},
            {Integer.MIN_VALUE, 0},
            {0, Integer.MIN_VALUE},
            {Integer.MIN_VALUE, Integer.MAX_VALUE},
            {Integer.MIN_VALUE, -5, -1}
        };

        for (int[] numbers : examples) {
            System.out.println(Arrays.toString(numbers) + " -> " + formatResult(numbers));
        }
    }
}
