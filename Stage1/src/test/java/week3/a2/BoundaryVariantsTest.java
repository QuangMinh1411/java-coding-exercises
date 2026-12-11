package week3.a2;

import java.util.Arrays;
import month1_syntax_brainstorm.week3.thursday.LetterFrequencyCounter;
import month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer;

/** Ca biên và phản ví dụ cho hai bài tuần 3 và hai biến thể Bài 2; chạy bằng main. */
public class BoundaryVariantsTest {
    private static int checks;

    public static void main(String[] args) {
        checks = 0;

        // 1. Nguyên âm và palindrome ASCII (AsciiTextAnalyzer)
        check("countVowels(\"\") = 0", AsciiTextAnalyzer.countVowels("") == 0);
        check("countVowels(\"AEIOUaeiou\") = 10", AsciiTextAnalyzer.countVowels("AEIOUaeiou") == 10);
        check("countVowels(\"rhythm\") = 0", AsciiTextAnalyzer.countVowels("rhythm") == 0);
        check("countVowels(\"@Aa[`Zz{\") = 2", AsciiTextAnalyzer.countVowels("@Aa[`Zz{") == 2);
        check("countVowels với biên ASCII 0x00 và 0x7F",
            AsciiTextAnalyzer.countVowels("\u0000a\u007F") == 1);

        check("isPalindrome(\"\") = true", AsciiTextAnalyzer.isPalindrome(""));
        check("isPalindrome(\"a\") = true", AsciiTextAnalyzer.isPalindrome("a"));
        check("isPalindrome toàn khoảng trắng ASCII = true",
            AsciiTextAnalyzer.isPalindrome(" \t\n\r\f\u000B"));
        check("isPalindrome(\"Never odd or even\") = true",
            AsciiTextAnalyzer.isPalindrome("Never odd or even"));
        check("isPalindrome(\"A, a\") = true", AsciiTextAnalyzer.isPalindrome("A, a"));
        check("isPalindrome(\"! a\") = false", !AsciiTextAnalyzer.isPalindrome("! a"));
        check("isPalindrome biên ASCII 0x00 và 0x7F",
            AsciiTextAnalyzer.isPalindrome("\u0000 a \u0000")
                && !AsciiTextAnalyzer.isPalindrome("\u0000\u007F"));

        rejects("countVowels(null)", () -> AsciiTextAnalyzer.countVowels(null));
        rejects("countVowels(\"a\\u0080\")", () -> AsciiTextAnalyzer.countVowels("a\u0080"));
        rejects("isPalindrome(null)", () -> AsciiTextAnalyzer.isPalindrome(null));
        rejects("isPalindrome(\"été\")", () -> AsciiTextAnalyzer.isPalindrome("été"));

        // 2. Bài 2 thứ Tư: areAnagrams (AsciiTextAnalyzer)
        check("areAnagrams(\"\", \"\") = true", AsciiTextAnalyzer.areAnagrams("", ""));
        check("areAnagrams(\"listen\", \"silent\") = true",
            AsciiTextAnalyzer.areAnagrams("listen", "silent"));
        check("areAnagrams(\"a!b\", \"b!a\") = true", AsciiTextAnalyzer.areAnagrams("a!b", "b!a"));
        check("areAnagrams biên ASCII 0x00 và 0x7F",
            AsciiTextAnalyzer.areAnagrams("\u0000\u007F", "\u007F\u0000"));
        check("areAnagrams(\"Listen\", \"silent\") = false (hoa/thường)",
            !AsciiTextAnalyzer.areAnagrams("Listen", "silent"));
        check("areAnagrams(\"a b\", \"ab\") = false (giữ khoảng trắng)",
            !AsciiTextAnalyzer.areAnagrams("a b", "ab"));
        check("areAnagrams(\"ab\", \"abc\") = false (khác độ dài)",
            !AsciiTextAnalyzer.areAnagrams("ab", "abc"));

        rejects("areAnagrams(null, \"a\")", () -> AsciiTextAnalyzer.areAnagrams(null, "a"));
        rejects("areAnagrams(\"a\", null)", () -> AsciiTextAnalyzer.areAnagrams("a", null));
        rejects("areAnagrams(\"café\", \"face\")",
            () -> AsciiTextAnalyzer.areAnagrams("café", "face"));
        rejects("areAnagrams(\"a\", \"a\\u0080\")",
            () -> AsciiTextAnalyzer.areAnagrams("a", "a\u0080"));

        // 3. Tần suất a-z (LetterFrequencyCounter)
        check("countLetters(\"\") = 26 phần tử 0",
            Arrays.equals(LetterFrequencyCounter.countLetters(""), new int[26]));
        check("formatPositiveCounts(rỗng) = \"\"",
            "".equals(LetterFrequencyCounter.formatPositiveCounts(new int[26])));
        check("biên @Aa[`Zz{ -> a:2,z:2",
            "a:2,z:2".equals(LetterFrequencyCounter.formatPositiveCounts(
                LetterFrequencyCounter.countLetters("@Aa[`Zz{"))));
        check("trộn ASCII và Unicode có dấu",
            "a:1,c:1,f:1,g:1,i:2,n:1,t:2,v:1".equals(LetterFrequencyCounter.formatPositiveCounts(
                LetterFrequencyCounter.countLetters("Café & Tiếng Việt"))));

        int[] maxCounts = new int[26];
        maxCounts[0] = Integer.MAX_VALUE;
        maxCounts[25] = Integer.MAX_VALUE;
        check("totalCount không tràn int khi cộng qua long",
            LetterFrequencyCounter.totalCount(maxCounts) == 4_294_967_294L);

        rejects("countLetters(null)", () -> LetterFrequencyCounter.countLetters(null));
        rejects("formatPositiveCounts(null)", () -> LetterFrequencyCounter.formatPositiveCounts(null));
        rejects("formatPositiveCounts(new int[25])",
            () -> LetterFrequencyCounter.formatPositiveCounts(new int[25]));
        int[] negativeCounts = new int[26];
        negativeCounts[25] = -1;
        rejects("totalCount có phần tử âm", () -> LetterFrequencyCounter.totalCount(negativeCounts));

        // 4. Bài 2 thứ Năm: mostFrequentLetter (LetterFrequencyCounter)
        check("mostFrequentLetter(\"Aba! 2\") = 'a'",
            LetterFrequencyCounter.mostFrequentLetter("Aba! 2") == 'a');
        check("mostFrequentLetter(\"z\") = 'z'",
            LetterFrequencyCounter.mostFrequentLetter("z") == 'z');
        check("mostFrequentLetter(\"za\") = 'a' (hòa -> ưu tiên a-z)",
            LetterFrequencyCounter.mostFrequentLetter("za") == 'a');
        check("mostFrequentLetter pangram = 'a' (26 chữ cái cùng tần suất 1)",
            LetterFrequencyCounter.mostFrequentLetter("zyxwvutsrqponmlkjihgfedcba") == 'a');
        check("mostFrequentLetter(\"\") = '\\0'",
            LetterFrequencyCounter.mostFrequentLetter("") == '\0');
        check("mostFrequentLetter(\"1234 !@# éÉ\") = '\\0'",
            LetterFrequencyCounter.mostFrequentLetter("1234 !@# éÉ") == '\0');

        rejects("mostFrequentLetter((String) null)",
            () -> LetterFrequencyCounter.mostFrequentLetter((String) null));
        rejects("mostFrequentLetter(new int[27])",
            () -> LetterFrequencyCounter.mostFrequentLetter(new int[27]));

        // 5. Ba phản ví dụ được giữ lại để đối chiếu quy tắc sai vs quy tắc đúng
        // Phản ví dụ 1: bỏ qua dấu câu trong palindrome làm "! a" thành true
        boolean wrongIgnorePunctuationPalindrome = isLettersOnlyPalindrome("! a");
        check("Phản ví dụ 1 (palindrome bỏ qua dấu câu): \"! a\" sai là true, đúng là false",
            wrongIgnorePunctuationPalindrome && !AsciiTextAnalyzer.isPalindrome("! a"));

        // Phản ví dụ 2: kiểm tra anagram bằng tổng mã ASCII làm "ad" và "bc" thành true;
        // kiểm tra bằng tập ký tự làm "aab" và "abb" thành true
        boolean wrongSumAnagram = hasSameLengthAndAsciiSum("ad", "bc");
        boolean wrongSetAnagram = hasSameLengthAndCharSet("aab", "abb");
        check("Phản ví dụ 2a (anagram theo tổng ASCII): \"ad\" vs \"bc\" sai là true, đúng là false",
            wrongSumAnagram && !AsciiTextAnalyzer.areAnagrams("ad", "bc"));
        check("Phản ví dụ 2b (anagram theo tập ký tự): \"aab\" vs \"abb\" sai là true, đúng là false",
            wrongSetAnagram && !AsciiTextAnalyzer.areAnagrams("aab", "abb"));

        // Phản ví dụ 3: dùng >= khi tìm chữ cái nhiều nhất làm "bbAA" chọn nhầm 'b' thay vì 'a'
        char wrongTieBreak = wrongMostFrequentWithGreaterOrEqual("bbAA");
        check("Phản ví dụ 3 (hòa tần suất dùng >=): \"bbAA\" sai là 'b', đúng là 'a'",
            wrongTieBreak == 'b' && LetterFrequencyCounter.mostFrequentLetter("bbAA") == 'a');

        System.out.println("Đạt " + checks + "/" + checks + " ca kiểm tra A2.");
    }

