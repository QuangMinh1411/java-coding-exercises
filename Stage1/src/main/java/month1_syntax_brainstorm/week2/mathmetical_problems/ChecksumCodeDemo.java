package month1_syntax_brainstorm.week2.mathmetical_problems;

/** Bài 9.2: thêm và xác thực checksum, giữ nguyên chữ số 0 ở đầu chuỗi. */
public class ChecksumCodeDemo {
    /**
     * Payload phải có ít nhất một chữ số ASCII; dữ liệu sai gây IllegalArgumentException.
     * Checksum = (1*d1 + 2*d2 + ... + n*dn) % 10, chỉ tính trên payload.
     */
    public static String appendChecksum(String payload) {
        if (!isAsciiDigits(payload)) {
            throw new IllegalArgumentException("Payload phải có ít nhất một chữ số ASCII.");
        }
        return payload + MathProblemsDemo.checksum(payload);
    }

    /** Mã gồm payload không rỗng và một chữ số checksum; dữ liệu sai trả về false. */
    public static boolean isValidCode(String code) {
        if (!isAsciiDigits(code) || code.length() < 2) {
            return false;
        }
        String payload = code.substring(0, code.length() - 1);
        int suppliedChecksum = code.charAt(code.length() - 1) - '0';
        return MathProblemsDemo.checksum(payload) == suppliedChecksum;
    }

    private static boolean isAsciiDigits(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        for (int i = 0; i < input.length(); i++) {
            char digit = input.charAt(i);
            if (digit < '0' || digit > '9') {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("0815 -> " + appendChecksum("0815")); // 08159
        for (String code : new String[]{"08159", "08158", "", "08a59", "9"}) {
            System.out.println("\"" + code + "\" hợp lệ: " + isValidCode(code));
        }
        for (String payload : new String[]{"", "08a5"}) {
            try {
                appendChecksum(payload);
            } catch (IllegalArgumentException exception) {
                System.out.println("Payload \"" + payload + "\": " + exception.getMessage());
            }
        }
    }
}
