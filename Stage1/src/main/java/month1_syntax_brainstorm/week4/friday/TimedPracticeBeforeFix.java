package month1_syntax_brainstorm.week4.friday;

/**
 * Bản lỗi có chủ đích của "Tự kiểm tra vòng lặp và mảng" (Tuần 4 – Thứ Sáu).
 *
 * <p>Chứa hai lỗi kinh điển khi viết vòng lặp và duyệt mảng:</p>
 * <ol>
 *   <li>{@link #sumEvenUpTo(int)} dùng điều kiện biên {@code value < n} thay vì {@code value <= n},
 *       làm bỏ sót cận trên khi {@code n} là số chẵn.</li>
 *   <li>{@link #firstIndexOfMax(int[])} dùng {@code numbers[index] >= maxValue} thay vì {@code >},
 *       làm ghi đè sang chỉ số cuối cùng khi giá trị lớn nhất xuất hiện lặp lại.</li>
 * </ol>
 */
public class TimedPracticeBeforeFix {
    /**
     * Bản lỗi: dùng {@code value < n} nên bỏ sót số chẵn {@code n}.
     *
     * @param n cận trên không âm ({@code n >= 0})
     * @return tổng bị thiếu cận trên khi {@code n} chẵn
     * @throws IllegalArgumentException nếu {@code n < 0}
     */
    public static long sumEvenUpTo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n phải >= 0, nhận được: " + n);
        }

        long sum = 0L;
        for (long value = 2L; value < n; value += 2L) {
            sum += value;
        }
        return sum;
    }

    /**
     * Bản lỗi: dùng {@code >=} nên cập nhật sang chỉ số cuối của max thay vì chỉ số đầu.
     *
     * @param numbers mảng số nguyên cần tìm (có thể rỗng)
     * @return chỉ số cuối cùng của giá trị lớn nhất, hoặc {@code -1} nếu mảng rỗng
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static int firstIndexOfMax(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }
        if (numbers.length == 0) {
            return -1;
        }

        int maxValue = numbers[0];
        int firstMaxIndex = 0;
        for (int index = 1; index < numbers.length; index++) {
            if (numbers[index] >= maxValue) {
                maxValue = numbers[index];
                firstMaxIndex = index;
            }
        }
        return firstMaxIndex;
    }
}
