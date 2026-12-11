package week3.a1;

import java.util.Arrays;

import month1_syntax_brainstorm.week3.a1.FoundationModule;
import month1_syntax_brainstorm.week3.monday.ArrayStatistics;
import month1_syntax_brainstorm.week3.monday.StudentGrades;
import month1_syntax_brainstorm.week3.tuesday.ArrayReverseAndSearch;
import month1_syntax_brainstorm.week3.tuesday.RandomDigitCounter;

/** Kiểm tra tích hợp và hợp đồng cho A1 tuần 3; chạy trực tiếp bằng main. */
public class FoundationModuleTest {
    private static int passed;

    public static void main(String[] args) {
        // 1. Hợp đồng formatArrayStatistics và ArrayStatistics (không làm biến đổi mảng gốc).
        int[] statsInput = {2, 4, 6};
        int[] statsSnapshot = statsInput.clone();
        check("formatArrayStatistics([2, 4, 6])",
            "[2, 4, 6] -> min=2, max=6, avg=4.00, range=4"
                .equals(FoundationModule.formatArrayStatistics(statsInput)));
        check("ArrayStatistics không thay đổi mảng gốc", Arrays.equals(statsInput, statsSnapshot));
        check("range tràn int dùng long",
            ArrayStatistics.range(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}) == 4_294_967_295L);
        rejects(() -> FoundationModule.formatArrayStatistics(null));
        rejects(() -> FoundationModule.formatArrayStatistics(new int[0]));

        // 2. Hợp đồng formatReverseAndSearch và ArrayReverseAndSearch.
        int[] reverseInput = {1, 2, 3, 4};
        int[] reverseSnapshot = reverseInput.clone();
        check("formatReverseAndSearch([1, 2, 3, 4], 3)",
            "[1, 2, 3, 4] -> đảo=[4, 3, 2, 1], indexOf(3)=1, indicesOf(3)=[1]"
                .equals(FoundationModule.formatReverseAndSearch(reverseInput, 3)));
        check("formatReverseAndSearch giữ nguyên mảng đầu vào",
            Arrays.equals(reverseInput, reverseSnapshot));
        check("formatReverseAndSearch với phần tử lặp",
            "[2, 1, 2, 5] -> đảo=[5, 2, 1, 2], indexOf(2)=1, indicesOf(2)=[1, 3]"
                .equals(FoundationModule.formatReverseAndSearch(new int[]{2, 1, 2, 5}, 2)));
        check("formatReverseAndSearch với mảng rỗng",
            "[] -> đảo=[], indexOf(1)=-1, indicesOf(1)=[]"
                .equals(FoundationModule.formatReverseAndSearch(new int[0], 1)));
        rejects(() -> FoundationModule.formatReverseAndSearch(null, 1));

        // Kiểm tra thêm reverseInPlace đổi trực tiếp trên cùng tham chiếu.
        int[] inPlace = {10, 20, 30};
        ArrayReverseAndSearch.reverseInPlace(inPlace);
        check("reverseInPlace([10, 20, 30])", Arrays.equals(inPlace, new int[]{30, 20, 10}));

        // 3. Hợp đồng mở rộng 1: StudentGrades.
        double[] scores = {40.0, 55.0, 70.0, 58.0};
        check("StudentGrades.findBest", Double.compare(StudentGrades.findBest(scores), 70.0) == 0);
        check("StudentGrades.assignGrades",
            Arrays.equals(StudentGrades.assignGrades(scores), new char[]{'F', 'C', 'A', 'C'}));
        rejects(() -> StudentGrades.findBest(null));
        rejects(() -> StudentGrades.findBest(new double[]{8.0, Double.NaN}));

        // 4. Hợp đồng mở rộng 2: RandomDigitCounter.
        int[] fixedDigits = {0, 9, 0, 3, 5, 3, 0, 9, 1};
        int[] expectedCounts = {3, 1, 0, 2, 0, 1, 0, 0, 0, 2};
        check("RandomDigitCounter.countDigits",
            Arrays.equals(RandomDigitCounter.countDigits(fixedDigits), expectedCounts));
        int[] generated200 = RandomDigitCounter.generateAndCount(RandomDigitCounter.DEFAULT_SAMPLE_SIZE);
        check("RandomDigitCounter.generateAndCount(200) có tổng 200",
            generated200.length == 10 && RandomDigitCounter.totalCount(generated200) == 200);
        rejects(() -> RandomDigitCounter.generateAndCount(-1));
        rejects(() -> RandomDigitCounter.countDigits(new int[]{0, 10}));

        System.out.println("Results: " + passed + " passed, 0 failed");
    }

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAIL: " + name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || expected.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            passed++;
            System.out.println("PASS: từ chối đầu vào sai (" + expected.getMessage() + ")");
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException cho đầu vào không hợp lệ.");
    }
}
