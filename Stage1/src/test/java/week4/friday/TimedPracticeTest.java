package week4.friday;

import month1_syntax_brainstorm.week4.friday.TimedPractice;
import month1_syntax_brainstorm.week4.friday.TimedPracticeBeforeFix;

import java.util.Arrays;
import java.util.function.IntToLongFunction;
import java.util.function.ToIntFunction;

/**
 * Regression test chạy chung cho bản lỗi ({@code --before} trên {@link TimedPracticeBeforeFix})
 * và bản đã sửa ({@link TimedPractice}).
 */
public class TimedPracticeTest {
    public static void main(String[] args) {
        boolean beforeMode = args.length > 0 && "--before".equals(args[0]);
        IntToLongFunction sumEven = beforeMode
            ? TimedPracticeBeforeFix::sumEvenUpTo
            : TimedPractice::sumEvenUpTo;
        ToIntFunction<int[]> firstMax = beforeMode
            ? TimedPracticeBeforeFix::firstIndexOfMax
            : TimedPractice::firstIndexOfMax;

        int failures = 0;

        // Bài 1: Tổng các số chẵn trong 1..n (gồm ca bắt buộc n=10 -> 30, n=0 -> 0)
        failures += checkSumEven(sumEven, 10, 30L);
        failures += checkSumEven(sumEven, 0, 0L);
        failures += checkSumEven(sumEven, 1, 0L);
        failures += checkSumEven(sumEven, 2, 2L);
        failures += checkSumEven(sumEven, 9, 20L);
        failures += checkSumEven(sumEven, 100, 2_550L);
        failures += checkSumEven(sumEven, 1_000_000, 250_000_500_000L);

        // Bài 2: Chỉ số đầu tiên của max (gồm ca bắt buộc [3,9,9] -> 1, [] -> -1)
        failures += checkFirstMax(firstMax, new int[]{3, 9, 9}, 1);
        failures += checkFirstMax(firstMax, new int[]{}, -1);
        failures += checkFirstMax(firstMax, new int[]{9, 9, 9}, 0);
        failures += checkFirstMax(firstMax, new int[]{1, 2, 5}, 2);
        failures += checkFirstMax(firstMax, new int[]{42}, 0);
        failures += checkFirstMax(firstMax, new int[]{-10, -2, -2, -5}, 1);
        failures += checkFirstMax(firstMax, new int[]{Integer.MIN_VALUE}, 0);
        failures += checkFirstMax(firstMax, new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}, 0);
        failures += checkFirstMax(firstMax,
            new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, 1);

        // Từ chối đầu vào không hợp lệ
        rejects(() -> sumEven.applyAsLong(-1));
        rejects(() -> sumEven.applyAsLong(Integer.MIN_VALUE));
        rejects(() -> firstMax.applyAsInt(null));

        if (failures > 0) {
            throw new AssertionError(failures + "/16 ca regression test thất bại.");
        }

        System.out.println("PASS: 7 ca sumEvenUpTo, 9 ca firstIndexOfMax và 3 ca từ chối đầu vào không hợp lệ.");
    }

    private static int checkSumEven(IntToLongFunction sumEven, int n, long expected) {
        long actual = sumEven.applyAsLong(n);
        if (actual != expected) {
            System.out.println("FAIL: sumEvenUpTo(" + n + "), expected=" + expected + ", actual=" + actual);
            return 1;
        }
        System.out.println("PASS: sumEvenUpTo(" + n + ") -> " + actual);
        return 0;
    }

    private static int checkFirstMax(ToIntFunction<int[]> firstMax, int[] numbers, int expectedIndex) {
        int[] original = numbers.clone();
        int actualIndex = firstMax.applyAsInt(numbers);
        if (!Arrays.equals(numbers, original)) {
            throw new AssertionError("firstIndexOfMax đã làm thay đổi mảng đầu vào.");
        }
        if (actualIndex != expectedIndex) {
            System.out.println("FAIL: firstIndexOfMax(" + Arrays.toString(original)
                + "), expected=" + expectedIndex + ", actual=" + actualIndex);
            return 1;
        }
        System.out.println("PASS: firstIndexOfMax(" + Arrays.toString(original) + ") -> " + actualIndex);
        return 0;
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
        throw new AssertionError("Phải ném IllegalArgumentException cho đầu vào không hợp lệ.");
    }
}
