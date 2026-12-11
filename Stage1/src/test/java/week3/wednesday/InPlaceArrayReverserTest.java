package week3.wednesday;

import month1_syntax_brainstorm.week3.wednesday.InPlaceArrayReverser;

import java.util.Arrays;

/** Chạy main để kiểm tra phương thức reverseInPlace trên nhiều kích thước mảng và đầu vào lỗi. */
public class InPlaceArrayReverserTest {
    public static void main(String[] args) {
        // 1. Mảng 10 phần tử giống kịch bản nhập từ bàn phím của đề bài
        check(
            new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
            new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1}
        );

        // 2. Độ dài lẻ, chẵn, phần tử trùng và giá trị biên int
        check(new int[]{10, 20, 30, 40, 50}, new int[]{50, 40, 30, 20, 10});
        check(new int[]{4, -2, 0, -2}, new int[]{-2, 0, -2, 4});
        check(
            new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
            new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE}
        );

        // 3. Mảng 1 phần tử và mảng rỗng
        check(new int[]{42}, new int[]{42});
        check(new int[0], new int[0]);

        // 4. Đảo ngược hai lần trả lại mảng ban đầu trên cùng tham chiếu
        int[] list = {7, 3, 9, 1, 5, 8};
        int[] snapshot = list.clone();
        InPlaceArrayReverser.reverseInPlace(list);
        InPlaceArrayReverser.reverseInPlace(list);
        if (!Arrays.equals(list, snapshot)) {
            throw new AssertionError("Đảo hai lần phải khôi phục mảng ban đầu.");
        }

        // 5. Từ chối mảng null
        rejects(() -> InPlaceArrayReverser.reverseInPlace(null));

        System.out.println("PASS: 6 mảng hợp lệ, kiểm tra đảo 2 lần và 1 ca từ chối mảng null.");
    }

    private static void check(int[] input, int[] expected) {
        int[] reference = input;
        InPlaceArrayReverser.reverseInPlace(input);
        if (input != reference) {
            throw new AssertionError("Tham chiếu mảng phải giữ nguyên.");
        }
        if (!Arrays.equals(input, expected)) {
            throw new AssertionError("Sai kết quả đảo mảng: mong đợi "
                + Arrays.toString(expected) + ", nhận được " + Arrays.toString(input));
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
        throw new AssertionError("Phải ném IllegalArgumentException với mảng null.");
    }
}
