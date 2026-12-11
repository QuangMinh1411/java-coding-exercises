package week4.wednesday;

import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer;
import month1_syntax_brainstorm.week4.wednesday.WhitespaceNormalizer.NormalizationResult;

/** Chạy main để kiểm tra chuẩn hóa khoảng trắng ASCII và đếm số từ. */
public class WhitespaceNormalizerTest {
    public static void main(String[] args) {
        // Các ca bắt buộc theo yêu cầu đề bài
        check(" Java\t is\n fun ", "Java is fun", 3);
        check("   \t\n  ", "", 0);
        check("   ", "", 0);
        check("\t\n\r", "", 0);
        check("Java", "Java", 1);

        // Các ca biên và hỗn hợp ASCII space/tab/newline (kể cả CRLF)
        check("", "", 0);
        check("a", "a", 1);
        check("   Java", "Java", 1);
        check("Java   ", "Java", 1);
        check("\n\tJava\r\n", "Java", 1);
        check("Java\t\t\tis\n\n\nfun", "Java is fun", 3);
        check("one\r\ntwo\rtwo\nthree", "one two two three", 4);
        check("  hello,   world!\t2026  ", "hello, world! 2026", 3);
        check("a b c d", "a b c d", 4);

        // Từ chối đầu vào null
        rejectsNull(() -> WhitespaceNormalizer.normalize(null));
        rejectsNull(() -> WhitespaceNormalizer.countWords(null));
        rejectsNull(() -> WhitespaceNormalizer.normalizeAndCount(null));

        System.out.println("PASS: 14 ca chuẩn hóa/đếm từ hợp lệ và 3 ca từ chối null.");
    }

    private static void check(String input, String expectedNormalized, int expectedWordCount) {
        String actualNormalized = WhitespaceNormalizer.normalize(input);
        int actualWordCount = WhitespaceNormalizer.countWords(input);
        NormalizationResult actualResult = WhitespaceNormalizer.normalizeAndCount(input);

        if (!expectedNormalized.equals(actualNormalized)) {
            throw new AssertionError("Sai normalize: mong đợi \"" + expectedNormalized
                + "\", nhận được \"" + actualNormalized + "\"");
        }
        if (actualWordCount != expectedWordCount) {
            throw new AssertionError("Sai countWords: mong đợi " + expectedWordCount
                + ", nhận được " + actualWordCount);
        }
        if (!expectedNormalized.equals(actualResult.normalized())
                || actualResult.wordCount() != expectedWordCount) {
            throw new AssertionError("Sai normalizeAndCount: nhận được " + actualResult);
        }

        // Tính lũy đẳng: chuẩn hóa lần hai không làm thay đổi chuỗi và giữ nguyên số từ.
        if (!actualNormalized.equals(WhitespaceNormalizer.normalize(actualNormalized))) {
            throw new AssertionError("normalize không có tính lũy đẳng với \"" + actualNormalized + "\"");
        }
        if (WhitespaceNormalizer.countWords(actualNormalized) != expectedWordCount) {
            throw new AssertionError("Số từ thay đổi sau khi chuẩn hóa: \"" + actualNormalized + "\"");
        }
    }

    private static void rejectsNull(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            if (exception.getMessage() == null || exception.getMessage().isBlank()) {
                throw new AssertionError("Cần thông báo lỗi rõ ràng.");
            }
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException với chuỗi null.");
    }
}
