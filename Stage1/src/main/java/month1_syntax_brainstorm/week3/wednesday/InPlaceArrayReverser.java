package month1_syntax_brainstorm.week3.wednesday;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Minh họa Bài 3 (Mục 9, dựa theo Exercise *7.12, trang 304 trong SIngleArray.md):
 * Đảo ngược trực tiếp mảng số nguyên {@code int[]} ngay trên chính mảng truyền vào
 * bằng kỹ thuật hai con trỏ ({@code two pointers}), không cấp phát thêm mảng phụ.
 */
public class InPlaceArrayReverser {
    /** Số lượng phần tử mặc định cần nhập từ bàn phím theo đề bài. */
    public static final int INPUT_SIZE = 10;

    /**
     * Đảo ngược trực tiếp thứ tự các phần tử trong mảng {@code list} (in-place).
     *
     * <p>Sử dụng hai con trỏ {@code left = 0} và {@code right = list.length - 1},
     * hoán đổi {@code list[left]} và {@code list[right]} rồi thu hẹp dần về giữa
     * cho đến khi {@code left >= right}.</p>
     *
     * @param list mảng số nguyên cần đảo ngược trực tiếp; mảng rỗng hoặc 1 phần tử giữ nguyên
     * @throws IllegalArgumentException nếu {@code list} là {@code null}
     */
    public static void reverseInPlace(int[] list) {
        if (list == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }

        int left = 0;
        int right = list.length - 1;
        while (left < right) {
            int temp = list[left];
            list[left] = list[right];
            list[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] numbers = new int[INPUT_SIZE];

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Nhap " + INPUT_SIZE + " so nguyen: ");
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = input.nextInt();
            }
        }

        System.out.println("Mang truoc khi dao nguoc: " + Arrays.toString(numbers));
        reverseInPlace(numbers);
        System.out.println("Mang sau khi dao nguoc:   " + Arrays.toString(numbers));
    }
}
