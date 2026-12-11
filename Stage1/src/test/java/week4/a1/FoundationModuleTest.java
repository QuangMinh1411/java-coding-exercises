package week4.a1;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;

import month1_syntax_brainstorm.week4.a1.FoundationModule;
import month1_syntax_brainstorm.week4.monday.TwoSmallestDistinct.DistinctPair;

/** Kiểm tra tích hợp và hợp đồng cho A1 tuần 4; chạy trực tiếp bằng main. */
public class FoundationModuleTest {
    private static int passed;
    private static final PrintStream OUT = new PrintStream(System.out, true, StandardCharsets.UTF_8);

    public static void main(String[] args) {
        // 1. Hợp đồng A1.1: Số lớn thứ hai phân biệt (SecondLargestDistinct).
        int[] secondInput = {5, 5, 3};
        int[] secondSnapshot = secondInput.clone();
        check("findSecondLargestDistinct([5, 5, 3]) == 3",
            FoundationModule.findSecondLargestDistinct(secondInput).equals(OptionalInt.of(3)));
        check("formatSecondLargestDistinct([5, 5, 3])",
            "[5, 5, 3] -> 3".equals(FoundationModule.formatSecondLargestDistinct(secondInput)));
        check("findSecondLargestDistinct không thay đổi mảng gốc",
            Arrays.equals(secondInput, secondSnapshot));
        check("findSecondLargestDistinct với mảng toàn âm trùng [-1, -2, -2]",
            FoundationModule.findSecondLargestDistinct(new int[]{-1, -2, -2}).equals(OptionalInt.of(-2)));
        check("findSecondLargestDistinct với Integer.MIN_VALUE và 0",
            FoundationModule.findSecondLargestDistinct(new int[]{Integer.MIN_VALUE, 0})
                .equals(OptionalInt.of(Integer.MIN_VALUE)));
        check("formatSecondLargestDistinct với mảng toàn trùng [7, 7]",
            "[7, 7] -> không có".equals(FoundationModule.formatSecondLargestDistinct(new int[]{7, 7})));
        check("formatSecondLargestDistinct với mảng rỗng []",
            "[] -> không có".equals(FoundationModule.formatSecondLargestDistinct(new int[0])));
        rejects(() -> FoundationModule.findSecondLargestDistinct(null));
        rejects(() -> FoundationModule.formatSecondLargestDistinct(null));

        // 2. Hợp đồng A1.2: Xoay phải mảng k bước dùng mảng phụ (ArrayRightRotator.rotateRight).
        int[] rotateInput = {1, 2, 3, 4, 5};
        int[] rotateSnapshot = rotateInput.clone();
        int[] rotated2 = FoundationModule.rotateRightCopy(rotateInput, 2);
        check("rotateRightCopy([1, 2, 3, 4, 5], 2) == [4, 5, 1, 2, 3]",
            Arrays.equals(rotated2, new int[]{4, 5, 1, 2, 3}));
        check("rotateRightCopy không thay đổi mảng gốc",
            Arrays.equals(rotateInput, rotateSnapshot));
        int[] rotated0 = FoundationModule.rotateRightCopy(rotateInput, 0);
        check("rotateRightCopy với k=0 trả mảng mới độc lập",
            rotated0 != rotateInput && Arrays.equals(rotated0, rotateInput));
        check("rotateRightCopy với k > length (k=7)",
            Arrays.equals(FoundationModule.rotateRightCopy(rotateInput, 7), new int[]{4, 5, 1, 2, 3}));
        check("rotateRightCopy với k = Integer.MAX_VALUE",
            Arrays.equals(FoundationModule.rotateRightCopy(rotateInput, Integer.MAX_VALUE),
                new int[]{4, 5, 1, 2, 3}));
        check("rotateRightCopy với mảng rỗng và k=8",
            Arrays.equals(FoundationModule.rotateRightCopy(new int[0], 8), new int[0]));
        rejects(() -> FoundationModule.rotateRightCopy(rotateInput, -1));
        rejects(() -> FoundationModule.rotateRightCopy(null, 2));

        // 3. Hợp đồng Mở rộng 1: Hai số nhỏ nhất phân biệt (TwoSmallestDistinct).
        int[] smallestInput = {0, -1, -3};
        int[] smallestSnapshot = smallestInput.clone();
        check("findTwoSmallestDistinct([0, -1, -3]) == (-3, -1)",
            FoundationModule.findTwoSmallestDistinct(smallestInput)
                .equals(Optional.of(new DistinctPair(-3, -1))));
        check("formatTwoSmallestDistinct([0, -1, -3])",
            "[0, -1, -3] -> -3, -1".equals(FoundationModule.formatTwoSmallestDistinct(smallestInput)));
        check("findTwoSmallestDistinct không thay đổi mảng gốc",
            Arrays.equals(smallestInput, smallestSnapshot));
        check("findTwoSmallestDistinct với Integer.MAX_VALUE và 0",
            FoundationModule.findTwoSmallestDistinct(new int[]{Integer.MAX_VALUE, 0})
                .equals(Optional.of(new DistinctPair(0, Integer.MAX_VALUE))));
        check("formatTwoSmallestDistinct với [2, 2] trả không có",
            "[2, 2] -> không có".equals(FoundationModule.formatTwoSmallestDistinct(new int[]{2, 2})));
        check("formatTwoSmallestDistinct với mảng rỗng [] trả không có",
            "[] -> không có".equals(FoundationModule.formatTwoSmallestDistinct(new int[0])));
        rejects(() -> FoundationModule.findTwoSmallestDistinct(null));

        // 4. Hợp đồng Mở rộng 2: Xoay phải mảng tại chỗ bằng đảo 3 lần O(1) (rotateRightInPlace).
        int[] inPlace = {1, 2, 3, 4, 5};
        FoundationModule.rotateRightInPlace(inPlace, 7);
        check("rotateRightInPlace([1, 2, 3, 4, 5], 7) đổi trực tiếp thành [4, 5, 1, 2, 3]",
            Arrays.equals(inPlace, new int[]{4, 5, 1, 2, 3}));
        int[] inPlaceEmpty = {};
        FoundationModule.rotateRightInPlace(inPlaceEmpty, 5);
        check("rotateRightInPlace([], 5) giữ nguyên []", Arrays.equals(inPlaceEmpty, new int[0]));
        check("formatRightRotation đối chiếu mảng phụ và đảo 3 lần, giữ nguyên mảng gốc",
            "[1, 2, 3, 4, 5], k=2 -> mảng phụ: [4, 5, 1, 2, 3] | đảo 3 lần: [4, 5, 1, 2, 3]"
                .equals(FoundationModule.formatRightRotation(rotateInput, 2))
                && Arrays.equals(rotateInput, rotateSnapshot));
        rejects(() -> FoundationModule.rotateRightInPlace(new int[]{1, 2, 3}, -2));
        rejects(() -> FoundationModule.rotateRightInPlace(null, 0));

        // 5. Hợp đồng tích hợp: xoay phải bảo toàn cực trị phân biệt và không đổi mảng gốc.
        int[] combinedInput = {5, 5, 3, -1, -2};
        int[] combinedSnapshot = combinedInput.clone();
        String combinedSummary = FoundationModule.formatRotateAndAnalyze(combinedInput, 2);
        check("formatRotateAndAnalyze ghép xoay + lớn thứ hai + hai nhỏ nhất",
            "[5, 5, 3, -1, -2] (k=2) -> xoay=[-1, -2, 5, 5, 3], lớn thứ hai=3, hai nhỏ nhất=-2, -1"
                .equals(combinedSummary));
        check("formatRotateAndAnalyze giữ nguyên mảng đầu vào",
            Arrays.equals(combinedInput, combinedSnapshot));
        rejects(() -> FoundationModule.formatRotateAndAnalyze(combinedInput, -1));

        OUT.println("Results: " + passed + " passed, 0 failed");
    }

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAIL: " + name);
        }
        passed++;
        OUT.println("PASS: " + name);
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || expected.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            passed++;
            OUT.println("PASS: từ chối đầu vào sai (" + expected.getMessage() + ")");
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException cho đầu vào không hợp lệ.");
    }
}
