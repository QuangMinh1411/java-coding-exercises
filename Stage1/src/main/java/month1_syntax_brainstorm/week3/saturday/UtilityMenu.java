package month1_syntax_brainstorm.week3.saturday;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;
import month1_syntax_brainstorm.week1.tuesday.TemperatureAndRectangle;
import month1_syntax_brainstorm.week2.thursday.EuclideanGcd;
import month1_syntax_brainstorm.week2.wednesday.PrimeNumbers;
import month1_syntax_brainstorm.week3.monday.ArrayStatistics;
import month1_syntax_brainstorm.week3.tuesday.ArrayReverseAndSearch;
import month1_syntax_brainstorm.week3.wednesday.AsciiTextAnalyzer;

/**
 * Bộ tiện ích Java trên dòng lệnh (Tuần 3): kế thừa các chức năng Tuần 1–2
 * và bổ sung min/max/avg, đảo mảng, đếm nguyên âm và kiểm tra palindrome.
 * Lớp này chỉ đảm nhiệm nhập/xuất và điều phối menu, gọi lại các lớp tính toán đã có.
 */
public class UtilityMenu {
    public static final String OPTION_TEMPERATURE = "1";
    public static final String OPTION_AREA = "2";
    public static final String OPTION_PRIME = "3";
    public static final String OPTION_GCD = "4";
    public static final String OPTION_ARRAY_STATS = "5";
    public static final String OPTION_ARRAY_REVERSE = "6";
    public static final String OPTION_COUNT_VOWELS = "7";
    public static final String OPTION_PALINDROME = "8";
    public static final String OPTION_EXIT = "0";

