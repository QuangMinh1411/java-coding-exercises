package month1_syntax_brainstorm.week4.a1;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;
import month1_syntax_brainstorm.week4.monday.SecondLargestDistinct;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct.DistinctPair;
import month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator;

/**
 * A1 tuần 4 – Module nền tảng: ghép hai bài nền tảng
 * (<b>Số lớn thứ hai phân biệt</b> – {@link SecondLargestDistinct} và
 * <b>Xoay phải mảng {@code k} bước dùng mảng phụ</b> – {@link ArrayRightRotator#rotateRight(int[], int)})
 * cùng hai bài mở rộng tương ứng
 * (<b>Hai số nhỏ nhất phân biệt</b> – {@link TwoSmallestDistinct} và
 * <b>Xoay phải mảng {@code k} bước tại chỗ bằng đảo 3 lần</b> – {@link ArrayRightRotator#rotateRightInPlace(int[], int)}).
 *
 * <p>Mọi phương thức hợp đồng thuần túy trong lớp này đều không đọc/ghi console và có quy ước rõ
 * về miền đầu vào, ngoại lệ {@link IllegalArgumentException} và tác dụng phụ lên mảng.</p>
 */
public class FoundationModule {
    /**
     * Tìm số lớn thứ hai phân biệt trong {@code numbers} bằng một lần duyệt O(n), không sentinel.
     *
     * <p>Hợp đồng: không đọc/ghi console, không làm thay đổi mảng đầu vào;
     * trả {@link OptionalInt#empty()} nếu mảng có ít hơn 2 giá trị phân biệt;
     * ném {@link IllegalArgumentException} nếu {@code numbers} là {@code null}.</p>
     *
     * @param numbers mảng số nguyên đầu vào (có thể rỗng)
     * @return {@link OptionalInt} chứa giá trị lớn thứ hai phân biệt nếu tồn tại
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static OptionalInt findSecondLargestDistinct(int[] numbers) {
        return SecondLargestDistinct.findSecondLargest(numbers);
    }

    /**
     * Định dạng kết quả tìm số lớn thứ hai phân biệt của {@code numbers}.
     *
     * <p>Hợp đồng: không làm thay đổi mảng đầu vào; ném {@link IllegalArgumentException}
     * nếu {@code numbers} là {@code null}.</p>
     *
     * @param numbers mảng số nguyên đầu vào (có thể rỗng)
     * @return chuỗi dạng {@code "[...] -> <giá trị|không có>"}
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static String formatSecondLargestDistinct(int[] numbers) {
        String result = SecondLargestDistinct.formatResult(numbers);
        return Arrays.toString(numbers) + " -> " + result;
    }

    /**
     * Mở rộng 1: tìm cặp hai số nhỏ nhất phân biệt {@code (smallest < secondSmallest)}
     * trong {@code numbers} bằng một lần duyệt O(n), không sentinel.
     *
     * <p>Hợp đồng: không đọc/ghi console, không làm thay đổi mảng đầu vào;
     * trả {@link Optional#empty()} nếu mảng có ít hơn 2 giá trị phân biệt;
     * ném {@link IllegalArgumentException} nếu {@code numbers} là {@code null}.</p>
     *
     * @param numbers mảng số nguyên đầu vào (có thể rỗng)
     * @return {@link Optional} chứa {@link DistinctPair} nếu tồn tại
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static Optional<DistinctPair> findTwoSmallestDistinct(int[] numbers) {
        return TwoSmallestDistinct.findTwoSmallest(numbers);
    }

    /**
     * Định dạng kết quả tìm hai số nhỏ nhất phân biệt của {@code numbers}.
     *
     * <p>Hợp đồng: không làm thay đổi mảng đầu vào; ném {@link IllegalArgumentException}
     * nếu {@code numbers} là {@code null}.</p>
     *
     * @param numbers mảng số nguyên đầu vào (có thể rỗng)
     * @return chuỗi dạng {@code "[...] -> <a, b|không có>"}
     * @throws IllegalArgumentException nếu {@code numbers} là {@code null}
     */
    public static String formatTwoSmallestDistinct(int[] numbers) {
        String result = TwoSmallestDistinct.formatResult(numbers);
        return Arrays.toString(numbers) + " -> " + result;
    }

