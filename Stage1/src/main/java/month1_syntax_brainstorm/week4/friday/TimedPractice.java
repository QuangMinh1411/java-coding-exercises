package month1_syntax_brainstorm.week4.friday;

import java.util.Arrays;

/**
 * Bài luyện tập có bấm giờ (Tuần 4 – Thứ Sáu):
 * <ol>
 *   <li>Tính tổng các số chẵn trong đoạn {@code 1..n}.</li>
 *   <li>Tìm chỉ số xuất hiện đầu tiên của phần tử lớn nhất trong mảng {@code int[]} (Chương 7, §7.2).</li>
 * </ol>
 */
public class TimedPractice {
    /**
     * Tính tổng các số nguyên chẵn trong đoạn {@code 1..n}.
     *
     * <p>Dùng kiểu {@code long} cho biến tích lũy và biến chạy để tránh tràn {@code int}
     * khi {@code n} lớn. Khi {@code n == 0} hoặc {@code n == 1}, không có số chẵn nào
     * trong {@code 1..n} nên trả về {@code 0}.</p>
     *
     * @param n cận trên không âm ({@code n >= 0})
     * @return tổng các số chẵn thuộc {@code [1, n]}
     * @throws IllegalArgumentException nếu {@code n < 0}
     */
    public static long sumEvenUpTo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n phải >= 0, nhận được: " + n);
        }

        long sum = 0L;
        for (long value = 2L; value <= n; value += 2L) {
            sum += value;
        }
        return sum;
    }

    /**
     * Tìm chỉ số xuất hiện đầu tiên của giá trị lớn nhất trong mảng {@code numbers}.
     *
     * <p>Khởi tạo {@code max = numbers[0]} và chỉ cập nhật khi {@code numbers[i] > max}
     * (so sánh ngặt {@code >}, không dùng {@code >=}) để giữ chỉ số đầu tiên khi có nhiều
     * phần tử cùng đạt cực đại, đồng thời xử lý đúng mảng toàn số âm và {@link Integer#MIN_VALUE}.
     * Không làm thay đổi mảng đầu vào.</p>
     *
     * @param numbers mảng số nguyên cần tìm (có thể rỗng)
     * @return chỉ số đầu tiên của phần tử lớn nhất, hoặc {@code -1} nếu mảng rỗng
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
            if (numbers[index] > maxValue) {
                maxValue = numbers[index];
                firstMaxIndex = index;
            }
        }
        return firstMaxIndex;
    }

    public static void main(String[] args) {
        for (int n : new int[]{0, 1, 9, 10}) {
            System.out.println("sumEvenUpTo(" + n + ") = " + sumEvenUpTo(n));
        }

        int[][] arrays = {
            {3, 9, 9},
            {},
            {-10, -2, -2, -5},
            {Integer.MIN_VALUE, Integer.MIN_VALUE},
            {7}
        };
        for (int[] numbers : arrays) {
            System.out.println("firstIndexOfMax(" + Arrays.toString(numbers) + ") = "
                + firstIndexOfMax(numbers));
        }
    }
}
