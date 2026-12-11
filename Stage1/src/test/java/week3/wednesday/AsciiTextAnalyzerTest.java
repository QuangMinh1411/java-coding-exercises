package week3.wednesday;

import month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer;

/** Kiểm tra quy tắc ASCII, nguyên âm và palindrome; chạy trực tiếp bằng main. */
public class AsciiTextAnalyzerTest {
    public static void main(String[] args) {
        check("countVowels(Hello)", 2, AsciiTextAnalyzer.countVowels("Hello"));
        check("countVowels(AEiOu)", 5, AsciiTextAnalyzer.countVowels("AEiOu"));
        check("countVowels(rhythm)", 0, AsciiTextAnalyzer.countVowels("rhythm"));
        check("countVowels(\"\")", 0, AsciiTextAnalyzer.countVowels(""));

        check("Never odd or even", true, AsciiTextAnalyzer.isPalindrome("Never odd or even"));
        check("Java", false, AsciiTextAnalyzer.isPalindrome("Java"));
        check("chuỗi rỗng", true, AsciiTextAnalyzer.isPalindrome(""));
        check("hoa/thường", true, AsciiTextAnalyzer.isPalindrome("RaceCar"));
        check("khoảng trắng ASCII", true, AsciiTextAnalyzer.isPalindrome("a\t b\nA"));
        check("dấu câu ở giữa vẫn được giữ", true, AsciiTextAnalyzer.isPalindrome("A, a"));
        check("dấu câu làm sai palindrome", false, AsciiTextAnalyzer.isPalindrome("! a"));
        check("toàn khoảng trắng", true, AsciiTextAnalyzer.isPalindrome(" \t\n"));

        check("listen/silent", true, AsciiTextAnalyzer.areAnagrams("listen", "silent"));
        check("aa/ab", false, AsciiTextAnalyzer.areAnagrams("aa", "ab"));
        check("chuỗi rỗng", true, AsciiTextAnalyzer.areAnagrams("", ""));
        check("phân biệt hoa/thường", false, AsciiTextAnalyzer.areAnagrams("Listen", "silent"));
        check("giữ dấu câu", true, AsciiTextAnalyzer.areAnagrams("a!b", "b!a"));

        rejects(() -> AsciiTextAnalyzer.countVowels(null));
        rejects(() -> AsciiTextAnalyzer.isPalindrome(null));
        rejects(() -> AsciiTextAnalyzer.areAnagrams(null, "a"));
        rejects(() -> AsciiTextAnalyzer.areAnagrams("a", null));
        rejects(() -> AsciiTextAnalyzer.countVowels("Héllo"));
        rejects(() -> AsciiTextAnalyzer.isPalindrome("été"));
        rejects(() -> AsciiTextAnalyzer.areAnagrams("café", "face"));
        System.out.println("PASS: 17 ca hợp lệ và 7 ca từ chối null/ngoài ASCII.");
    }

    private static void check(String name, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void check(String name, boolean expected, boolean actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Phải từ chối chuỗi null hoặc ngoài ASCII.");
    }
}
