package month1_syntax_brainstorm.week3.thursday;

import java.util.Arrays;

/**
 * Đếm tần suất 26 chữ cái ASCII {@code a–z} bằng mảng một chiều 26 phần tử
 * (Chương 7, §7.8: ánh xạ ký tự sang chỉ số {@code counts[c - 'a']++}).
 */
public class LetterFrequencyCounter {
    /** Số lượng chữ cái tiếng Anh trong bảng ASCII ({@code a–z}). */
    public static final int ALPHABET_SIZE = 26;

    /**
     * Đếm số lần xuất hiện của từng chữ cái ASCII {@code a–z} trong chuỗi {@code text}.
     * Chữ hoa ASCII ({@code A–Z}) được chuẩn hóa về chữ thường ({@code a–z}); mọi ký tự
     * khác (chữ số, dấu câu, khoảng trắng, ký tự ngoài ASCII) đều bị bỏ qua.
     *
     * @param text chuỗi cần thống kê tần suất
     * @return mảng độ dài 26, trong đó phần tử tại chỉ số {@code i} là số lần xuất hiện
     *     của ký tự {@code (char) ('a' + i)}
     * @throws IllegalArgumentException nếu {@code text} là {@code null}
     */
    public static int[] countLetters(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Chuỗi không được null.");
        }

