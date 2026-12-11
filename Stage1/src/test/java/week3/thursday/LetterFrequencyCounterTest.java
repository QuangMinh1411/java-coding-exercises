package week3.thursday;

import month1_syntax_brainstorm.week3.thursday.LetterFrequencyCounter;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/** Kiểm tra đếm tần suất 26 chữ cái a–z; chạy trực tiếp bằng main. */
public class LetterFrequencyCounterTest {
    public static void main(String[] args) {
        // 1. Ca mẫu chính: 'Aba! 2' -> a:2,b:1, tổng bằng 3.
        int[] abaCounts = LetterFrequencyCounter.countLetters("Aba! 2");
        check("độ dài mảng phải là 26", 26, abaCounts.length);
        check("Aba! 2 -> a", 2, abaCounts[0]);
        check("Aba! 2 -> b", 1, abaCounts[1]);
        for (int index = 2; index < abaCounts.length; index++) {
            check("Aba! 2 -> phần tử ngoài a,b phải bằng 0", 0, abaCounts[index]);
        }
        check("Aba! 2 -> định dạng tần suất dương", "a:2,b:1",
            LetterFrequencyCounter.formatPositiveCounts(abaCounts));
        checkInvariant("Aba! 2", abaCounts);

        // 2. Chuỗi rỗng: mọi số đếm bằng 0, định dạng rỗng, không in gì.
        int[] emptyCounts = LetterFrequencyCounter.countLetters("");
        check("chuỗi rỗng -> 26 phần tử bằng 0", new int[26], emptyCounts);
        check("chuỗi rỗng -> định dạng rỗng", "",
            LetterFrequencyCounter.formatPositiveCounts(emptyCounts));
        checkInvariant("", emptyCounts);
        check("printPositiveCounts(rỗng) không in gì", "",
            capturePrintedOutput(() -> LetterFrequencyCounter.printPositiveCounts(emptyCounts)));

        // 3. In từng ký tự có tần suất dương cho 'Aba! 2'.
        check("printPositiveCounts(Aba! 2)", "a:2,b:1" + System.lineSeparator(),
            capturePrintedOutput(() -> LetterFrequencyCounter.printPositiveCounts(abaCounts)));

        // 4. Biên bảng chữ cái A/a, Z/z và các ký tự liền kề ngoài a-z ('@', '[', '`', '{').
        String boundaryText = "@Aa[`Zz{";
        int[] boundaryCounts = LetterFrequencyCounter.countLetters(boundaryText);
        check("biên ASCII", "a:2,z:2",
            LetterFrequencyCounter.formatPositiveCounts(boundaryCounts));
        checkInvariant(boundaryText, boundaryCounts);

        // 5. Chuỗi chỉ chứa ký tự ngoài a-z (số, dấu câu, khoảng trắng, Unicode có dấu).
        String nonLetters = "0123456789 !@#$%^&*() \t\n éÉăĂΩ";
        int[] nonLetterCounts = LetterFrequencyCounter.countLetters(nonLetters);
        check("chỉ ký tự ngoài a-z -> mọi số đếm 0", new int[26], nonLetterCounts);
        checkInvariant(nonLetters, nonLetterCounts);

        // 6. Chuỗi trộn ASCII và ký tự có dấu: chỉ đếm chữ cái ASCII a-z/A-Z.
        String mixedUnicode = "Café & Tiếng Việt";
        int[] mixedCounts = LetterFrequencyCounter.countLetters(mixedUnicode);
        check("trộn ASCII và Unicode", "a:1,c:1,f:1,g:1,i:2,n:1,t:2,v:1",
            LetterFrequencyCounter.formatPositiveCounts(mixedCounts));
        checkInvariant(mixedUnicode, mixedCounts);

        // 7. Đủ cả 26 chữ cái (pangram).
        String pangram = "The quick brown fox jumps over the lazy dog!";
        int[] pangramCounts = LetterFrequencyCounter.countLetters(pangram);
        for (int index = 0; index < pangramCounts.length; index++) {
            if (pangramCounts[index] <= 0) {
                throw new AssertionError("Pangram thiếu chữ cái: " + (char) ('a' + index));
            }
        }
        checkInvariant(pangram, pangramCounts);

        // 8. Ký tự xuất hiện nhiều nhất: duy nhất, hòa (ưu tiên thứ tự a-z), rỗng / không có a-z.
        check("Aba! 2 -> nhiều nhất là 'a'", 'a',
            LetterFrequencyCounter.mostFrequentLetter("Aba! 2"));
        check("ZzzA -> nhiều nhất là 'z'", 'z',
            LetterFrequencyCounter.mostFrequentLetter("ZzzA"));
        check("hòa giữa 'b' và 'a' (b xuất hiện trước trong chuỗi) -> chọn 'a'", 'a',
            LetterFrequencyCounter.mostFrequentLetter("bbAA"));
        check("hòa giữa 'm' và 'z' -> chọn 'm'", 'm',
            LetterFrequencyCounter.mostFrequentLetter("zzmm"));
        check("chuỗi rỗng -> '\\0'", '\0',
            LetterFrequencyCounter.mostFrequentLetter(""));
        check("chỉ có ký tự ngoài a-z -> '\\0'", '\0',
            LetterFrequencyCounter.mostFrequentLetter("1234 !@# éÉ"));
        check("mostFrequentLetter(int[]) với mảng rỗng toàn 0 -> '\\0'", '\0',
            LetterFrequencyCounter.mostFrequentLetter(new int[26]));

        // 9. Từ chối đầu vào không hợp lệ.
        rejects(() -> LetterFrequencyCounter.countLetters(null));
        rejects(() -> LetterFrequencyCounter.formatPositiveCounts(null));
        rejects(() -> LetterFrequencyCounter.formatPositiveCounts(new int[25]));
        rejects(() -> LetterFrequencyCounter.formatPositiveCounts(new int[27]));
        int[] negativeCounts = new int[26];
        negativeCounts[0] = -1;
        rejects(() -> LetterFrequencyCounter.formatPositiveCounts(negativeCounts));
        rejects(() -> LetterFrequencyCounter.printPositiveCounts(null));
        rejects(() -> LetterFrequencyCounter.totalCount(null));
        rejects(() -> LetterFrequencyCounter.totalCount(negativeCounts));
        rejects(() -> LetterFrequencyCounter.mostFrequentLetter((String) null));
        rejects(() -> LetterFrequencyCounter.mostFrequentLetter((int[]) null));
        rejects(() -> LetterFrequencyCounter.mostFrequentLetter(new int[25]));
        rejects(() -> LetterFrequencyCounter.mostFrequentLetter(negativeCounts));

        System.out.println("PASS: tất cả ca kiểm tra tần suất 26 chữ cái và bất biến tổng tần suất đều đạt.");
    }

