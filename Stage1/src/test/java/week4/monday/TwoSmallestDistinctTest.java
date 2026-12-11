package week4.monday;

import java.util.Arrays;
import java.util.Optional;

import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct.DistinctPair;

/** Chạy main để kiểm tra tìm hai giá trị nhỏ nhất phân biệt, kể cả biên {@link Integer#MAX_VALUE}. */
public class TwoSmallestDistinctTest {
    public static void main(String[] args) {
        // Các ca bắt buộc theo yêu cầu đề bài
        expectEmpty(new int[]{2, 2});
        expectPresent(new int[]{-3, -1, 0}, -3, -1);

        // Các ca rỗng, một phần tử và đảo thứ tự
        expectEmpty(new int[]{});
        expectEmpty(new int[]{7});
        expectPresent(new int[]{0, -1, -3}, -3, -1);
        expectPresent(new int[]{-1, 0, -3}, -3, -1);

        // Các ca kiểm tra biên Integer.MAX_VALUE và Integer.MIN_VALUE (không bị nhầm với sentinel)
        expectEmpty(new int[]{Integer.MAX_VALUE});
        expectEmpty(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE});
        expectEmpty(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE});
        expectPresent(new int[]{Integer.MAX_VALUE, 0}, 0, Integer.MAX_VALUE);
        expectPresent(new int[]{0, Integer.MAX_VALUE}, 0, Integer.MAX_VALUE);
        expectPresent(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MIN_VALUE, Integer.MAX_VALUE);
        expectPresent(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}, Integer.MIN_VALUE, Integer.MAX_VALUE);
        expectPresent(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE},
            Integer.MIN_VALUE, Integer.MAX_VALUE);
        expectPresent(new int[]{Integer.MAX_VALUE, 5, 1}, 1, 5);

        // Các ca trùng lặp và số 0
        expectPresent(new int[]{5, 5, 3}, 3, 5);
        expectPresent(new int[]{3, 3, 5}, 3, 5);
        expectPresent(new int[]{0, 0, 1}, 0, 1);
        expectPresent(new int[]{1, 0, 0}, 0, 1);
        expectPresent(new int[]{-2, -2, -1}, -2, -1);

        // Từ chối mảng null
        rejectsNull(() -> TwoSmallestDistinct.findTwoSmallest(null));
        rejectsNull(() -> TwoSmallestDistinct.formatResult(null));

        System.out.println("PASS: 20 ca kiểm thử mảng hợp lệ (gồm MAX_VALUE/MIN_VALUE) và 2 ca từ chối null.");
    }

    private static void expectPresent(int[] numbers, int expectedSmallest, int expectedSecond) {
        int[] original = numbers.clone();
        Optional<DistinctPair> actual = TwoSmallestDistinct.findTwoSmallest(numbers);
        DistinctPair expected = new DistinctPair(expectedSmallest, expectedSecond);
        if (actual.isEmpty() || !actual.get().equals(expected)) {
            throw new AssertionError("Sai kết quả với " + Arrays.toString(numbers)
                + ": mong đợi " + expected + ", nhận được " + actual);
        }
        String expectedFormatted = expectedSmallest + ", " + expectedSecond;
        String actualFormatted = TwoSmallestDistinct.formatResult(numbers);
        if (!expectedFormatted.equals(actualFormatted)) {
            throw new AssertionError("Sai chuỗi định dạng với " + Arrays.toString(numbers)
                + ": mong đợi \"" + expectedFormatted + "\", nhận được \"" + actualFormatted + "\"");
        }
        if (!Arrays.equals(numbers, original)) {
            throw new AssertionError("Đã thay đổi mảng đầu vào.");
        }
    }

    private static void expectEmpty(int[] numbers) {
        int[] original = numbers.clone();
        Optional<DistinctPair> actual = TwoSmallestDistinct.findTwoSmallest(numbers);
        if (actual.isPresent()) {
            throw new AssertionError("Mong đợi không có với " + Arrays.toString(numbers)
                + ", nhưng nhận được " + actual.get());
        }
        String formatted = TwoSmallestDistinct.formatResult(numbers);
        if (!"không có".equals(formatted)) {
            throw new AssertionError("Mong đợi \"không có\" với " + Arrays.toString(numbers)
                + ", nhưng nhận được \"" + formatted + "\"");
        }
        if (!Arrays.equals(numbers, original)) {
            throw new AssertionError("Đã thay đổi mảng đầu vào.");
        }
    }

    private static void rejectsNull(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            if (exception.getMessage() == null || exception.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException với mảng null.");
    }
}
