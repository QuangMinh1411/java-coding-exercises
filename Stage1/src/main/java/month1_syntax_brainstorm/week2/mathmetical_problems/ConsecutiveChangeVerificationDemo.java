package month1_syntax_brainstorm.week2.mathmetical_problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Bài 9.5: đối chiếu tham lam với vét cạn trên tối đa 15 xu dương. */
public class ConsecutiveChangeVerificationDemo {
    private static final int MAX_COINS = 15;

    /** O(m log m) thời gian; sao chép danh sách để không đổi thứ tự đầu vào. */
    public static long maxConsecutiveChangeGreedy(List<Integer> coins) {
        validateCoins(coins);
        List<Integer> sortedCoins = new ArrayList<>(coins);
        sortedCoins.sort(Integer::compareTo);
        long reachable = 0;
        for (int coin : sortedCoins) {
            // Các xu đã xét tạo được mọi số trong [0, reachable].
            // Nếu coin > reachable+1, không thể lấp chỗ trống reachable+1.
            if (coin > reachable + 1) {
                break;
            }
            reachable += coin;
        }
        return reachable;
    }

    /**
     * O(m * 2^m) thời gian, O(2^m) bộ nhớ: sinh mọi tổng tập con.
     * Mỗi bit đại diện cho một xu vật lý nên các xu trùng giá vẫn được dùng riêng.
     */
    public static long maxConsecutiveChangeBruteForce(List<Integer> coins) {
        validateCoins(coins);
        Set<Long> sums = new HashSet<>();
        int subsetCount = 1 << coins.size();
        for (int mask = 0; mask < subsetCount; mask++) {
            long sum = 0;
            for (int i = 0; i < coins.size(); i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += coins.get(i);
                }
            }
            sums.add(sum);
        }
        long reachable = 0;
        while (sums.contains(reachable + 1)) {
            reachable++;
        }
        return reachable;
    }

    private static void validateCoins(List<Integer> coins) {
        if (coins == null || coins.size() > MAX_COINS) {
            throw new IllegalArgumentException("Cần danh sách có tối đa 15 xu.");
        }
        for (Integer coin : coins) {
            if (coin == null || coin <= 0) {
                throw new IllegalArgumentException("Mỗi xu phải là số nguyên dương.");
            }
        }
    }

    /** So sánh bằng kiểm tra tường minh, không cần bật tuỳ chọn -ea. */
    private static long verify(List<Integer> coins) {
        long greedy = maxConsecutiveChangeGreedy(coins);
        long bruteForce = maxConsecutiveChangeBruteForce(coins);
        if (greedy != bruteForce) {
            throw new AssertionError("Sai khác với " + coins
                + ": greedy=" + greedy + ", bruteForce=" + bruteForce);
        }
        return greedy;
    }

    private static void verifyExpected(List<Integer> coins, long expected) {
        long actual = verify(coins);
        if (actual != expected) {
            throw new AssertionError(coins + ": mong đợi " + expected + ", nhận " + actual);
        }
        System.out.println(coins + " -> " + actual + " (hai cách khớp nhau)");
    }

    public static void main(String[] args) {
        verifyExpected(List.of(), 0);
        verifyExpected(List.of(1, 1, 4), 2);
        verifyExpected(List.of(4, 1, 1, 2), 8);
        verifyExpected(List.of(2, 3), 0);
        verifyExpected(Collections.nCopies(15, 1), 15);

        long seed = 20261129L;
        Random random = new Random(seed);
        int randomCases = 200;
        for (int trial = 0; trial < randomCases; trial++) {
            int size = random.nextInt(MAX_COINS + 1);
            List<Integer> coins = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                coins.add(1 + random.nextInt(10));
            }
            long expected = verify(coins);
            Collections.shuffle(coins, random);
            // Thay đổi thứ tự xu không được làm thay đổi phạm vi trả tiền.
            if (verify(coins) != expected) {
                throw new AssertionError("Kết quả đổi sau khi xáo trộn: " + coins);
            }
        }
        System.out.println("Đã kiểm chứng " + randomCases
            + " bộ dữ liệu ngẫu nhiên và bản xáo trộn, seed=" + seed);
    }
}
