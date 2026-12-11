package month1_syntax_brainstorm.week2.mathmetical_problems;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Mini project mục 10: bộ công cụ phân tích số qua đối số dòng lệnh (Java 17+).
 * Trong IntelliJ, đặt Program arguments, ví dụ: profile 28 hoặc pairs 10 6.
 * Không truyền đối số hoặc dùng --help để xem hướng dẫn.
 */
public class NumberAnalysisCli {
    public record NumberProfile(List<Integer> digits, List<Integer> properDivisors,
                                List<Integer> primeFactors, boolean perfect) {
    }

    public record PrimePair(int first, long second) {
        @Override
        public String toString() {
            return "(" + first + "," + second + ")";
        }
    }

    public static void main(String[] args) {
        int status = run(args, System.out, System.err);
        if (status != 0) {
            System.exit(status);
        }
    }

    /** Trả 0 khi chạy thành công, 2 khi sai cú pháp hoặc dữ liệu đầu vào. */
    public static int run(String[] args, PrintStream out, PrintStream err) {
        try {
            if (args.length == 0) {
                printHelp(out);
                return 0;
            }
            switch (args[0]) {
                case "--help", "-h" -> {
                    requireArguments(args, 1, "--help");
                    printHelp(out);
                }
                case "profile" -> {
                    requireArguments(args, 2, "profile <n>");
                    NumberProfile profile = profile(parseInteger(args[1], "n"));
                    out.println("Chữ số: " + profile.digits());
                    out.println("Ước thực sự: " + profile.properDivisors());
                    out.println("Thừa số nguyên tố: " + profile.primeFactors());
                    out.println("Số hoàn hảo: " + profile.perfect());
                }
                case "pairs" -> {
                    requireArguments(args, 3, "pairs <N> <d>");
                    out.println(findPrimePairs(parseInteger(args[1], "N"), parseInteger(args[2], "d")));
                }
                case "verify" -> {
                    requireArguments(args, 2, "verify <code>");
                    out.println(verifyCode(args[1]));
                }
                case "roman" -> {
                    requireArguments(args, 3, "roman encode <n> | roman decode <s>");
                    switch (args[1]) {
                        case "encode" -> {
                            int n = parseInteger(args[2], "n");
                            if (n < 1 || n > 3999) {
                                throw new IllegalArgumentException("Số La Mã chỉ hỗ trợ 1 <= n <= 3999.");
                            }
                            out.println(MathProblemsDemo.toRoman(n));
                        }
                        case "decode" -> out.println(decodeRoman(args[2]));
                        default -> throw new IllegalArgumentException("Dùng roman encode hoặc roman decode.");
                    }
                }
                case "change" -> {
                    if (args.length < 2) {
                        throw new IllegalArgumentException("Cú pháp: change <coin>... (ít nhất một xu dương).");
                    }
                    List<Integer> coins = new ArrayList<>();
                    for (int i = 1; i < args.length; i++) {
                        int coin = parseInteger(args[i], "Xu thứ " + i);
                        if (coin <= 0) {
                            throw new IllegalArgumentException("Mỗi xu phải lớn hơn 0.");
                        }
                        coins.add(coin);
                    }
                    out.println(MathProblemsDemo.maxConsecutiveChange(coins));
                }
                default -> throw new IllegalArgumentException("Không có lệnh: " + args[0]);
            }
            return 0;
        } catch (IllegalArgumentException exception) {
            err.println("Lỗi: " + exception.getMessage());
            err.println("Dùng --help để xem cú pháp và ví dụ.");
            return 2;
        }
    }

