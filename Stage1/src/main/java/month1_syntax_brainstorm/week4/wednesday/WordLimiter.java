package month1_syntax_brainstorm.week4.wednesday;

/**
 * Giới hạn chuỗi ở {@code n} từ đầu tiên với chuẩn khoảng trắng ASCII (Chương 4, §4.3–4.4).
 *
 * <p>Từ được định nghĩa là các token không rỗng tách bởi dấu cách ({@code ' '}),
 * tab ({@code '\t'}), xuống dòng ({@code '\n'}) hoặc về đầu dòng ({@code '\r'}).
 * Kết quả bỏ khoảng trắng thừa ở đầu/cuối và nối các từ giữ lại bằng một dấu cách đơn.</p>
 */
public class WordLimiter {
    /**
     * Lấy tối đa {@code maxWords} từ đầu tiên của {@code text}, đồng thời chuẩn hóa
     * khoảng trắng ASCII giữa các từ giữ lại thành một dấu cách đơn và bỏ khoảng trắng đầu/cuối.
     *
     * <p>Duyệt một lần và dừng sớm ngay sau khi hoàn tất từ thứ {@code maxWords}.</p>
     *
     * @param text chuỗi đầu vào (có thể rỗng)
     * @param maxWords số từ tối đa cần giữ lại, bắt buộc {@code maxWords >= 0}
     * @return chuỗi chứa tối đa {@code maxWords} từ đầu tiên, hoặc {@code ""} khi {@code maxWords == 0}
     *         hay chuỗi không có từ nào
     * @throws IllegalArgumentException nếu {@code text} là {@code null} hoặc {@code maxWords < 0}
     */
    public static String limitWords(String text, int maxWords) {
        if (text == null) {
            throw new IllegalArgumentException("Chuỗi không được null.");
        }
        if (maxWords < 0) {
            throw new IllegalArgumentException("Số từ tối đa n phải >= 0, nhận được: " + maxWords);
        }
        if (maxWords == 0 || text.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int wordCount = 0;
        boolean inWord = false;

        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (isAsciiWhitespace(current)) {
                if (inWord && wordCount == maxWords) {
                    break;
                }
                inWord = false;
            } else {
                if (!inWord) {
                    if (wordCount > 0) {
                        result.append(' ');
                    }
                    wordCount++;
                    inWord = true;
                }
                result.append(current);
            }
        }

        return result.toString();
    }

    private static boolean isAsciiWhitespace(char character) {
        return character == ' ' || character == '\t'
            || character == '\n' || character == '\r';
    }

    public static void main(String[] args) {
        String sample = "  Java\t\tis  \n fun   every\r\nday  ";
        for (int n : new int[]{0, 1, 2, 3, 5, 10}) {
            System.out.println("n=" + n + " -> '" + limitWords(sample, n) + "'");
        }
        System.out.println("toàn khoảng trắng, n=2 -> '" + limitWords("   \t\n\r  ", 2) + "'");
        System.out.println("rỗng, n=0 -> '" + limitWords("", 0) + "'");
    }
}
