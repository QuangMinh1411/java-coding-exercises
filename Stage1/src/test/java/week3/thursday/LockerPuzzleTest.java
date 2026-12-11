package week3.thursday;

import month1_syntax_brainstorm.week3.thursday.LockerPuzzle;

import java.util.Arrays;

/** Chạy main để kiểm tra bài toán Locker Puzzle với 100 tủ, trường hợp biên và đầu vào lỗi. */
public class LockerPuzzleTest {
    public static void main(String[] args) {
        // 1. Kết quả chuẩn cho 100 tủ là các số chính phương từ 1 đến 100
        int[] expected100 = {1, 4, 9, 16, 25, 36, 49, 64, 81, 100};
        int[] actual100 = LockerPuzzle.findOpenLockers(LockerPuzzle.DEFAULT_LOCKER_COUNT);
        if (!Arrays.equals(actual100, expected100)) {
            throw new AssertionError("Sai kết quả với 100 tủ: " + Arrays.toString(actual100));
        }

        // 2. Kiểm tra từng phần tử boolean[] của simulateLockers(100)
        boolean[] states100 = LockerPuzzle.simulateLockers(100);
        if (states100.length != 101 || states100[0]) {
            throw new AssertionError("Mảng trạng thái phải dài 101 và lockers[0] là false.");
        }
        for (int locker = 1; locker <= 100; locker++) {
            int root = (int) Math.sqrt(locker);
            boolean expectedOpen = root * root == locker;
            if (states100[locker] != expectedOpen) {
                throw new AssertionError("Sai trạng thái tại tủ L" + locker);
            }
        }

        // 3. Các trường hợp biên: 0 tủ, 1 tủ, 10 tủ
        checkOpenLockers(0, new int[0]);
        checkOpenLockers(1, new int[]{1});
        checkOpenLockers(10, new int[]{1, 4, 9});

        // 4. Từ chối số tủ âm
        rejects(() -> LockerPuzzle.simulateLockers(-1));
        rejects(() -> LockerPuzzle.findOpenLockers(-5));

        System.out.println("PASS: LockerPuzzle đúng với 100 tủ, 3 ca biên và 2 ca đầu vào âm.");
    }

    private static void checkOpenLockers(int lockerCount, int[] expected) {
        int[] actual = LockerPuzzle.findOpenLockers(lockerCount);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("Sai với " + lockerCount + " tủ: mong đợi "
                + Arrays.toString(expected) + ", nhận được " + Arrays.toString(actual));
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
        throw new AssertionError("Phải ném IllegalArgumentException với số tủ âm.");
    }
}
