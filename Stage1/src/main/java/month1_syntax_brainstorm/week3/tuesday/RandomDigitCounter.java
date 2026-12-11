package month1_syntax_brainstorm.week3.tuesday;

import java.util.Arrays;

/**
 * Minh họa Bài 2 (Mục 9, dựa theo Exercise *7.7, trang 303 trong SIngleArray.md):
 * Sinh ngẫu nhiên 200 số nguyên trong đoạn {@code [0, 9]} bằng {@code (int) (Math.random() * 10)}
 * và đếm số lần xuất hiện của từng chữ số từ {@code 0} đến {@code 9}.
 */
public class RandomDigitCounter {
    /** Số lượng chữ số thập phân từ 0 đến 9. */
    public static final int DIGIT_COUNT = 10;

    /** Số lượng số ngẫu nhiên mặc định theo đề bài. */
    public static final int DEFAULT_SAMPLE_SIZE = 200;

    /**
     * Sinh một chữ số ngẫu nhiên trong đoạn {@code [0, 9]} theo công thức của đề bài.
     *
     * @return số nguyên ngẫu nhiên từ {@code 0} đến {@code 9}
     */
    public static int randomDigit() {
        return (int) (Math.random() * DIGIT_COUNT);
    }

    /**
     * Sinh ngẫu nhiên {@code sampleSize} chữ số trong đoạn {@code [0, 9]} và đếm trực tiếp
     * tần suất vào mảng {@code int[] counts = new int[10]}.
     *
     * @param sampleSize số lượng số nguyên cần sinh (không âm)
     * @return mảng độ dài 10 chứa số lần xuất hiện của từng chữ số {@code 0..9}
     * @throws IllegalArgumentException nếu {@code sampleSize < 0}
     */
    public static int[] generateAndCount(int sampleSize) {
        if (sampleSize < 0) {
            throw new IllegalArgumentException("Số lượng phần tử cần sinh không được âm.");
        }

        int[] counts = new int[DIGIT_COUNT];
        for (int i = 0; i < sampleSize; i++) {
            int num = randomDigit();
            counts[num]++;
        }
        return counts;
    }

    /**
     * Đếm tần suất xuất hiện của từng chữ số {@code 0..9} trong một mảng cho trước.
     *
     * @param digits mảng các chữ số thuộc đoạn {@code [0, 9]}
     * @return mảng độ dài 10 chứa tần suất của từng chữ số
     * @throws IllegalArgumentException nếu {@code digits} là {@code null} hoặc chứa giá trị ngoài {@code [0, 9]}
     */
    public static int[] countDigits(int[] digits) {
        if (digits == null) {
            throw new IllegalArgumentException("Mảng chữ số không được null.");
        }

        int[] counts = new int[DIGIT_COUNT];
        for (int digit : digits) {
            if (digit < 0 || digit >= DIGIT_COUNT) {
                throw new IllegalArgumentException(
                    "Mỗi phần tử phải nằm trong đoạn [0, 9], nhận được: " + digit);
            }
            counts[digit]++;
        }
        return counts;
    }

    /**
     * Tính tổng số lần xuất hiện trên toàn bộ mảng đếm 10 phần tử.
     *
     * @param counts mảng đếm gồm đúng 10 phần tử không âm
     * @return tổng tần suất
     * @throws IllegalArgumentException nếu {@code counts} không hợp lệ
     */
    public static int totalCount(int[] counts) {
        if (counts == null) {
            throw new IllegalArgumentException("Mảng đếm không được null.");
        }
        if (counts.length != DIGIT_COUNT) {
            throw new IllegalArgumentException("Mảng đếm phải có đúng 10 phần tử.");
        }

        int total = 0;
        for (int count : counts) {
            if (count < 0) {
                throw new IllegalArgumentException("Số lần xuất hiện không được âm.");
            }
            total += count;
        }
        return total;
    }

    public static void main(String[] args) {
        int[] counts = generateAndCount(DEFAULT_SAMPLE_SIZE);

        System.out.println("Ket qua dem " + DEFAULT_SAMPLE_SIZE + " so ngau nhien trong [0, 9]:");
        for (int digit = 0; digit < counts.length; digit++) {
            System.out.println("Chu so " + digit + " xuat hien: " + counts[digit] + " lan");
        }
        System.out.println("Mang counts: " + Arrays.toString(counts));
        System.out.println("Tong so lan dem: " + totalCount(counts));
    }
}
