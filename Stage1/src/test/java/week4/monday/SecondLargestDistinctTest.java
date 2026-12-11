package week4.monday;

import month1_syntax_brainstorm.week4.monday.SecondLargestDistinct;

import java.util.Arrays;
import java.util.OptionalInt;

/** Chạy main để kiểm tra tìm giá trị lớn thứ hai phân biệt, kể cả biên {@link Integer#MIN_VALUE}. */
public class SecondLargestDistinctTest {
    public static void main(String[] args) {
        // Các ca bắt buộc theo yêu cầu đề bài
        expectPresent(new int[]{5, 5, 3}, 3);
        expectPresent(new int[]{-1, -2, -2}, -2);
        expectEmpty(new int[]{7, 7});
        expectEmpty(new int[]{});

        // Các ca kiểm tra Integer.MIN_VALUE (không bị nhầm với sentinel)
        expectEmpty(new int[]{Integer.MIN_VALUE});
        expectEmpty(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE});
        expectPresent(new int[]{Integer.MIN_VALUE, 0}, Integer.MIN_VALUE);
        expectPresent(new int[]{0, Integer.MIN_VALUE}, Integer.MIN_VALUE);
        expectPresent(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MIN_VALUE);
        expectPresent(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}, Integer.MIN_VALUE);
        expectPresent(new int[]{Integer.MIN_VALUE, -1, Integer.MIN_VALUE}, Integer.MIN_VALUE);
        expectPresent(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}, Integer.MIN_VALUE);
        expectPresent(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MIN_VALUE);
        expectPresent(new int[]{Integer.MIN_VALUE, -5, -1}, -5);

        // Các ca kiểm tra giá trị 0, mảng 1 phần tử và thứ tự tăng/giảm/trùng lặp
        expectEmpty(new int[]{42});
        expectPresent(new int[]{0, 0, -1}, -1);
        expectPresent(new int[]{-1, 0, 0}, -1);
        expectPresent(new int[]{-5, 0}, -5);
        expectPresent(new int[]{1, 2, 3}, 2);
        expectPresent(new int[]{3, 2, 1}, 2);
        expectPresent(new int[]{5, 3, 5}, 3);
        expectPresent(new int[]{3, 5, 5}, 3);

        // Từ chối mảng null
        rejectsNull(() -> SecondLargestDistinct.findSecondLargest(null));
        rejectsNull(() -> SecondLargestDistinct.formatResult(null));

        System.out.println("PASS: 22 ca kiểm thử mảng hợp lệ (gồm MIN_VALUE) và 2 ca từ chối null.");
    }

    private static void expectPresent(int[] numbers, int expected) {
        int[] original = numbers.clone();
        OptionalInt actual = SecondLargestDistinct.findSecondLargest(numbers);
        if (actual.isEmpty() || actual.getAsInt() != expected) {
            throw new AssertionError("Sai kết quả với " + Arrays.toString(numbers)
                + ": mong đợi " + expected + ", nhận được " + actual);
        }
        String formatted = SecondLargestDistinct.formatResult(numbers);
        if (!String.valueOf(expected).equals(formatted)) {
            throw new AssertionError("Sai chuỗi định dạng với " + Arrays.toString(numbers)
                + ": mong đợi " + expected + ", nhận được " + formatted);
        }
        if (!Arrays.equals(numbers, original)) {
            throw new AssertionError("Đã thay đổi mảng đầu vào.");
        }
    }

    private static void expectEmpty(int[] numbers) {
        int[] original = numbers.clone();
        OptionalInt actual = SecondLargestDistinct.findSecondLargest(numbers);
        if (actual.isPresent()) {
            throw new AssertionError("Mong đợi không có với " + Arrays.toString(numbers)
                + ", nhưng nhận được " + actual.getAsInt());
        }
        String formatted = SecondLargestDistinct.formatResult(numbers);
        if (!"không có".equals(formatted)) {
            throw new AssertionError("Mong đợi \"không có\" với " + Arrays.toString(numbers)
                + ", nhưng nhận được " + formatted);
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