    /**
     * Xoay phải mảng {@code numbers} đi {@code k} bước bằng mảng phụ (O(n) thời gian, O(n) bộ nhớ phụ).
     *
     * <p>Hợp đồng: trả về mảng mới độc lập và giữ nguyên mảng đầu vào;
     * chấp nhận mảng rỗng; ném {@link IllegalArgumentException} nếu {@code numbers == null}
     * hoặc {@code k < 0}.</p>
     *
     * @param numbers mảng số nguyên cần xoay (có thể rỗng)
     * @param k số bước xoay phải ({@code k >= 0})
     * @return mảng mới đã xoay phải {@code k} bước
     * @throws IllegalArgumentException nếu {@code numbers == null} hoặc {@code k < 0}
     */
    public static int[] rotateRightCopy(int[] numbers, int k) {
        return ArrayRightRotator.rotateRight(numbers, k);
    }

    /**
     * Mở rộng 2: xoay phải mảng {@code numbers} trực tiếp tại chỗ đi {@code k} bước
     * bằng kỹ thuật đảo 3 lần (O(n) thời gian, O(1) bộ nhớ phụ).
     *
     * <p>Hợp đồng: làm thay đổi trực tiếp mảng {@code numbers} truyền vào;
     * chấp nhận mảng rỗng; ném {@link IllegalArgumentException} nếu {@code numbers == null}
     * hoặc {@code k < 0}.</p>
     *
     * @param numbers mảng số nguyên cần xoay tại chỗ (có thể rỗng)
     * @param k số bước xoay phải ({@code k >= 0})
     * @throws IllegalArgumentException nếu {@code numbers == null} hoặc {@code k < 0}
     */
    public static void rotateRightInPlace(int[] numbers, int k) {
        ArrayRightRotator.rotateRightInPlace(numbers, k);
    }

    /**
     * Đối chiếu kết quả xoay phải {@code k} bước giữa bản mảng phụ và bản mở rộng đảo 3 lần tại chỗ.
     *
     * <p>Hợp đồng: không làm thay đổi mảng {@code numbers} gốc (sao chép trước khi gọi bản tại chỗ);
     * ném {@link IllegalArgumentException} nếu {@code numbers == null} hoặc {@code k < 0}.</p>
     *
     * @param numbers mảng số nguyên đầu vào (có thể rỗng)
     * @param k số bước xoay phải ({@code k >= 0})
     * @return chuỗi đối chiếu kết quả của hai cài đặt
     * @throws IllegalArgumentException nếu {@code numbers == null} hoặc {@code k < 0}
     */
    public static String formatRightRotation(int[] numbers, int k) {
        int[] rotatedCopy = rotateRightCopy(numbers, k);
        int[] inPlaceClone = numbers.clone();
        rotateRightInPlace(inPlaceClone, k);
        return Arrays.toString(numbers) + ", k=" + k
            + " -> mảng phụ: " + Arrays.toString(rotatedCopy)
            + " | đảo 3 lần: " + Arrays.toString(inPlaceClone);
    }

    /**
     * Ghép hai bài nền tảng và mở rộng 1 trên cùng một mảng: xoay phải {@code k} bước
     * bằng mảng phụ rồi tìm số lớn thứ hai phân biệt và hai số nhỏ nhất phân biệt trên mảng sau xoay.
     *
     * <p>Hợp đồng: không làm thay đổi mảng {@code numbers} gốc; phép xoay bảo toàn tập phần tử
     * nên cực trị phân biệt trước và sau khi xoay luôn khớp nhau; ném {@link IllegalArgumentException}
     * nếu {@code numbers == null} hoặc {@code k < 0}.</p>
     *
     * @param numbers mảng số nguyên đầu vào (có thể rỗng)
     * @param k số bước xoay phải ({@code k >= 0})
     * @return chuỗi tóm tắt mảng sau xoay và các giá trị phân biệt
     * @throws IllegalArgumentException nếu {@code numbers == null} hoặc {@code k < 0}
     */
    public static String formatRotateAndAnalyze(int[] numbers, int k) {
        int[] rotated = rotateRightCopy(numbers, k);
        String secondLargest = SecondLargestDistinct.formatResult(rotated);
        String twoSmallest = TwoSmallestDistinct.formatResult(rotated);
        return Arrays.toString(numbers) + " (k=" + k + ") -> xoay=" + Arrays.toString(rotated)
            + ", lớn thứ hai=" + secondLargest
            + ", hai nhỏ nhất=" + twoSmallest;
    }