    private static boolean isLettersOnlyPalindrome(String text) {
        StringBuilder letters = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                letters.append(Character.toLowerCase(ch));
            }
        }
        String forward = letters.toString();
        return forward.contentEquals(letters.reverse());
    }

    private static boolean hasSameLengthAndAsciiSum(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        int sumFirst = 0;
        int sumSecond = 0;
        for (int i = 0; i < first.length(); i++) {
            sumFirst += first.charAt(i);
            sumSecond += second.charAt(i);
        }
        return sumFirst == sumSecond;
    }

    private static boolean hasSameLengthAndCharSet(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        for (int i = 0; i < first.length(); i++) {
            if (second.indexOf(first.charAt(i)) < 0 || first.indexOf(second.charAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

    private static char wrongMostFrequentWithGreaterOrEqual(String text) {
        int[] counts = LetterFrequencyCounter.countLetters(text);
        int maxCount = 0;
        char best = '\0';
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0 && counts[i] >= maxCount) {
                maxCount = counts[i];
                best = (char) ('a' + i);
            }
        }
        return best;
    }

    private static void check(String name, boolean passed) {
        if (!passed) {
            throw new AssertionError("FAIL: " + name);
        }
        checks++;
        System.out.println("PASS: " + name);
    }

    private static void rejects(String name, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            if (expected.getMessage() == null || expected.getMessage().isBlank()) {
                throw new AssertionError(name + " cần thông báo lỗi rõ ràng.");
            }
            check(name + " bị từ chối bằng IllegalArgumentException", true);
            return;
        }
        throw new AssertionError(name + " phải ném IllegalArgumentException.");
    }
}
