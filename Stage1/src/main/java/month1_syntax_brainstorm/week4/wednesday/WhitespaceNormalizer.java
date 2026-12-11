package month1_syntax_brainstorm.week4.wednesday;

/**
 * Chuẩn hóa khoảng trắng ASCII và đếm số từ trong chuỗi (Chương 4, §4.3–4.4).
 *
 * <p>Các ký tự khoảng trắng ASCII được xử lý gồm dấu cách ({@code ' '}),
 * tab ({@code '\t'}), xuống dòng ({@code '\n'}) và về đầu dòng ({@code '\r'}).
 * Mọi cụm khoảng trắng liên tiếp giữa các từ được rút gọn thành một dấu cách duy nhất,
 * đồng thời bỏ toàn bộ khoảng trắng ở đầu và cuối chuỗi; số từ là số token không rỗng.</p>
 */
public class WhitespaceNormalizer {
    /** Kết quả gồm chuỗi đã chuẩn hóa và số từ không rỗng. */
    public record NormalizationResult(String normalized, int wordCount) {}

    /**
     * Rút gọn mọi cụm khoảng trắng ASCII (space/tab/newline) thành một dấu cách đơn
     * và bỏ khoảng trắng ở đầu, cuối chuỗi.
     *
     * @param text chuỗi đầu vào (có thể rỗng)
     * @return chuỗi đã chuẩn hóa khoảng trắng
     * @throws IllegalArgumentException nếu {@code text} là {@code null}
     */
    public static String normalize(String text) {
        return normalizeAndCount(text).normalized();
    }

    /**
     * Đếm số từ (token không rỗng tách bởi ASCII space/tab/newline) trong một lần quét O(n),
     * dùng O(1) bộ nhớ phụ.
     *
     * @param text chuỗi đầu vào (có thể rỗng)
     * @return số từ không rỗng trong chuỗi
     * @throws IllegalArgumentException nếu {@code text} là {@code null}
     */
    public static int countWords(String text) {
        requireNonNull(text);

        int wordCount = 0;
        boolean inWord = false;
        for (int index = 0; index < text.length(); index++) {
            if (isAsciiWhitespace(text.charAt(index))) {
                inWord = false;
            } else if (!inWord) {
                wordCount++;
                inWord = true;
            }
        }
        return wordCount;
    }

    /**
     * Thực hiện đồng thời chuẩn hóa khoảng trắng và đếm số từ trong một lần duyệt chuỗi.
     *
     * @param text chuỗi đầu vào (có thể rỗng)
     * @return bản ghi chứa chuỗi đã chuẩn hóa và số từ không rỗng
     * @throws IllegalArgumentException nếu {@code text} là {@code null}
     */
    public static NormalizationResult normalizeAndCount(String text) {
        requireNonNull(text);

        StringBuilder normalized = new StringBuilder(text.length());
        int wordCount = 0;
        boolean inWord = false;

        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (isAsciiWhitespace(current)) {
                inWord = false;
            } else {
                if (!inWord) {
                    if (wordCount > 0) {
                        normalized.append(' ');
                    }
                    wordCount++;
                    inWord = true;
                }
                normalized.append(current);
            }
        }

        return new NormalizationResult(normalized.toString(), wordCount);
    }

    private static boolean isAsciiWhitespace(char character) {
        return character == ' ' || character == '\t'
            || character == '\n' || character == '\r';
    }

    private static void requireNonNull(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Chuỗi không được null.");
        }
    }

    public static void main(String[] args) {
        String[] examples = {
            " Java\t is\n fun ",
            "   \t\n\r  ",
            "",
            "Java",
            "\tOne\r\nTwo   Three\n\nFour\t"
        };

        for (String example : examples) {
            NormalizationResult result = normalizeAndCount(example);
            System.out.println(formatLiteral(example) + " -> '" + result.normalized()
                + "', " + result.wordCount() + " từ");
        }
    }

    private static String formatLiteral(String text) {
        return "'" + text
            .replace("\t", "\\t")
            .replace("\n", "\\n")
            .replace("\r", "\\r") + "'";
    }
}