    /** Chạy demo bài nền tảng 1 (SecondLargestDistinct) với dữ liệu cố định. */
    public static void runSecondLargestDemo(PrintStream out) {
        int[][] samples = {
            {5, 5, 3},
            {-1, -2, -2},
            {7, 7},
            {},
            {Integer.MIN_VALUE, 0},
            {Integer.MIN_VALUE, Integer.MAX_VALUE}
        };
        for (int[] sample : samples) {
            out.println(formatSecondLargestDistinct(sample));
        }
    }

    /** Chạy demo bài nền tảng 2 (ArrayRightRotator.rotateRight) với dữ liệu cố định. */
    public static void runRotateRightCopyDemo(PrintStream out) {
        int[] base = {1, 2, 3, 4, 5};
        for (int k : new int[]{0, 2, 5, 7}) {
            out.println(Arrays.toString(base) + ", k=" + k
                + " -> " + Arrays.toString(rotateRightCopy(base, k)));
        }
        out.println("[], k=8 -> " + Arrays.toString(rotateRightCopy(new int[0], 8)));
        try {
            rotateRightCopy(base, -1);
        } catch (IllegalArgumentException exception) {
            out.println("[1, 2, 3, 4, 5], k=-1 -> Từ chối: " + exception.getMessage());
        }
    }

    /** Chạy demo mở rộng 1 (TwoSmallestDistinct) với dữ liệu cố định. */
    public static void runTwoSmallestExtensionDemo(PrintStream out) {
        int[][] samples = {
            {2, 2},
            {-3, -1, 0},
            {0, -1, -3},
            {},
            {7},
            {Integer.MAX_VALUE, 0},
            {Integer.MIN_VALUE, Integer.MAX_VALUE}
        };
        for (int[] sample : samples) {
            out.println(formatTwoSmallestDistinct(sample));
        }
    }

    /** Chạy demo mở rộng 2 (ArrayRightRotator.rotateRightInPlace – đảo 3 lần) với dữ liệu cố định. */
    public static void runRotateInPlaceExtensionDemo(PrintStream out) {
        int[] base = {1, 2, 3, 4, 5};
        for (int k : new int[]{0, 2, 5, 7}) {
            out.println(formatRightRotation(base, k));
        }
        out.println(formatRightRotation(new int[0], 8));
        out.println("Tích hợp xoay + phân tích: " + formatRotateAndAnalyze(new int[]{5, 5, 3, -1, -2}, 2));
    }

    /** In lần lượt hai bài gốc và hai bài mở rộng với dữ liệu cố định, không đọc bàn phím. */
    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        out.println("=== A1.1: Số lớn thứ hai phân biệt (SecondLargestDistinct) ===");
        runSecondLargestDemo(out);
        out.println("=== A1.2: Xoay phải mảng k bước – mảng phụ (ArrayRightRotator.rotateRight) ===");
        runRotateRightCopyDemo(out);
        out.println("=== Mở rộng 1: Hai số nhỏ nhất phân biệt (TwoSmallestDistinct) ===");
        runTwoSmallestExtensionDemo(out);
        out.println("=== Mở rộng 2: Xoay phải mảng tại chỗ – đảo 3 lần O(1) (ArrayRightRotator.rotateRightInPlace) ===");
        runRotateInPlaceExtensionDemo(out);
    }
}