    public static final String INVALID_CHOICE_MESSAGE =
        "Lựa chọn không hợp lệ. Hãy chọn 1, 2, 3, 4, 5, 6, 7, 8 hoặc 0.";

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            run(input, System.out);
        }
    }

    /**
     * Chạy vòng lặp menu đọc dữ liệu từ {@code input} và in kết quả ra {@code out}.
     *
     * @param input luồng đọc dữ liệu đầu vào
     * @param out luồng in menu và kết quả
     * @throws IllegalArgumentException nếu {@code input} hoặc {@code out} là {@code null}
     */
    public static void run(Scanner input, PrintStream out) {
        if (input == null || out == null) {
            throw new IllegalArgumentException("Scanner và PrintStream không được null.");
        }

        try {
            while (true) {
                showMenu(out);
                if (!input.hasNextLine()) {
                    out.println("Lỗi: Thiếu dữ liệu đầu vào trước khi kết thúc.");
                    break;
                }
                String choice = input.nextLine().trim();
                if (OPTION_EXIT.equals(choice)) {
                    break;
                }
                try {
                    dispatchChoice(choice, input, out);
                } catch (IllegalArgumentException exception) {
                    out.println("Lỗi: " + exception.getMessage());
                }
            }
        } catch (NoSuchElementException exception) {
            out.println("Lỗi: Thiếu dữ liệu đầu vào trước khi kết thúc.");
        }
        out.println("Kết thúc chương trình.");
    }

    /**
     * Chuyển một dòng số nguyên cách nhau bằng khoảng trắng thành mảng {@code int[]}.
     * Dòng rỗng hoặc chỉ chứa khoảng trắng được hiểu là mảng rỗng {@code []}.
     *
     * @param line chuỗi đầu vào một dòng (không được {@code null})
     * @return mảng số nguyên tương ứng
     * @throws IllegalArgumentException nếu {@code line} là {@code null} hoặc có phần tử không phải {@code int}
     */
    public static int[] parseIntArray(String line) {
        if (line == null) {
            throw new IllegalArgumentException("Dòng nhập mảng không được null.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }

        String[] tokens = trimmed.split("\\s+");
        int[] numbers = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            try {
                numbers[i] = Integer.parseInt(tokens[i]);
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException(
                    "Phần tử không phải số nguyên int hợp lệ: \"" + tokens[i]
                        + "\". Hãy nhập các số nguyên cách nhau bằng khoảng trắng.");
            }
        }
        return numbers;
    }

    private static void dispatchChoice(String choice, Scanner input, PrintStream out) {
        if (OPTION_TEMPERATURE.equals(choice)) {
            handleTemperature(input, out);
        } else if (OPTION_AREA.equals(choice)) {
            handleArea(input, out);
        } else if (OPTION_PRIME.equals(choice)) {
            handlePrime(input, out);
        } else if (OPTION_GCD.equals(choice)) {
            handleGcd(input, out);
        } else if (OPTION_ARRAY_STATS.equals(choice)) {
            handleArrayStats(input, out);
        } else if (OPTION_ARRAY_REVERSE.equals(choice)) {
            handleArrayReverse(input, out);
        } else if (OPTION_COUNT_VOWELS.equals(choice)) {
            handleCountVowels(input, out);
        } else if (OPTION_PALINDROME.equals(choice)) {
            handlePalindrome(input, out);
        } else {
            out.println(INVALID_CHOICE_MESSAGE);
        }
    }

    private static void showMenu(PrintStream out) {
        out.println("=== MENU ===");
        out.println("1. Đổi nhiệt độ Celsius sang Fahrenheit");
        out.println("2. Tính diện tích hình chữ nhật");
        out.println("3. Kiểm tra số nguyên tố (isPrime)");
        out.println("4. Tìm ước chung lớn nhất (GCD)");
        out.println("5. Tìm min, max và trung bình của mảng số nguyên");
        out.println("6. Đảo ngược mảng số nguyên");
        out.println("7. Đếm nguyên âm trong chuỗi ASCII");
        out.println("8. Kiểm tra chuỗi palindrome (ASCII)");
        out.println("0. Thoát");
        out.println("Nhập lựa chọn:");
    }

    private static void handleTemperature(Scanner input, PrintStream out) {
        out.println("Nhập Celsius kiểu double, cho phép âm, dùng dấu chấm thập phân:");
        double celsius = readSingleDouble(input);
        double fahrenheit = TemperatureAndRectangle.celsiusToFahrenheit(celsius);
        out.println("Kết quả: " + celsius + " °C = " + fahrenheit + " °F");
    }

    private static void handleArea(Scanner input, PrintStream out) {
        out.println("Nhập hai kích thước kiểu double > 0, cách nhau bằng khoảng trắng, dùng dấu chấm thập phân:");
        double[] dimensions = readTwoDoubles(input);
        double area = TemperatureAndRectangle.rectangleArea(dimensions[0], dimensions[1]);
        out.println("Diện tích hình chữ nhật: " + area);
    }

    private static void handlePrime(Scanner input, PrintStream out) {
        out.println("Nhập n kiểu int (-2147483648 đến 2147483647), n < 2 cho kết quả false:");
        int n = readSingleInt(input);
        out.println("isPrime(" + n + ") = " + PrimeNumbers.isPrime(n));
    }

    private static void handleGcd(Scanner input, PrintStream out) {
        out.println("Nhập a, b kiểu long từ 0 đến 9223372036854775807, gcd(0, 0) = 0:");
        long[] pair = readTwoLongs(input);
        out.println("gcd(" + pair[0] + ", " + pair[1] + ") = " + EuclideanGcd.gcd(pair[0], pair[1]));
    }

    private static void handleArrayStats(Scanner input, PrintStream out) {
        out.println("Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (ví dụ: 2 4 6):");
        int[] numbers = parseIntArray(nextRequiredLine(input));
        int min = ArrayStatistics.min(numbers);
        int max = ArrayStatistics.max(numbers);
        double avg = ArrayStatistics.average(numbers);
        out.println("Mảng " + Arrays.toString(numbers) + " -> min = " + min
            + ", max = " + max + ", avg = " + avg);
    }

    private static void handleArrayReverse(Scanner input, PrintStream out) {
        out.println("Nhập mảng số nguyên int trên một dòng, cách nhau bằng khoảng trắng (để trống cho mảng rỗng, ví dụ: 1 2 3 4):");
        int[] numbers = parseIntArray(nextRequiredLine(input));
        ArrayReverseAndSearch.reverseInPlace(numbers);
        out.println("Mảng sau khi đảo: " + Arrays.toString(numbers));
    }

    private static void handleCountVowels(Scanner input, PrintStream out) {
        out.println("Nhập chuỗi ASCII trên một dòng (đếm nguyên âm a, e, i, o, u không phân biệt hoa/thường):");
        String text = nextRequiredLine(input);
        int vowelCount = AsciiTextAnalyzer.countVowels(text);
        out.println("Số nguyên âm trong \"" + text + "\": " + vowelCount);
    }

    private static void handlePalindrome(Scanner input, PrintStream out) {
        out.println("Nhập chuỗi ASCII trên một dòng (bỏ qua khoảng trắng, không phân biệt hoa/thường, giữ dấu câu):");
        String text = nextRequiredLine(input);
        boolean palindrome = AsciiTextAnalyzer.isPalindrome(text);
        out.println("isPalindrome(\"" + text + "\") = " + palindrome);
    }

    private static String nextRequiredLine(Scanner input) {
        if (!input.hasNextLine()) {
            throw new NoSuchElementException("Thiếu dòng dữ liệu đầu vào.");
        }
        return input.nextLine();
    }

    private static double readSingleDouble(Scanner input) {
        String[] tokens = splitNonEmptyTokens(nextRequiredLine(input), "Cần nhập đúng một số thực double hợp lệ.");
        if (tokens.length != 1) {
            throw new IllegalArgumentException("Cần nhập đúng một số thực double hợp lệ.");
        }
        return parseDouble(tokens[0]);
    }

    private static double[] readTwoDoubles(Scanner input) {
        String[] firstTokens = splitNonEmptyTokens(
            nextRequiredLine(input),
            "Cần nhập hai số thực double cách nhau bằng khoảng trắng.");
        if (firstTokens.length > 2) {
            throw new IllegalArgumentException("Cần nhập đúng hai số thực double.");
        }
        double first = parseDouble(firstTokens[0]);
        double second;
        if (firstTokens.length == 2) {
            second = parseDouble(firstTokens[1]);
        } else {
            String[] secondTokens = splitNonEmptyTokens(
                nextRequiredLine(input),
                "Cần nhập số thực double thứ hai hợp lệ.");
            if (secondTokens.length != 1) {
                throw new IllegalArgumentException("Cần nhập đúng một số thực double ở dòng thứ hai.");
            }
            second = parseDouble(secondTokens[0]);
        }
        return new double[]{first, second};
    }

    private static int readSingleInt(Scanner input) {
        String[] tokens = splitNonEmptyTokens(nextRequiredLine(input), "Cần nhập đúng một số nguyên int hợp lệ.");
        if (tokens.length != 1) {
            throw new IllegalArgumentException("Cần nhập đúng một số nguyên int hợp lệ.");
        }
        try {
            return Integer.parseInt(tokens[0]);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Số nguyên int không hợp lệ: \"" + tokens[0] + "\".");
        }
    }

    private static long[] readTwoLongs(Scanner input) {
        String[] firstTokens = splitNonEmptyTokens(
            nextRequiredLine(input),
            "Cần nhập hai số nguyên long cách nhau bằng khoảng trắng.");
        if (firstTokens.length > 2) {
            throw new IllegalArgumentException("Cần nhập đúng hai số nguyên long.");
        }
        long first = parseLong(firstTokens[0]);
        long second;
        if (firstTokens.length == 2) {
            second = parseLong(firstTokens[1]);
        } else {
            String[] secondTokens = splitNonEmptyTokens(
                nextRequiredLine(input),
                "Cần nhập số nguyên long thứ hai hợp lệ.");
            if (secondTokens.length != 1) {
                throw new IllegalArgumentException("Cần nhập đúng một số nguyên long ở dòng thứ hai.");
            }
            second = parseLong(secondTokens[0]);
        }
        return new long[]{first, second};
    }

    private static String[] splitNonEmptyTokens(String line, String errorMessage) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
        return trimmed.split("\\s+");
    }

    private static double parseDouble(String token) {
        try {
            return Double.parseDouble(token);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                "Số thực double không hợp lệ: \"" + token + "\". Dùng dấu chấm thập phân (ví dụ: 2.5).");
        }
    }

    private static long parseLong(String token) {
        try {
            return Long.parseLong(token);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Số nguyên long không hợp lệ: \"" + token + "\".");
        }
    }
}
