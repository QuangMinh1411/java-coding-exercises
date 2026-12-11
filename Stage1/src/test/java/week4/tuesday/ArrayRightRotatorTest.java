package week4.tuesday;

import month1_syntax_brainstorm.week4.tuesday.ArrayRightRotator;

import java.util.Arrays;

/** Chạy main để kiểm tra xoay phải mảng bằng cả bản mảng phụ và bản đảo 3 lần tại chỗ. */
public class ArrayRightRotatorTest {
    public static void main(String[] args) {
        // Các ca bắt buộc theo yêu cầu đề bài
        check(new int[]{1, 2, 3, 4, 5}, 2, new int[]{4, 5, 1, 2, 3});
        check(new int[]{1, 2, 3, 4, 5}, 0, new int[]{1, 2, 3, 4, 5});
        check(new int[]{1, 2, 3, 4, 5}, 5, new int[]{1, 2, 3, 4, 5});
        check(new int[]{}, 8, new int[]{});

        // Các ca bổ sung: k > length, k = 1, k = length - 1, k = Integer.MAX_VALUE, mảng 1 phần tử
        check(new int[]{1, 2, 3, 4, 5}, 1, new int[]{5, 1, 2, 3, 4});
        check(new int[]{1, 2, 3, 4, 5}, 4, new int[]{2, 3, 4, 5, 1});
        check(new int[]{1, 2, 3, 4, 5}, 7, new int[]{4, 5, 1, 2, 3});
        check(new int[]{1, 2, 3, 4, 5}, 10, new int[]{1, 2, 3, 4, 5});
        check(new int[]{1, 2, 3, 4, 5}, Integer.MAX_VALUE, new int[]{4, 5, 1, 2, 3});
        check(new int[]{}, 0, new int[]{});
        check(new int[]{42}, 0, new int[]{42});
        check(new int[]{42}, 9, new int[]{42});
        check(new int[]{10, 20}, 1, new int[]{20, 10});
        check(new int[]{10, 20}, 2, new int[]{10, 20});

        // Kiểm tra bản mảng phụ trả về mảng mới độc lập với mảng gốc (kể cả khi k = 0)
        int[] source = {1, 2, 3};
        int[] copied = ArrayRightRotator.rotateRight(source, 0);
        if (copied == source) {
            throw new AssertionError("Bản mảng phụ phải trả về mảng mới độc lập.");
        }

        // Từ chối k âm và mảng null ở cả hai cài đặt
        for (int negativeK : new int[]{-1, -5, Integer.MIN_VALUE}) {
            rejects(() -> ArrayRightRotator.rotateRight(new int[]{1, 2, 3}, negativeK));
            rejects(() -> ArrayRightRotator.rotateRightInPlace(new int[]{1, 2, 3}, negativeK));
            rejects(() -> ArrayRightRotator.rotateRight(new int[]{}, negativeK));
            rejects(() -> ArrayRightRotator.rotateRightInPlace(new int[]{}, negativeK));
        }
        rejects(() -> ArrayRightRotator.rotateRight(null, 0));
        rejects(() -> ArrayRightRotator.rotateRightInPlace(null, 0));
        rejects(() -> ArrayRightRotator.rotateRight(null, -1));
        rejects(() -> ArrayRightRotator.rotateRightInPlace(null, -1));

        System.out.println("PASS: 14 ca xoay hợp lệ (cả mảng phụ & đảo 3 lần) và 16 ca từ chối k âm/null.");
    }

    private static void check(int[] input, int k, int[] expected) {
        int[] original = input.clone();

        int[] actualCopy = ArrayRightRotator.rotateRight(input, k);
        if (!Arrays.equals(actualCopy, expected)) {
            throw new AssertionError("Bản mảng phụ sai với " + Arrays.toString(original)
                + ", k=" + k + ": mong đợi " + Arrays.toString(expected)
                + ", nhận được " + Arrays.toString(actualCopy));
        }
        if (!Arrays.equals(input, original)) {
            throw new AssertionError("Bản mảng phụ đã làm thay đổi mảng đầu vào.");
        }

        int[] inPlaceTarget = original.clone();
        ArrayRightRotator.rotateRightInPlace(inPlaceTarget, k);
        if (!Arrays.equals(inPlaceTarget, expected)) {
            throw new AssertionError("Bản đảo 3 lần sai với " + Arrays.toString(original)
                + ", k=" + k + ": mong đợi " + Arrays.toString(expected)
                + ", nhận được " + Arrays.toString(inPlaceTarget));
        }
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
        throw new AssertionError("Phải ném IllegalArgumentException với k âm hoặc mảng null.");
    }
}
