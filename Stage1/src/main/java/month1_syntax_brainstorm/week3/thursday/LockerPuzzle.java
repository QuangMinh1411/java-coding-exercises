package month1_syntax_brainstorm.week3.thursday;

import java.util.Arrays;

/**
 * Minh họa Bài 5 (Mục 9, dựa theo Exercise **7.23: Locker Puzzle, trang 306 trong SIngleArray.md):
 * Mô phỏng 100 tủ đồ ({@code L1..L100}) và 100 học sinh ({@code S1..S100}) để tìm
 * các tủ còn mở sau lượt của học sinh thứ 100.
 */
public class LockerPuzzle {
    /** Số lượng tủ đồ và học sinh mặc định theo đề bài. */
    public static final int DEFAULT_LOCKER_COUNT = 100;

    /**
     * Mô phỏng trạng thái đóng/mở của {@code lockerCount} tủ đồ sau khi {@code lockerCount}
     * học sinh lần lượt đi qua.
     *
     * <p>Mảng kết quả có độ dài {@code lockerCount + 1}: bỏ qua chỉ số {@code 0},
     * dùng chỉ số {@code 1..lockerCount} để tương ứng trực tiếp với {@code L1..Ln}
     * ({@code false} = đóng, {@code true} = mở).</p>
     *
     * @param lockerCount số lượng tủ đồ và học sinh (không âm)
     * @return mảng {@code boolean[]} biểu diễn trạng thái cuối cùng của các tủ
     * @throws IllegalArgumentException nếu {@code lockerCount < 0}
     */
    public static boolean[] simulateLockers(int lockerCount) {
        if (lockerCount < 0) {
            throw new IllegalArgumentException("Số lượng tủ đồ không được âm.");
        }

        // Mặc định mọi phần tử boolean đều là false (tất cả tủ ban đầu đều đóng).
        boolean[] lockers = new boolean[lockerCount + 1];

        for (int student = 1; student <= lockerCount; student++) {
            for (int locker = student; locker <= lockerCount; locker += student) {
                lockers[locker] = !lockers[locker];
            }

        }
        return lockers;
    }

    /**
     * Trả về danh sách số hiệu (tính từ 1) của tất cả các tủ còn mở sau khi kết thúc mô phỏng.
     *
     * @param lockerCount số lượng tủ đồ và học sinh (không âm)
     * @return mảng chứa số hiệu các tủ đang mở theo thứ tự tăng dần
     * @throws IllegalArgumentException nếu {@code lockerCount < 0}
     */
    public static int[] findOpenLockers(int lockerCount) {
        boolean[] lockers = simulateLockers(lockerCount);

        int openCount = 0;
        for (int locker = 1; locker <= lockerCount; locker++) {
            if (lockers[locker]) {
                openCount++;
            }
        }

        int[] openLockers = new int[openCount];
        int index = 0;
        for (int locker = 1; locker <= lockerCount; locker++) {
            if (lockers[locker]) {
                openLockers[index++] = locker;
            }
        }
        return openLockers;
    }

    public static void main(String[] args) {
        int[] openLockers = findOpenLockers(DEFAULT_LOCKER_COUNT);

        System.out.println("Cac tu con mo sau khi " + DEFAULT_LOCKER_COUNT
            + " hoc sinh hoan thanh luot:");
        for (int i = 0; i < openLockers.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print("L" + openLockers[i]);
        }
        System.out.println();
        System.out.println("Danh sach so hieu tu mo: " + Arrays.toString(openLockers));
        System.out.println("Tong so tu con mo: " + openLockers.length);
    }
}