    /** Phân tích n >= 2; không đọc hoặc ghi console. */
    public static NumberProfile profile(int n) {
        if (n < 2) {
            throw new IllegalArgumentException("profile yêu cầu n >= 2.");
        }
        List<Integer> divisors = new ArrayList<>();
        divisors.add(1);
        // Xét từng cặp ước đến căn bậc hai, bỏ chính n và không lặp căn bậc hai.
        for (int divisor = 2; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) {
                divisors.add(divisor);
                int partner = n / divisor;
                if (partner != divisor) {
                    divisors.add(partner);
                }
            }
        }
        divisors.sort(Integer::compareTo);
        long sum = 0;
        for (int divisor : divisors) {
            sum += divisor;
        }
        return new NumberProfile(List.copyOf(MathProblemsDemo.digits(n)), List.copyOf(divisors),
            List.copyOf(MathProblemsDemo.primeFactors(n)), sum == n);
    }

    /**
     * N >= 0, d thuộc 2, 4, 6. Chỉ số đầu phải nhỏ hơn N; số sau có thể vượt N.
     * Thử chia từng số đến căn bậc hai, dùng ít bộ nhớ ngoài danh sách kết quả.
     * Khác bài 9.4: không giới hạn cả hai số bởi N.
     */
    public static List<PrimePair> findPrimePairs(int n, int gap) {
        if (n < 0) {
            throw new IllegalArgumentException("N phải không âm.");
        }
        if (gap != 2 && gap != 4 && gap != 6) {
            throw new IllegalArgumentException("d phải thuộc 2, 4, 6.");
        }
        List<PrimePair> pairs = new ArrayList<>();
        for (int first = 2; first < n; first++) {
            // Dùng long để first + gap không bị tràn int.
            long second = (long) first + gap;
            if (isPrime(first) && isPrime(second)) {
                pairs.add(new PrimePair(first, second));
            }
        }
        return pairs;
    }

    private static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        if (n % 2 == 0) {
            return n == 2;
        }
        for (long divisor = 3; divisor <= n / divisor; divisor += 2) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    /** Sai định dạng gây lỗi; đúng định dạng nhưng sai checksum trả false. */
    public static boolean verifyCode(String code) {
        if (code == null || code.length() < 2) {
            throw new IllegalArgumentException("Mã phải có payload và một chữ số checksum (ít nhất 2 ký tự).");
        }
        for (int i = 0; i < code.length(); i++) {
            if (code.charAt(i) < '0' || code.charAt(i) > '9') {
                throw new IllegalArgumentException("Mã chỉ được chứa chữ số ASCII từ 0 đến 9.");
            }
        }
        return ChecksumCodeDemo.isValidCode(code);
    }

    /** Hàm ở mục 5 mã hoá lại kết quả để kiểm tra dạng La Mã chuẩn 1–3999. */
    public static int decodeRoman(String roman) {
        if (roman == null) {
            throw new IllegalArgumentException("Cần chuỗi La Mã chuẩn trong miền 1–3999.");
        }
        try {
            return MathProblemsDemo.fromRoman(roman);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Cần chuỗi La Mã chuẩn trong miền 1–3999 (ví dụ CDXLIV).");
        }
    }

    private static int parseInteger(String value, String name) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(name + " phải là số nguyên int (-2147483648 đến 2147483647).");
        }
    }

    private static void requireArguments(String[] args, int expected, String syntax) {
        if (args.length != expected) {
            throw new IllegalArgumentException("Cú pháp: " + syntax);
        }
    }

    private static void printHelp(PrintStream out) {
        out.println("BỘ CÔNG CỤ PHÂN TÍCH SỐ — MINI PROJECT MỤC 10");
        out.println("Truyền đối số cho lớp week2.mathmetical_problems.NumberAnalysisCli:");
        out.println("  profile <n>                 n >= 2, kiểu int; ví dụ: profile 28");
        out.println("  pairs <N> <d>               N >= 0, d = 2/4/6; ví dụ: pairs 10 6");
        out.println("                              Chỉ số đầu < N; số sau có thể vượt N.");
        out.println("  verify <code>               Ít nhất 2 chữ số ASCII; ví dụ: verify 08159");
        out.println("  roman encode <n>            1 <= n <= 3999; ví dụ: roman encode 444");
        out.println("  roman decode <s>            La Mã chuẩn viết hoa; ví dụ: roman decode CDXLIV");
        out.println("  change <coin>...            Ít nhất một xu int dương; ví dụ: change 8 3 1 2");
        out.println("                              Mỗi xu dùng tối đa một lần, cho phép xu trùng.");
        out.println("  --help hoặc -h              Xem hướng dẫn.");
    }
}
