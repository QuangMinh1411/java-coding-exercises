package month1_syntax_brainstorm.month_project;

/**
 * Tiện ích phân tích chuỗi: đo độ dài, đếm ký tự không khoảng trắng, đếm từ,
 * phân loại ký tự (nguyên âm, phụ âm ASCII, chữ số, ký tự khác), chuẩn hóa khoảng trắng,
 * đảo ngược chuỗi và kiểm tra đối xứng (palindrome).
 *
 * <p>Xử lý an toàn chuỗi trống ({@code ""}), chuỗi chỉ gồm khoảng trắng và chuỗi Unicode.</p>
 */
public final class StringAnalyzer {

    /**
     * Kết quả phân tích đầy đủ của một chuỗi.
     * Bất biến luôn đúng: {@code vowelCount + consonantCount + digitCount + otherCount == nonWhitespaceCount}.
     */
    public record StringAnalysis(
        int length,
        int nonWhitespaceCount,
        int wordCount,
        int vowelCount,
        int consonantCount,
        int digitCount,
        int otherCount,
        String normalized,
        String reversed,
        boolean palindrome
    ) {
        public boolean isEmpty() {
            return length == 0;
        }

        public boolean isBlank() {
            return nonWhitespaceCount == 0;
        }
    }

    private StringAnalyzer() {
    }

    /**
     * Phân tích đầy đủ một chuỗi đầu vào.
     *
     * @param text chuỗi cần phân tích (không được {@code null}; chấp nhận {@code ""})
     * @return kết quả {@link StringAnalysis}
     * @throws IllegalArgumentException nếu {@code text} là {@code null}
     */
    public static StringAnalysis analyze(String text) {
        requireNonNull(text);

        int nonWhitespace = 0;
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int others = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            nonWhitespace++;
            if (isAsciiVowel(ch)) {
                vowels++;
            } else if (isAsciiLetter(ch)) {
                consonants++;
            } else if (ch >= '0' && ch <= '9') {
                digits++;
            } else {
                others++;
            }
        }

        return new StringAnalysis(
            text.length(),
            nonWhitespace,
            countWords(text),
            vowels,
            consonants,
            digits,
            others,
            normalizeWhitespace(text),
            reverse(text),
            isPalindrome(text)
        );
    }

    /**
     * Đếm số từ (cụm ký tự liên tiếp không phải khoảng trắng) bằng vòng lặp một lượt.
     */
    public static int countWords(String text) {
        requireNonNull(text);
        int words = 0;
        boolean inWord = false;

        for (int i = 0; i < text.length(); i++) {
            if (Character.isWhitespace(text.charAt(i))) {
                inWord = false;
            } else if (!inWord) {
                words++;
                inWord = true;
            }
        }
        return words;
    }

    /**
     * Loại bỏ khoảng trắng ở hai đầu và gom cụm khoảng trắng liên tiếp ở giữa thành một dấu cách {@code ' '}.
     */
    public static String normalizeWhitespace(String text) {
        requireNonNull(text);
        StringBuilder result = new StringBuilder(text.length());
        boolean pendingSpace = false;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isWhitespace(ch)) {
                if (result.length() > 0) {
                    pendingSpace = true;
                }
            } else {
                if (pendingSpace) {
                    result.append(' ');
                    pendingSpace = false;
                }
                result.append(ch);
            }
        }
        return result.toString();
    }

    /**
     * Đảo ngược thứ tự ký tự của chuỗi bằng vòng lặp duyệt ngược.
     */
    public static String reverse(String text) {
        requireNonNull(text);
        StringBuilder reversed = new StringBuilder(text.length());
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    /**
     * Kiểm tra chuỗi đối xứng (palindrome) bằng kỹ thuật hai con trỏ {@code while (left < right)}:
     * bỏ qua khoảng trắng và không phân biệt chữ hoa/chữ thường.
     * Chuỗi trống hoặc chỉ gồm khoảng trắng trả về {@code true}.
     */
    public static boolean isPalindrome(String text) {
        requireNonNull(text);
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            while (left < right && Character.isWhitespace(text.charAt(left))) {
                left++;
            }
            while (left < right && Character.isWhitespace(text.charAt(right))) {
                right--;
            }
            if (left < right) {
                char leftChar = Character.toLowerCase(text.charAt(left));
                char rightChar = Character.toLowerCase(text.charAt(right));
                if (leftChar != rightChar) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }

    /**
     * Kiểm tra ký tự có phải nguyên âm ASCII ({@code a, e, i, o, u}, không phân biệt hoa/thường) hay không.
     */
    public static boolean isAsciiVowel(char ch) {
        char lower = Character.toLowerCase(ch);
        return lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u';
    }

    private static boolean isAsciiLetter(char ch) {
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
    }

    private static void requireNonNull(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Chuỗi không được null.");
        }
    }
}
