package month1_syntax_brainstorm.month_project;

/**
 * Máy tính số học cơ bản hỗ trợ 6 phép toán: {@code +}, {@code -}, {@code *},
 * {@code /}, {@code %}, {@code ^}.
 *
 * <p>Mọi đầu vào đều được kiểm tra biên trước khi tính: từ chối {@code NaN}/{@code Infinity},
 * chặn chia hoặc chia lấy dư cho {@code 0}, chặn {@code 0} lũy thừa số âm, chặn cơ số âm
 * với số mũ không nguyên và phát hiện tràn phạm vi {@code double}.</p>
 */
public final class ArithmeticCalculator {
    private static final double MAX_INTEGER_EXPONENT = 1_000_000_000.0;
    private static final double MAX_EXACT_LONG_FORMAT = 1e15;

    private ArithmeticCalculator() {
    }

    /**
     * Thực hiện phép toán {@code a <operator> b}.
     *
     * @param a toán hạng thứ nhất (số thực hữu hạn)
     * @param operator toán tử ({@code +}, {@code -}, {@code *}, {@code /}, {@code %}, {@code ^})
     * @param b toán hạng thứ hai (số thực hữu hạn)
     * @return kết quả phép toán (chuẩn hóa {@code -0.0} thành {@code 0.0})
     * @throws IllegalArgumentException nếu toán hạng không hữu hạn hoặc toán tử không hợp lệ
     * @throws ArithmeticException nếu chia/lấy dư cho {@code 0}, lũy thừa không xác định hoặc tràn số
     */
    public static double calculate(double a, String operator, double b) {
        if (!Double.isFinite(a) || !Double.isFinite(b)) {
            throw new IllegalArgumentException("Toán hạng phải là số thực hữu hạn.");
        }
        if (operator == null || operator.trim().isEmpty()) {
            throw new IllegalArgumentException("Toán tử không được để trống.");
        }

        String op = operator.trim();
        double result = switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> divide(a, b);
            case "%" -> modulo(a, b);
            case "^" -> power(a, b);
            default -> throw new IllegalArgumentException(
                "Toán tử không hỗ trợ: \"" + op + "\". Chỉ hỗ trợ: +, -, *, /, %, ^.");
        };

        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Kết quả vượt quá phạm vi biểu diễn số thực.");
        }
        return normalizeZero(result);
    }

    /**
     * Phép chia {@code a / b}, kiểm tra chia cho {@code 0}.
     */
    public static double divide(double a, double b) {
        if (b == 0.0) {
            throw new ArithmeticException("Không thể chia cho 0.");
        }
        return a / b;
    }

    /**
     * Phép chia lấy dư {@code a % b}, kiểm tra chia cho {@code 0}.
     */
    public static double modulo(double a, double b) {
        if (b == 0.0) {
            throw new ArithmeticException("Không thể chia lấy dư cho 0.");
        }
        return a % b;
    }

    /**
     * Tính lũy thừa {@code base ^ exponent}.
     *
     * <p>Với số mũ nguyên trong phạm vi an toàn, dùng vòng lặp lũy thừa nhị phân
     * ({@link #integerPower(double, long)}) để dễ theo dõi và tránh sai số không cần thiết;
     * với số mũ không nguyên, kiểm tra cơ số âm rồi dùng {@link Math#pow(double, double)}.</p>
     */
    public static double power(double base, double exponent) {
        if (!Double.isFinite(base) || !Double.isFinite(exponent)) {
            throw new IllegalArgumentException("Cơ số và số mũ phải là số thực hữu hạn.");
        }
        if (exponent == 0.0) {
            return 1.0;
        }
        if (base == 0.0) {
            if (exponent < 0.0) {
                throw new ArithmeticException("Không thể tính 0 lũy thừa số âm (chia cho 0).");
            }
            return 0.0;
        }

        if (isSafeInteger(exponent)) {
            return integerPower(base, (long) exponent);
        }

        if (base < 0.0) {
            throw new ArithmeticException(
                "Không thể tính lũy thừa số mũ không nguyên cho cơ số âm trong tập số thực.");
        }
        double result = Math.pow(base, exponent);
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Kết quả lũy thừa vượt quá phạm vi số thực.");
        }
        return normalizeZero(result);
    }

    /**
     * Tính {@code base ^ exponent} bằng vòng lặp {@code while} (lũy thừa nhị phân O(log |n|)).
     */
    private static double integerPower(double base, long exponent) {
        boolean negativeExponent = exponent < 0;
        long remaining = Math.abs(exponent);
        double result = 1.0;
        double currentBase = base;

        while (remaining > 0) {
            if ((remaining & 1L) == 1L) {
                result *= currentBase;
                if (!Double.isFinite(result)) {
                    throw new ArithmeticException("Kết quả lũy thừa vượt quá phạm vi số thực.");
                }
            }
            remaining >>= 1;
            if (remaining > 0) {
                currentBase *= currentBase;
                if (!Double.isFinite(currentBase)) {
                    // Nếu mũ âm và cơ số có trị tuyệt đối > 1, nghịch đảo tiệm cận 0.
                    if (negativeExponent) {
                        return 0.0;
                    }
                    throw new ArithmeticException("Kết quả lũy thừa vượt quá phạm vi số thực.");
                }
            }
        }

        if (negativeExponent) {
            result = 1.0 / result;
        }
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Kết quả lũy thừa vượt quá phạm vi số thực.");
        }
        return normalizeZero(result);
    }

    /**
     * Định dạng số thực gọn gàng: hiển thị dạng nguyên nếu không có phần thập phân
     * (ví dụ {@code 15.0 -> "15"}) và chuẩn hóa {@code -0.0 -> "0"}.
     */
    public static String formatNumber(double value) {
        double normalized = normalizeZero(value);
        if (Double.isFinite(normalized)
                && normalized == Math.rint(normalized)
                && Math.abs(normalized) < MAX_EXACT_LONG_FORMAT) {
            return Long.toString((long) normalized);
        }
        return Double.toString(normalized);
    }

    private static boolean isSafeInteger(double value) {
        return value == Math.rint(value) && Math.abs(value) <= MAX_INTEGER_EXPONENT;
    }

    private static double normalizeZero(double value) {
        return value == 0.0 ? 0.0 : value;
    }
}
