package month1_syntax_brainstorm.week3.tuesday;

import java.util.Arrays;

/** Đảo mảng tại chỗ bằng hai chỉ số và tìm kiếm tuyến tính trong mảng int[]. */
public class ArrayReverseAndSearch {
    /**
     * Đảo thứ tự phần tử trực tiếp trên chính mảng {@code list}.
     *
     * <p>{@code left} luôn bắt đầu tại 0, {@code right} luôn bắt đầu tại
     * {@code list.length - 1}; đây là hai chỉ số hợp lệ của mảng không rỗng.
     * Điều kiện {@code left < right} bảo đảm cả hai chỉ số vẫn thuộc mảng trước
     * mỗi lần truy cập. Sau khi đổi chỗ, hai chỉ số tiến vào giữa; khi gặp nhau
     * hoặc đi qua nhau, vòng lặp dừng nên không thể vượt biên.</p>
     *
     * @param list mảng cần đảo; mảng rỗng được giữ nguyên
     * @throws IllegalArgumentException nếu {@code list} là null
     */
    public static void reverseInPlace(int[] list) {
        requireArray(list);

        int left = 0;
        int right = list.length - 1;
        while (left < right) {
            int temporary = list[left];
            list[left] = list[right];
            list[right] = temporary;
            left++;
            right--;
        }
    }

    /**
     * Tìm vị trí xuất hiện đầu tiên của {@code target} bằng tìm kiếm tuyến tính.
     * Vòng lặp chỉ truy cập chỉ số từ 0 đến {@code list.length - 1}; khi mảng
     * rỗng, điều kiện {@code index < list.length} sai ngay từ đầu.
     *
     * @param list mảng cần tìm
     * @param target giá trị cần tìm
     * @return chỉ số đầu tiên chứa {@code target}, hoặc -1 nếu không có
     * @throws IllegalArgumentException nếu {@code list} là null
     */
    public static int indexOf(int[] list, int target) {
        requireArray(list);

        for (int index = 0; index < list.length; index++) {
            if (list[index] == target) {
                return index;
            }
        }
        return -1;
    }

    /**
     * Tìm tất cả vị trí chứa {@code target}, theo thứ tự từ trái sang phải.
     * Mảng kết quả rỗng khi không có phần tử phù hợp.
     *
     * @param list mảng cần tìm
     * @param target giá trị cần tìm
     * @return mảng các chỉ số chứa {@code target}
     * @throws IllegalArgumentException nếu {@code list} là null
     */
    public static int[] indicesOf(int[] list, int target) {
        requireArray(list);

        int count = 0;
        for (int value : list) {
            if (value == target) {
                count++;
            }
        }

        int[] indices = new int[count];
        int resultIndex = 0;
        for (int index = 0; index < list.length; index++) {
            if (list[index] == target) {
                indices[resultIndex++] = index;
            }
        }
        return indices;
    }

    private static void requireArray(int[] list) {
        if (list == null) {
            throw new IllegalArgumentException("Mảng không được null.");
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        reverseInPlace(numbers);
        System.out.println("[1, 2, 3, 4] đảo lại: " + Arrays.toString(numbers));

        int[] empty = {};
        reverseInPlace(empty);
        System.out.println("[] đảo lại: " + Arrays.toString(empty));

        System.out.println("indexOf([5, 5], 5) = " + indexOf(new int[]{5, 5}, 5));
        System.out.println("indexOf([5, 5], 9) = " + indexOf(new int[]{5, 5}, 9));
        System.out.println("indicesOf([2, 1, 2], 2) = "
            + Arrays.toString(indicesOf(new int[]{2, 1, 2}, 2)));
    }
}
