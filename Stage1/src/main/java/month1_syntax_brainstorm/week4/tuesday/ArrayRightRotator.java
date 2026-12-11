package month1_syntax_brainstorm.week4.tuesday;

import java.util.Arrays;

/**
 * Xoay phải mảng {@code int[]} đi {@code k} vị trí với {@code k >= 0} (Chương 7, §7.2 & §7.5–7.7).
 *
 * <p>Cung cấp hai cài đặt cho cùng kết quả:</p>
 * <ul>
 *   <li>Bản bắt buộc dùng mảng phụ ({@link #rotateRight(int[], int)}): giữ nguyên mảng gốc,
 *       O(n) thời gian và O(n) bộ nhớ phụ.</li>
 *   <li>Bản mở rộng đảo 3 lần tại chỗ ({@link #rotateRightInPlace(int[], int)}): xoay trực tiếp
 *       trên mảng đầu vào, O(n) thời gian và O(1) bộ nhớ phụ.</li>
 * </ul>
 */
public class ArrayRightRotator {
    /**
     * Xoay phải mảng đi {@code k} bước bằng mảng phụ, không thay đổi mảng đầu vào.
     *
     * @param numbers mảng cần xoay (có thể rỗng)
     * @param k số bước xoay phải, bắt buộc {@code k >= 0}
     * @return mảng mới đã xoay phải {@code k} vị trí
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null} hoặc {@code k < 0}
     */
    public static int[] rotateRight(int[] numbers, int k) {
        validateInput(numbers, k);

        int length = numbers.length;
        if (length == 0) {
            return new int[0];
        }

        int shift = k % length;
        int[] result = new int[length];

        // Đưa shift phần tử cuối lên đầu mảng kết quả.
        for (int i = 0; i < shift; i++) {
            result[i] = numbers[length - shift + i];
        }
        // Đưa length - shift phần tử đầu sang phần còn lại.
        for (int i = 0; i < length - shift; i++) {
            result[shift + i] = numbers[i];
        }

        return result;
    }

    /**
     * Mở rộng: xoay phải mảng tại chỗ đi {@code k} bước bằng kỹ thuật đảo 3 lần.
     *
     * <p>Với mảng không rỗng và {@code shift = k % length}:</p>
     * <ol>
     *   <li>Đảo toàn bộ mảng {@code [0 .. length - 1]}.</li>
     *   <li>Đảo {@code shift} phần tử đầu {@code [0 .. shift - 1]}.</li>
     *   <li>Đảo {@code length - shift} phần tử còn lại {@code [shift .. length - 1]}.</li>
     * </ol>
     *
     * @param numbers mảng cần xoay trực tiếp tại chỗ (có thể rỗng)
     * @param k số bước xoay phải, bắt buộc {@code k >= 0}
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null} hoặc {@code k < 0}
     */
    public static void rotateRightInPlace(int[] numbers, int k) {
        validateInput(numbers, k);

        int length = numbers.length;
        if (length <= 1) {
            return;
        }

        int shift = k % length;
        if (shift == 0) {
            return;
        }

        reverseRange(numbers, 0, length - 1);
        reverseRange(numbers, 0, shift - 1);
        reverseRange(numbers, shift, length - 1);
    }

    private static void reverseRange(int[] numbers, int left, int right) {
        while (left < right) {
            int temporary = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temporary;
            left++;
            right--;
        }
    }

    private static void validateInput(int[] numbers, int k) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }
        if (k < 0) {
            throw new IllegalArgumentException("Số bước xoay k phải >= 0, nhận được: " + k);
        }
    }

    public static void main(String[] args) {
        int[] base = {1, 2, 3, 4, 5};
        for (int k : new int[]{0, 2, 5, 7}) {
            int[] rotatedCopy = rotateRight(base, k);
            int[] rotatedInPlace = base.clone();
            rotateRightInPlace(rotatedInPlace, k);
            System.out.println(Arrays.toString(base) + ", k=" + k
                + " -> mảng phụ: " + Arrays.toString(rotatedCopy)
                + " | đảo 3 lần: " + Arrays.toString(rotatedInPlace));
        }

        int[] empty = {};
        int[] emptyCopy = rotateRight(empty, 8);
        rotateRightInPlace(empty, 8);
        System.out.println("[], k=8 -> mảng phụ: " + Arrays.toString(emptyCopy)
            + " | đảo 3 lần: " + Arrays.toString(empty));

        try {
            rotateRight(base, -1);
        } catch (IllegalArgumentException exception) {
            System.out.println("k=-1 -> Từ chối: " + exception.getMessage());
        }
    }
}
