package month1_syntax_brainstorm.week2.mathmetical_problems;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Bài 9.4: sàng một lần, tìm cặp nguyên tố có hiệu 2, 4, 6. */
public class PrimePairsDemo {
    public record PrimePair(int first, int second) {
        @Override
        public String toString() {
            return "(" + first + ", " + second + ")";
        }
    }

    /**
     * Cả hai số trong mỗi cặp đều <= n; n phải không âm.
     * Kết quả giữ thứ tự nhóm 2, 4, 6 và tăng dần theo số đầu trong mỗi nhóm.
     * Sàng cần O(n) bộ nhớ, phù hợp với cận vừa bộ nhớ máy.
     */
    public static Map<Integer, List<PrimePair>> findPrimePairs(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n phải không âm.");
        }
        boolean[] composite = new boolean[Math.addExact(n, 1)];
        // 0 và 1 không được xét: ứng viên luôn bắt đầu từ 2.
        for (int p = 2; p <= n / p; p++) {
            if (!composite[p]) {
                for (long multiple = (long) p * p; multiple <= n; multiple += p) {
                    composite[(int) multiple] = true;
                }
            }
        }

        Map<Integer, List<PrimePair>> result = new LinkedHashMap<>();
        for (int gap : new int[]{2, 4, 6}) {
            List<PrimePair> pairs = new ArrayList<>();
            // first <= n-gap bảo đảm cả hai số nằm trong cận.
            for (int first = 2; first <= n - gap; first++) {
                if (!composite[first] && !composite[first + gap]) {
                    pairs.add(new PrimePair(first, first + gap));
                }
            }
            result.put(gap, pairs);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Các cặp có cả hai số <= 13:");
        findPrimePairs(13).forEach((gap, pairs) ->
            System.out.println("Hiệu " + gap + ": " + pairs));
        // 2: [(3, 5), (5, 7), (11, 13)]
        // 4: [(3, 7), (7, 11)]
        // 6: [(5, 11), (7, 13)]
        System.out.println("Cận 1: " + findPrimePairs(1)); // Ba nhóm rỗng.
    }
}
