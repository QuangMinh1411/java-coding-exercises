package week3.tuesday;

import month1_syntax_brainstorm.week3.tuesday.RandomDigitCounter;

import java.util.Arrays;

/** Chạy main để kiểm tra bộ đếm chữ số 0..9, tính ngẫu nhiên và lỗi đầu vào. */
public class RandomDigitCounterTest {
    public static void main(String[] args) {
        // 1. Kiểm tra đếm trên mảng cố định
        int[] sample = {0, 9, 0, 3, 5, 3, 0, 9, 1};
        int[] original = sample.clone();
        int[] expectedCounts = {3, 1, 0, 2, 0, 1, 0, 0, 0, 2};
        int[] actualCounts = RandomDigitCounter.countDigits(sample);
        if (!Arrays.equals(actualCounts, expectedCounts)) {
            throw new AssertionError("Sai kết quả đếm: " + Arrays.toString(actualCounts));
        }
        if (!Arrays.equals(sample, original)) {
            throw new AssertionError("Đã làm thay đổi mảng đầu vào.");
        }
        if (RandomDigitCounter.totalCount(actualCounts) != sample.length) {
            throw new AssertionError("Tổng số lần đếm không khớp độ dài mảng.");
        }

        // 2. Mảng rỗng cho toàn bộ tần suất bằng 0
        int[] emptyCounts = RandomDigitCounter.countDigits(new int[0]);
        if (!Arrays.equals(emptyCounts, new int[10])) {
            throw new AssertionError("Mảng rỗng phải trả về 10 phần tử 0.");
        }

        // 3. Sinh ngẫu nhiên 200 số và kiểm tra tổng tần suất + miền giá trị
        int[] generatedCounts = RandomDigitCounter.generateAndCount(
            RandomDigitCounter.DEFAULT_SAMPLE_SIZE);
        if (generatedCounts.length != RandomDigitCounter.DIGIT_COUNT) {
            throw new AssertionError("Mảng counts phải có đúng 10 phần tử.");
        }
        for (int count : generatedCounts) {
            if (count < 0) {
                throw new AssertionError("Tần suất không được âm.");
            }
        }
        if (RandomDigitCounter.totalCount(generatedCounts) != RandomDigitCounter.DEFAULT_SAMPLE_SIZE) {
            throw new AssertionError("Tổng tần suất của 200 số ngẫu nhiên phải bằng 200.");
        }

        // 4. Sinh 0 số
        if (!Arrays.equals(RandomDigitCounter.generateAndCount(0), new int[10])) {
            throw new AssertionError("generateAndCount(0) phải trả về mảng toàn 0.");
        }

        // 5. Kiểm tra randomDigit luôn thuộc [0, 9]
        for (int i = 0; i < 1_000; i++) {
            int digit = RandomDigitCounter.randomDigit();
            if (digit < 0 || digit > 9) {
                throw new AssertionError("randomDigit vượt ngoài [0, 9]: " + digit);
            }
        }

        // 6. Các trường hợp đầu vào không hợp lệ
        rejects(() -> RandomDigitCounter.generateAndCount(-1));
        rejects(() -> RandomDigitCounter.countDigits(null));
        rejects(() -> RandomDigitCounter.countDigits(new int[]{0, -1}));
        rejects(() -> RandomDigitCounter.countDigits(new int[]{0, 10}));
        rejects(() -> RandomDigitCounter.totalCount(null));
        rejects(() -> RandomDigitCounter.totalCount(new int[9]));
        rejects(() -> RandomDigitCounter.totalCount(new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, -1}));

        System.out.println("PASS: Các ca kiểm tra đếm 0..9, sinh 200 số ngẫu nhiên và đầu vào lỗi.");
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
        throw new AssertionError("Phải ném IllegalArgumentException với đầu vào không hợp lệ.");
    }
}