    /** Kiểm tra bất biến: tổng tần suất trong mảng 26 phần tử bằng số chữ cái ASCII hợp lệ. */
    private static void checkInvariant(String text, int[] counts) {
        long expectedValidLetters = countAsciiLettersIndependently(text);
        long actualTotal = LetterFrequencyCounter.totalCount(counts);
        check("tổng tần suất của \"" + text + "\"", expectedValidLetters, actualTotal);
    }

    private static long countAsciiLettersIndependently(String text) {
        long valid = 0L;
        for (int index = 0; index < text.length(); index++) {
            char ch = text.charAt(index);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                valid++;
            }
        }
        return valid;
    }

    private static String capturePrintedOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private static void check(String name, char expected, char actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi '" + expected + "' (mã " + (int) expected
                + "), nhận '" + actual + "' (mã " + (int) actual + ")");
        }
    }

    private static void check(String name, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void check(String name, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": mong đợi " + expected + ", nhận " + actual);
        }
    }

    private static void check(String name, String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError(name + ": mong đợi \"" + expected + "\", nhận \"" + actual + "\"");
        }
    }

    private static void check(String name, int[] expected, int[] actual) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(name + ": mong đợi " + Arrays.toString(expected)
                + ", nhận " + Arrays.toString(actual));
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Phải ném IllegalArgumentException cho đầu vào không hợp lệ.");
    }
}
