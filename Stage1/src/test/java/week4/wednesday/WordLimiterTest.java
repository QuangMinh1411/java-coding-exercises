package week4.wednesday;

import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer;
import month1_syntax_brainstorm.week4.wednesday.WordLimiter;

/** Chạy main để kiểm tra giới hạn chuỗi ở n từ đầu với n=0, nhiều khoảng trắng và biên lỗi. */
public class WordLimiterTest {
    public static void main(String[] args) {
        // Kiểm tra n = 0
        check("Java is fun", 0, "");
        check("   Java\t\tis \n fun  ", 0, "");
        check("   \t\n  ", 0, "");
        check("", 0, "");

        // Kiểm tra nhiều khoảng trắng (space, tab, LF, CRLF, đầu/cuối/giữa)
        check("   Java\t\t is   \n\n  fun  ", 1, "Java");
        check("   Java\t\t is   \n\n  fun  ", 2, "Java is");
        check("   Java\t\t is   \n\n  fun  ", 3, "Java is fun");
        check("   Java\t\t is   \n\n  fun  ", 10, "Java is fun");
        check("\r\n\t one \r\n\t two   three \t\n", 2, "one two");
        check("   \t\n\r  ", 3, "");

        // Các ca biên: rỗng, 1 từ, đúng bằng số từ, vượt số từ, n = Integer.MAX_VALUE
        check("", 5, "");
        check("Java", 1, "Java");
        check("Java", 3, "Java");
        check("a b c d", 2, "a b");
        check("a b c d", 4, "a b c d");
        check("  alpha   beta  ", Integer.MAX_VALUE, "alpha beta");

        // Từ chối null và n âm
        rejects(() -> WordLimiter.limitWords(null, 0));
        rejects(() -> WordLimiter.limitWords(null, 2));
        rejects(() -> WordLimiter.limitWords("Java is fun", -1));
        rejects(() -> WordLimiter.limitWords("", -5));
        rejects(() -> WordLimiter.limitWords("Java", Integer.MIN_VALUE));

        System.out.println("PASS: 16 ca giới hạn từ hợp lệ (gồm n=0, nhiều khoảng trắng) và 5 ca từ chối null/n âm.");
    }

    private static void check(String input, int maxWords, String expected) {
        String actual = WordLimiter.limitWords(input, maxWords);
        if (!expected.equals(actual)) {
            throw new AssertionError("Sai kết quả với n=" + maxWords
                + ": mong đợi \"" + expected + "\", nhận được \"" + actual + "\"");
        }
        int expectedCount = Math.min(maxWords, WhitespaceNormalizer.countWords(input));
        int actualCount = WhitespaceNormalizer.countWords(actual);
        if (actualCount != expectedCount) {
            throw new AssertionError("Số từ kết quả không khớp min(n, tổng số từ): mong đợi "
                + expectedCount + ", nhận được " + actualCount);
        }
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
        throw new AssertionError("Phải ném IllegalArgumentException với null hoặc n âm.");
    }
}
