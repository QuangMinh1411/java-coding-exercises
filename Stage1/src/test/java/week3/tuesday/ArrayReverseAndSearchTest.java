package week3.tuesday;

import month1_syntax_brainstorm.week3.tuesday.ArrayReverseAndSearch;

import java.util.Arrays;

/** Kiểm tra reverseInPlace và indexOf; chạy trực tiếp bằng main. */
public class ArrayReverseAndSearchTest {
    public static void main(String[] args) {
        checkReverse(new int[]{1, 2, 3, 4}, new int[]{4, 3, 2, 1});
        checkReverse(new int[]{}, new int[]{});
        checkReverse(new int[]{7}, new int[]{7});
        checkReverse(new int[]{1, 2, 3}, new int[]{3, 2, 1});

        checkIndex(new int[]{5, 5}, 5, 0);
        checkIndex(new int[]{5, 5}, 9, -1);
        checkIndex(new int[]{}, 9, -1);
        checkIndex(new int[]{3, 1, 3}, 3, 0);

        checkIndices(new int[]{2, 1, 2}, 2, new int[]{0, 2});
        checkIndices(new int[]{5, 5}, 5, new int[]{0, 1});
        checkIndices(new int[]{2, 1, 2}, 9, new int[]{});
        checkIndices(new int[]{}, 2, new int[]{});

        rejects(() -> ArrayReverseAndSearch.reverseInPlace(null));
        rejects(() -> ArrayReverseAndSearch.indexOf(null, 1));
        rejects(() -> ArrayReverseAndSearch.indicesOf(null, 1));
        System.out.println("PASS: 12 ca hợp lệ và 3 ca mảng null.");
    }

    private static void checkReverse(int[] actual, int[] expected) {
        ArrayReverseAndSearch.reverseInPlace(actual);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("Đảo mảng sai: " + Arrays.toString(actual));
        }
    }

    private static void checkIndex(int[] list, int target, int expected) {
        int actual = ArrayReverseAndSearch.indexOf(list, target);
        if (actual != expected) {
            throw new AssertionError("indexOf(" + Arrays.toString(list) + ", " + target
                + ") mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void checkIndices(int[] list, int target, int[] expected) {
        int[] actual = ArrayReverseAndSearch.indicesOf(list, target);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("indicesOf(" + Arrays.toString(list) + ", " + target
                + ") mong đợi " + Arrays.toString(expected) + ", nhận "
                + Arrays.toString(actual));
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Phải từ chối mảng null.");
    }
}