        int[] counts = new int[ALPHABET_SIZE];
        for (int index = 0; index < text.length(); index++) {
            char normalized = toLowerAscii(text.charAt(index));
            if (normalized >= 'a' && normalized <= 'z') {
                counts[normalized - 'a']++;
            }
        }
        return counts;
    }

    /**
     * Định dạng các chữ cái có tần suất dương theo thứ tự {@code a–z}, dạng {@code "a:2,b:1"}.
     * Trả về chuỗi rỗng {@code ""} nếu mọi số đếm đều bằng 0.
     *
     * @param counts mảng tần suất gồm đúng 26 phần tử không âm
     * @return chuỗi biểu diễn các chữ cái có tần suất dương
     * @throws IllegalArgumentException nếu {@code counts} là {@code null}, không đủ 26 phần tử
     *     hoặc chứa giá trị âm
     */
    public static String formatPositiveCounts(int[] counts) {
        requireCountsArray(counts);

        StringBuilder builder = new StringBuilder();
        for (int index = 0; index < counts.length; index++) {
            if (counts[index] > 0) {
                if (builder.length() > 0) {
                    builder.append(',');
                }
                builder.append((char) ('a' + index)).append(':').append(counts[index]);
            }
        }
        return builder.toString();
    }

    /**
     * In ra các chữ cái có tần suất dương theo thứ tự {@code a–z} (dạng {@code a:2,b:1}).
     * Không in gì nếu mọi số đếm đều bằng 0.
     *
     * @param counts mảng tần suất gồm đúng 26 phần tử không âm
     * @throws IllegalArgumentException nếu {@code counts} không hợp lệ
     */
    public static void printPositiveCounts(int[] counts) {
        String formatted = formatPositiveCounts(counts);
        if (!formatted.isEmpty()) {
            System.out.println(formatted);
        }
    }

    /**
     * Tính tổng tần suất trên cả 26 phần tử của mảng đếm bằng vòng lặp {@code foreach} (§7.2.7).
     *
     * @param counts mảng tần suất gồm đúng 26 phần tử không âm
     * @return tổng số chữ cái hợp lệ đã đếm
     * @throws IllegalArgumentException nếu {@code counts} không hợp lệ
     */
    public static long totalCount(int[] counts) {
        requireCountsArray(counts);

        long total = 0L;
        for (int count : counts) {
            total += count;
        }
        return total;
    }

    /**
     * Trả về chữ cái ASCII {@code a–z} xuất hiện nhiều nhất trong {@code text}.
     *
     * <p>Quy ước:
     * <ul>
     *   <li><b>Hòa tần suất:</b> nếu nhiều chữ cái cùng có tần suất cao nhất, trả về chữ cái
     *       đứng trước theo thứ tự bảng chữ cái ({@code 'a'} đến {@code 'z'}).</li>
     *   <li><b>Chuỗi rỗng / không có chữ cái {@code a–z}:</b> trả về ký tự null {@code '\0'}
     *       ({@code '\u0000'}).</li>
     * </ul>
     *
     * @param text chuỗi đầu vào (chữ hoa ASCII được gộp với chữ thường, ký tự ngoài {@code a–z}
     *     bị bỏ qua)
     * @return chữ cái thường {@code 'a'–'z'} xuất hiện nhiều nhất, hoặc {@code '\0'} nếu chuỗi
     *     không chứa chữ cái {@code a–z} nào
     * @throws IllegalArgumentException nếu {@code text} là {@code null}
     */
    public static char mostFrequentLetter(String text) {
        return mostFrequentLetter(countLetters(text));
    }

    /**
     * Trả về chữ cái ASCII {@code a–z} có tần suất cao nhất từ mảng đếm 26 phần tử.
     *
     * <p>Quy ước:
     * <ul>
     *   <li><b>Hòa tần suất:</b> chọn chữ cái nhỏ nhất theo thứ tự {@code 'a'–'z'} (chỉ cập nhật
     *       khi {@code counts[index] > maxCount}).</li>
     *   <li><b>Mọi số đếm bằng 0:</b> trả về {@code '\0'} ({@code '\u0000'}).</li>
     * </ul>
     *
     * @param counts mảng tần suất gồm đúng 26 phần tử không âm
     * @return chữ cái thường {@code 'a'–'z'} có tần suất cao nhất, hoặc {@code '\0'} nếu mọi
     *     phần tử đều bằng 0
     * @throws IllegalArgumentException nếu {@code counts} không hợp lệ
     */
    public static char mostFrequentLetter(int[] counts) {
        requireCountsArray(counts);

        int maxCount = 0;
        char bestLetter = '\0';
        for (int index = 0; index < counts.length; index++) {
            if (counts[index] > maxCount) {
                maxCount = counts[index];
                bestLetter = (char) ('a' + index);
            }
        }
        return bestLetter;
    }

    private static char toLowerAscii(char character) {
        return character >= 'A' && character <= 'Z'
            ? (char) (character - 'A' + 'a')
            : character;
    }

    private static void requireCountsArray(int[] counts) {
        if (counts == null) {
            throw new IllegalArgumentException("Mảng tần suất không được null.");
        }
        if (counts.length != ALPHABET_SIZE) {
            throw new IllegalArgumentException("Mảng tần suất phải có đúng 26 phần tử.");
        }
        for (int count : counts) {
            if (count < 0) {
                throw new IllegalArgumentException("Tần suất ký tự không được âm.");
            }
        }
    }

    public static void main(String[] args) {
        String[] samples = {
            "Aba! 2",
            "bBaA",
            "",
            "12345 !@#",
            "Java 21 - ASCII aZ!",
            "Café & Tiếng Việt"
        };

        for (String sample : samples) {
            int[] counts = countLetters(sample);
            String formatted = formatPositiveCounts(counts);
            char topLetter = mostFrequentLetter(counts);
            String topDisplay = topLetter == '\0' ? "'\\0'" : "'" + topLetter + "'";
            System.out.println("\"" + sample + "\" -> "
                + (formatted.isEmpty() ? "(mọi số đếm bằng 0)" : formatted)
                + " | tổng = " + totalCount(counts)
                + " | nhiều nhất = " + topDisplay);
        }

        System.out.println("Mảng 26 phần tử của \"Aba! 2\": "
            + Arrays.toString(countLetters("Aba! 2")));
        System.out.print("In tần suất dương của \"Aba! 2\": ");
        printPositiveCounts(countLetters("Aba! 2"));
    }
}
