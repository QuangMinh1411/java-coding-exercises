package month1_syntax_brainstorm.week3.wednesday;

/** Đếm nguyên âm, kiểm tra palindrome và anagram trên chuỗi chỉ chứa ký tự ASCII. */
public class AsciiTextAnalyzer {
    /**
     * Đếm các nguyên âm tiếng Anh a, e, i, o, u, không phân biệt hoa/thường.
     *
     * @param text chuỗi ASCII cần đếm
     * @return số nguyên âm trong chuỗi
     * @throws IllegalArgumentException nếu chuỗi null hoặc chứa ký tự ngoài ASCII
     */
    public static int countVowels(String text) {
        requireAscii(text);

        int count = 0;
        for (int index = 0; index < text.length(); index++) {
            if (isVowel(toLowerAscii(text.charAt(index)))) {
                count++;
            }
        }
        return count;
    }

    /**
     * Kiểm tra palindrome, chỉ bỏ qua các ký tự khoảng trắng ASCII và không phân biệt hoa/thường.
     * Dấu câu vẫn được so sánh: {@code "! a"} không là palindrome vì dấu chấm than không bị bỏ qua.
     * Chuỗi rỗng là palindrome.
     *
     * @param text chuỗi ASCII cần kiểm tra
     * @return {@code true} nếu chuỗi là palindrome theo các quy tắc trên
     * @throws IllegalArgumentException nếu chuỗi null hoặc chứa ký tự ngoài ASCII
     */
    public static boolean isPalindrome(String text) {
        requireAscii(text);

        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            // Điều kiện left <= right bảo đảm không gọi charAt sau khi hai chỉ số gặp nhau.
            while (left <= right && isAsciiWhitespace(text.charAt(left))) {
                left++;
            }
            while (left <= right && isAsciiWhitespace(text.charAt(right))) {
                right--;
            }
            if (left < right && toLowerAscii(text.charAt(left))
                != toLowerAscii(text.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Kiểm tra hai chuỗi có cùng số lần xuất hiện của từng ký tự ASCII hay không.
     * Phép kiểm tra phân biệt hoa/thường và giữ nguyên khoảng trắng, dấu câu.
     *
     * @param first chuỗi ASCII thứ nhất
     * @param second chuỗi ASCII thứ hai
     * @return {@code true} nếu hai chuỗi là anagram của nhau
     * @throws IllegalArgumentException nếu một trong hai chuỗi null hoặc chứa ký tự ngoài ASCII
     */
    public static boolean areAnagrams(String first, String second) {
        requireAscii(first);
        requireAscii(second);
        if (first.length() != second.length()) {
            return false;
        }

        int[] counts = new int[128];
        for (int index = 0; index < first.length(); index++) {
            counts[first.charAt(index)]++;
            counts[second.charAt(index)]--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    private static void requireAscii(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Chuỗi không được null.");
        }
        for (int index = 0; index < text.length(); index++) {
            if (text.charAt(index) > 0x7F) {
                throw new IllegalArgumentException("Chỉ hỗ trợ ký tự ASCII (mã từ 0 đến 127).");
            }
        }
    }

    private static char toLowerAscii(char character) {
        return character >= 'A' && character <= 'Z'
            ? (char) (character - 'A' + 'a')
            : character;
    }

    private static boolean isVowel(char character) {
        return character == 'a' || character == 'e' || character == 'i'
            || character == 'o' || character == 'u';
    }

    private static boolean isAsciiWhitespace(char character) {
        return character == ' ' || character == '\t' || character == '\n'
            || character == '\r' || character == '\f' || character == '\u000B';
    }

    public static void main(String[] args) {
        System.out.println("countVowels(\"Hello\") = " + countVowels("Hello"));
        System.out.println("isPalindrome(\"Never odd or even\") = "
            + isPalindrome("Never odd or even"));
        System.out.println("isPalindrome(\"Java\") = " + isPalindrome("Java"));
        System.out.println("isPalindrome(\"\") = " + isPalindrome(""));
        System.out.println("isPalindrome(\"! a\") = " + isPalindrome("! a"));
        System.out.println("areAnagrams(\"listen\", \"silent\") = "
            + areAnagrams("listen", "silent"));
        System.out.println("areAnagrams(\"aa\", \"ab\") = " + areAnagrams("aa", "ab"));
    }
}
