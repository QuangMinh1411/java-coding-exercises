package month1_syntax_brainstorm.week2.mathmetical_problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Minh hoạ mục 5 trong Mathematical-Problems.md (Java 17 trở lên).
 * Chạy main để xem kết quả của từng thuật toán theo thứ tự trong tài liệu.
 */
public class MathProblemsDemo {
    private static final int[] ROMAN_VALUES =
        {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] ROMAN_TOKENS =
        {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    private static final Map<Character, Integer> ROMAN_DIGITS = Map.of(
        'I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000
    );

    /** Tách chữ số từ trái sang phải; số 0 cho danh sách [0]. */
    static List<Integer> digits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Expected n >= 0");
        }
        var result = new ArrayList<Integer>();
        do {
            result.add(n % 10);
            n /= 10;
        } while (n > 0);
        Collections.reverse(result);
        return result;
    }

    /** Tính tổng chữ số ASCII nhân vị trí (bắt đầu từ 1), lấy dư cho 10. */
    static int checksum(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Expected at least one digit");
        }
        int remainder = 0;
        for (int i = 0; i < input.length(); i++) {
            char digit = input.charAt(i);
            if (digit < '0' || digit > '9') {
                throw new IllegalArgumentException("Expected ASCII digits");
            }
            int positionResidue = (i % 10 + 1) % 10;
            remainder = (remainder + (digit - '0') * positionResidue) % 10;
        }
        return remainder;
    }

    /** Sàng Eratosthenes, lấy cả cận limit nếu đó là số nguyên tố. */
    static List<Integer> primesUpTo(int limit) {
        var primes = new ArrayList<Integer>();
        if (limit < 2) {
            return primes;
        }
        boolean[] composite = new boolean[Math.addExact(limit, 1)];
        for (int p = 2; p <= limit / p; p++) {
            if (composite[p]) {
                continue;
            }
            for (long multiple = (long) p * p; multiple <= limit; multiple += p) {
                composite[(int) multiple] = true;
            }
        }
        for (int value = 2; value <= limit; value++) {
            if (!composite[value]) {
                primes.add(value);
            }
        }
        return primes;
    }

    /** Phân tích n >= 2 thành các thừa số nguyên tố, giữ cả thừa số lặp. */
    static List<Integer> primeFactors(int n) {
        if (n < 2) {
            throw new IllegalArgumentException("Expected n >= 2");
        }
        var factors = new ArrayList<Integer>();
        int remaining = n;
        for (int divisor = 2; divisor <= remaining / divisor; divisor++) {
            while (remaining % divisor == 0) {
                factors.add(divisor);
                remaining /= divisor;
            }
        }
        if (remaining > 1) {
            factors.add(remaining);
        }
        return factors;
    }

    /** Đổi số trong miền 1–3999 sang dạng La Mã chuẩn. */
    public static String toRoman(int n) {
        if (n < 1 || n > 3999) {
            throw new IllegalArgumentException("Expected 1 <= n <= 3999");
        }
        var result = new StringBuilder();
        for (int i = 0; i < ROMAN_VALUES.length; i++) {
            int count = n / ROMAN_VALUES[i];
            result.append(ROMAN_TOKENS[i].repeat(count));
            n %= ROMAN_VALUES[i];
        }
        return result.toString();
    }

    /** Đọc từ phải sang trái rồi mã hoá lại để xác thực dạng La Mã chuẩn. */
    static int fromRoman(String input) {
        if (input.isEmpty() || input.length() > 15) {
            throw new IllegalArgumentException("Expected a canonical Roman numeral");
        }
        int total = 0;
        int rightMax = 0;
        for (int i = input.length() - 1; i >= 0; i--) {
            Integer value = ROMAN_DIGITS.get(input.charAt(i));
            if (value == null) {
                throw new IllegalArgumentException("Unknown Roman symbol");
            }
            if (value < rightMax) {
                total -= value;
            } else {
                total += value;
                rightMax = value;
            }
        }
        if (total < 1 || total > 3999 || !toRoman(total).equals(input)) {
            throw new IllegalArgumentException("Expected a canonical Roman numeral");
        }
        return total;
    }

    /** Tìm R sao cho tạo được mọi số tiền từ 1 đến R; mỗi xu dùng tối đa một lần. */
    static long maxConsecutiveChange(List<Integer> coins) {
        var sortedCoins = new ArrayList<>(coins);
        for (int coin : sortedCoins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Expected positive coins");
            }
        }
        sortedCoins.sort(Integer::compareTo);
        long reachable = 0;
        for (int coin : sortedCoins) {
            if (coin > reachable + 1) {
                break;
            }
            reachable += coin;
        }
        return reachable;
    }

    public static void main(String[] args) {
        System.out.println(digits(1203));
        System.out.println(digits(0));
        System.out.println(checksum("0815"));
        System.out.println(primesUpTo(15));
        System.out.println(primesUpTo(2));
        System.out.println(primeFactors(2222));
        System.out.println(toRoman(444));
        System.out.println(fromRoman("CDXLIV"));
        System.out.println(maxConsecutiveChange(List.of(7, 3, 1, 2)));
        System.out.println(maxConsecutiveChange(List.of(1, 2, 3, 8)));
    }
}
