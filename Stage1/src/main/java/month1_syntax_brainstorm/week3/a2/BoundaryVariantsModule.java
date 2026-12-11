package month1_syntax_brainstorm.week3.a2;

import java.util.Arrays;
import month1_syntax_brainstorm.week3.thursday.LetterFrequencyCounter;
import month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer;

/**
 * A2 tuần 3: ghép "Nguyên âm và palindrome ASCII" ({@link AsciiTextAnalyzer})
 * và "Tần suất a–z" ({@link LetterFrequencyCounter}), cùng hai biến thể Bài 2
 * ({@code areAnagrams} và {@code mostFrequentLetter}).
 */
public class BoundaryVariantsModule {
    /** In các ca mẫu và ca biên cố định, không đọc bàn phím và không dùng args. */
    public static void main(String[] args) {
        System.out.println("=== Nguyên âm và palindrome ASCII ===");
        System.out.println("countVowels(\"Hello\") = " + AsciiTextAnalyzer.countVowels("Hello"));
        System.out.println("countVowels(\"AEiOu\") = " + AsciiTextAnalyzer.countVowels("AEiOu"));
        System.out.println("countVowels(\"\") = " + AsciiTextAnalyzer.countVowels(""));
        System.out.println("isPalindrome(\"Never odd or even\") = "
            + AsciiTextAnalyzer.isPalindrome("Never odd or even"));
        System.out.println("isPalindrome(\"A, a\") = " + AsciiTextAnalyzer.isPalindrome("A, a"));
        System.out.println("isPalindrome(\"! a\") = " + AsciiTextAnalyzer.isPalindrome("! a"));
        System.out.println("isPalindrome(\"\") = " + AsciiTextAnalyzer.isPalindrome(""));

        System.out.println("=== Bài 2 thứ Tư: Kiểm tra Anagram ASCII ===");
        System.out.println("areAnagrams(\"listen\", \"silent\") = "
            + AsciiTextAnalyzer.areAnagrams("listen", "silent"));
        System.out.println("areAnagrams(\"Listen\", \"silent\") = "
            + AsciiTextAnalyzer.areAnagrams("Listen", "silent"));
        System.out.println("areAnagrams(\"ad\", \"bc\") = "
            + AsciiTextAnalyzer.areAnagrams("ad", "bc"));
        System.out.println("areAnagrams(\"aab\", \"abb\") = "
            + AsciiTextAnalyzer.areAnagrams("aab", "abb"));

        System.out.println("=== Tần suất a–z ===");
        String[] samples = {"Aba! 2", "bbAA", "", "Café & Tiếng Việt"};
        for (String sample : samples) {
            int[] counts = LetterFrequencyCounter.countLetters(sample);
            String formatted = LetterFrequencyCounter.formatPositiveCounts(counts);
            System.out.println("\"" + sample + "\" -> "
                + (formatted.isEmpty() ? "(mọi số đếm bằng 0)" : formatted)
                + " | tổng = " + LetterFrequencyCounter.totalCount(counts));
        }

        System.out.println("=== Bài 2 thứ Năm: Chữ cái xuất hiện nhiều nhất ===");
        System.out.println("mostFrequentLetter(\"Aba! 2\") = '"
            + LetterFrequencyCounter.mostFrequentLetter("Aba! 2") + "'");
        System.out.println("mostFrequentLetter(\"bbAA\") = '"
            + LetterFrequencyCounter.mostFrequentLetter("bbAA") + "'");
        char emptyTop = LetterFrequencyCounter.mostFrequentLetter("1234 !@#");
        System.out.println("mostFrequentLetter(\"1234 !@#\") = "
            + (emptyTop == '\0' ? "'\\0'" : "'" + emptyTop + "'"));
        System.out.println("Mảng 26 phần tử của \"Aba! 2\": "
            + Arrays.toString(LetterFrequencyCounter.countLetters("Aba! 2")));
    }
}
